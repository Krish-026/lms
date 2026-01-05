package com.example.lms.service;

import java.util.List;
import com.example.lms.entity.Author;
import com.example.lms.repo.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    @Autowired
    private AuthorRepo authorRepo;

    public List<Author> getAllAuthors() {
        return authorRepo.findAll();
    }

    public Author getAuthorById(int id) {
        return authorRepo.findById(id).orElse(null);
    }

    public Author saveOrUpdateAuthor(Author author){
        return authorRepo.save(author);
    }

    public void deleteAuthorById(int id){
        authorRepo.findById(id).orElse(null);

        authorRepo.deleteById(id);
    }
}
