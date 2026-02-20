package com.bookstore.jpa.services;

import com.bookstore.jpa.dtos.BookRecordDto;
import com.bookstore.jpa.exceptions.ResourceNotFoundException;
import com.bookstore.jpa.models.BookModel;
import com.bookstore.jpa.models.PublisherModel;
import com.bookstore.jpa.models.ReviewModel;
import com.bookstore.jpa.repositories.AuthorRepository;
import com.bookstore.jpa.repositories.BookRepository;
import com.bookstore.jpa.repositories.PublisherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, PublisherRepository publisherRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
    }

    public List<BookModel> getAllBooks() {
        return bookRepository.findAll();
    }

    public BookModel getBookById(UUID id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public BookModel getBookByTitle(String title) {
        BookModel book = bookRepository.findBookModelByTitle(title);
        if (book == null) {
            throw new ResourceNotFoundException("Book not found with title: " + title);
        }
        return book;
    }

    public List<BookModel> getBooksByPublisherId(UUID publisherId) {
        PublisherModel publisher = publisherRepository.findById(publisherId)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + publisherId));
        return bookRepository.findBookModelByPublisherId(publisherId);
    }

    @Transactional
    public BookModel saveBook(BookRecordDto bookRecordDto) {
        PublisherModel publisher = publisherRepository.findById(bookRecordDto.publisherId())
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + bookRecordDto.publisherId()));

        BookModel book = new BookModel();
        book.setTitle(bookRecordDto.title());
        book.setPublisher(publisher);
        book.setAuthors(authorRepository.findAllById(bookRecordDto.authorIds()).stream().collect(Collectors.toSet()));

        if (book.getAuthors().size() != bookRecordDto.authorIds().size()) {
            throw new ResourceNotFoundException("One or more authors not found");
        }

        ReviewModel reviewModel = new ReviewModel();
        reviewModel.setComment(bookRecordDto.reviewComment());
        reviewModel.setBook(book);
        book.setReview(reviewModel);

        return bookRepository.save(book);
    }

    @Transactional
    public BookModel updateBook(UUID id, BookRecordDto bookRecordDto) {
        BookModel book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        PublisherModel publisher = publisherRepository.findById(bookRecordDto.publisherId())
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + bookRecordDto.publisherId()));

        book.setTitle(bookRecordDto.title());
        book.setPublisher(publisher);
        book.setAuthors(authorRepository.findAllById(bookRecordDto.authorIds()).stream().collect(Collectors.toSet()));

        if (book.getAuthors().size() != bookRecordDto.authorIds().size()) {
            throw new ResourceNotFoundException("One or more authors not found");
        }

        if (book.getReview() != null) {
            book.getReview().setComment(bookRecordDto.reviewComment());
        } else {
            ReviewModel reviewModel = new ReviewModel();
            reviewModel.setComment(bookRecordDto.reviewComment());
            reviewModel.setBook(book);
            book.setReview(reviewModel);
        }

        return bookRepository.save(book);
    }
    
    @Transactional
    public void deleteBook(UUID id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }


}
