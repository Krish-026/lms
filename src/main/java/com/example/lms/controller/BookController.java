package com.example.lms.controller;
import com.example.lms.dto.book.BookCreateDTO;
import com.example.lms.dto.book.BookResponseDTO;
import com.example.lms.dto.book.BookUpdateDTO;
import com.example.lms.dto.common.ApiResponse;
import com.example.lms.dto.common.ApiResponseUtil;
import com.example.lms.service.AuthorService;
import com.example.lms.service.BookService;
import com.example.lms.service.CategoryService;
import com.example.lms.service.PublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private PublisherService publisherService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookResponseDTO>>> getAll(){
        List<BookResponseDTO> response = bookService.getAllBooks();
        return ResponseEntity.ok(
                ApiResponseUtil.success("All books fetched successfully!", response)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> getBook(@PathVariable int id){
        BookResponseDTO response = bookService.getBookById(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Book fetched successfully!", response)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookResponseDTO>> create(@RequestBody BookCreateDTO dto){
        BookResponseDTO response = bookService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseUtil.success("Book created successfully!", response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> update(@PathVariable int id, @RequestBody BookUpdateDTO dto){
        BookResponseDTO response = bookService.update(id, dto);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Book updated successfully!", response)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable int id) {
        bookService.delete(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Book deleted successfully!")
        );
    }

}
