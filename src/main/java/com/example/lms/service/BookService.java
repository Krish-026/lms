package com.example.lms.service;

import com.example.lms.dto.book.BookCreateDTO;
import com.example.lms.dto.book.BookResponseDTO;
import com.example.lms.dto.book.BookUpdateDTO;
import com.example.lms.dto.book.BookUpsertDTO;
import com.example.lms.entity.Author;
import com.example.lms.entity.Book;
import com.example.lms.entity.Category;
import com.example.lms.entity.Publisher;
import com.example.lms.exception.ResourceNotFoundException;
import com.example.lms.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private PublisherService publisherService;


    public Book getById(int id) {
        return bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id : " + id));
    }

    public List<BookResponseDTO> getAllBooks() {
        return bookRepo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public BookResponseDTO getBookById(int id) {
        Book book = bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id : " + id));
        return toDTO(book);
    }

    public BookResponseDTO create(BookCreateDTO dto) {
        Book book = new Book();
        mapCreateUpdate(dto, book);
        Book created = bookRepo.save(book);
        return toDTO(created);
    }

    public BookResponseDTO update(int id, BookUpdateDTO dto) {
        Book book = bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id : " + id));
        mapCreateUpdate(dto, book);
        Book updated = bookRepo.save(book);
        return toDTO(updated);
    }

    public void delete(int id) {
        Book book = bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id : " + id));
        bookRepo.delete(book);
    }
    // Mappers


    private void mapCreateUpdate1(BookUpsertDTO dto, Book book) {

        if (dto.getName() != null) {
            book.setName(dto.getName());
        }
        if (dto.getAuthorIds() != null) {
            book.setAuthors(dto.getAuthorIds()
                    .stream()
                    .map((id) -> authorService.getById(id))
                    .toList()
            );
        }

        if (dto.getCategoryIds() != null) {
            book.setCategories(dto.getCategoryIds()
                    .stream()
                    .map(categoryService::getById)
                    .toList()
            );
        }

        if (dto.getPublisherIds() != null) {
            book.setPublishers(dto.getPublisherIds()
                    .stream()
                    .map(publisherService::getById)
                    .toList()
            );
        }

    }


    private void mapCreateUpdate(BookUpsertDTO dto, Book book) {

        if (dto.getName() != null) {
            book.setName(dto.getName());
        }

        if (dto.getAuthorIds() != null) {
            book.getAuthors().clear();
            book.getAuthors().addAll(
                    dto.getAuthorIds()
                            .stream()
                            .map(authorService::getById)
                            .toList()
            );
        }

        if (dto.getCategoryIds() != null) {
            book.getCategories().clear();
            book.getCategories().addAll(
                    dto.getCategoryIds()
                            .stream()
                            .map(categoryService::getById)
                            .toList()
            );
        }

        if (dto.getPublisherIds() != null) {
            book.getPublishers().clear();
            book.getPublishers().addAll(
                    dto.getPublisherIds()
                            .stream()
                            .map(publisherService::getById)
                            .toList()
            );
        }
    }


    private BookResponseDTO toDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setName(book.getName());

        if (book.getAuthors() != null) {
            dto.setAuthorIds(book.getAuthors()
                    .stream()
                    .map(Author::getId)
                    .toList());
        }

        if (book.getPublishers() != null) {
            dto.setPublisherIds(book.getPublishers()
                    .stream()
                    .map(Publisher::getId)
                    .toList());
        }

        if (book.getCategories() != null) {
            dto.setCategoryIds(book.getCategories()
                    .stream()
                    .map(Category::getId)
                    .toList());
        }

        return dto;
    }

}