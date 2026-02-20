package com.bookstore.jpa.services;

import com.bookstore.jpa.dtos.PublisherRecordDto;
import com.bookstore.jpa.exceptions.BusinessException;
import com.bookstore.jpa.exceptions.ResourceNotFoundException;
import com.bookstore.jpa.models.PublisherModel;
import com.bookstore.jpa.repositories.PublisherRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public List<PublisherModel> getAllPublishers() {
        return publisherRepository.findAll();
    }

    public PublisherModel getPublisherById(UUID id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + id));
    }

    @Transactional
    public PublisherModel savePublisher(PublisherRecordDto publisherRecordDto) {
        PublisherModel publisher = new PublisherModel();
        publisher.setName(publisherRecordDto.name());
        return publisherRepository.save(publisher);
    }

    @Transactional
    public PublisherModel updatePublisher(UUID id, PublisherRecordDto publisherRecordDto) {
        PublisherModel publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + id));
        publisher.setName(publisherRecordDto.name());
        return publisherRepository.save(publisher);
    }

    @Transactional
    public void deletePublisher(UUID id) {
        PublisherModel publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + id));
        
        if (!publisher.getBooks().isEmpty()) {
            throw new BusinessException("Cannot delete publisher with associated books");
        }
        
        publisherRepository.deleteById(id);
    }
}
