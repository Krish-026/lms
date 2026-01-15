package com.example.lms.service;

import java.util.List;

import com.example.lms.dto.author.AuthorCreateDTO;
import com.example.lms.dto.author.AuthorResponseDTO;
import com.example.lms.dto.author.AuthorUpdateDTO;
import com.example.lms.entity.Author;
import com.example.lms.entity.Book;
import com.example.lms.exception.ResourceNotFoundException;
import com.example.lms.repo.AuthorRepo;
import com.example.lms.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private BookRepo bookRepo;

    public Author getById(int id){
//        return authorRepo.findById(id).orElseThrow(()-> new RuntimeException("Author not found"));
        return authorRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Author not found"));
    }

    public List<AuthorResponseDTO> getAllAuthors() {
        return authorRepo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public AuthorResponseDTO getAuthorById(int id) {
        Author author = authorRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Author not found with id : " + id));
        return toDTO(author);
    }

    public AuthorResponseDTO create(AuthorCreateDTO dto) {
        Author author = new Author();
        author.setName(dto.getName());

        Author saved = authorRepo.save(author);
        return toDTO(saved);
    }

    public AuthorResponseDTO update(int id,AuthorUpdateDTO dto) {
        Author author = authorRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Author not found with id : " + id));
        author.setName(dto.getName());

        Author update = authorRepo.save(author);
        return toDTO(update);
    }

    public void delete(int id) {
        Author author = authorRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Author not found with id : " + id));
        authorRepo.delete(author);
    }

    public AuthorResponseDTO toDTO(Author author) {
        AuthorResponseDTO dto = new AuthorResponseDTO();
        dto.setId(author.getId());
        dto.setName(author.getName());

        if (author.getBooks() != null) {
            dto.setBookIds(
                    author.getBooks()
                            .stream()
                            .map(Book::getId)
                            .toList()
            );
        }

        return dto;
    }
}
