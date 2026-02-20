package com.bookstore.jpa.services;

import com.bookstore.jpa.dtos.AuthorRecordDto;
import com.bookstore.jpa.exceptions.BusinessException;
import com.bookstore.jpa.exceptions.ResourceNotFoundException;
import com.bookstore.jpa.models.AuthorModel;
import com.bookstore.jpa.repositories.AuthorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<AuthorModel> getAllAuthors() {
        return authorRepository.findAll();
    }

    public AuthorModel getAuthorById(UUID id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    @Transactional
    public AuthorModel saveAuthor(AuthorRecordDto authorRecordDto) {
        AuthorModel author = new AuthorModel();
        author.setName(authorRecordDto.name());
        return authorRepository.save(author);
    }

    @Transactional
    public AuthorModel updateAuthor(UUID id, AuthorRecordDto authorRecordDto) {
        AuthorModel author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        author.setName(authorRecordDto.name());
        return authorRepository.save(author);
    }

    @Transactional
    public void deleteAuthor(UUID id) {
        AuthorModel author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        
        if (!author.getBooks().isEmpty()) {
            throw new BusinessException("Cannot delete author with associated books");
        }
        
        authorRepository.deleteById(id);
    }
}
