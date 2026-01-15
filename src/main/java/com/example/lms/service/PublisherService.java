package com.example.lms.service;

import com.example.lms.dto.publisher.PublisherCreateDTO;
import com.example.lms.dto.publisher.PublisherResponseDTO;
import com.example.lms.dto.publisher.PublisherUpdateDTO;
import com.example.lms.entity.Book;
import com.example.lms.entity.Publisher;
import com.example.lms.exception.ResourceNotFoundException;
import com.example.lms.repo.PublisherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {
    @Autowired
    private PublisherRepo publisherRepo;

    public List<PublisherResponseDTO> getAllPublishers() {
        return publisherRepo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public Publisher getById(int id) {
        return publisherRepo.findById(id).orElse(null);
    }

    public PublisherResponseDTO getPublisherById(int id){
        Publisher publisher = publisherRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Publisher not found with id : " + id));
                return toDTO(publisher);
    }

    public PublisherResponseDTO create(PublisherCreateDTO dto){
        Publisher publisher = new Publisher();
        publisher.setName(dto.getName());

        Publisher saved = publisherRepo.save(publisher);
        return toDTO(saved);
    }

    public PublisherResponseDTO update(int id,PublisherUpdateDTO dto){
        Publisher publisher = publisherRepo.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Publisher not found with id : " + id));
        publisher.setName(dto.getName());

        Publisher updated = publisherRepo.save(publisher);
        return toDTO(updated);
    }

    public void delete(int id){
        Publisher publisher = publisherRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Publisher not found with id : " + id));
        publisherRepo.delete(publisher);
    }

    private PublisherResponseDTO toDTO(Publisher publisher) {
        PublisherResponseDTO dto = new PublisherResponseDTO();
        dto.setId(publisher.getId());
        dto.setName(publisher.getName());
        if (publisher.getBooks() != null) {
            dto.setBookIds(publisher.getBooks()
                    .stream()
                    .map(Book::getId)
                    .toList());
        }
        return dto;
    }
}
