package com.example.lms.controller;

import java.util.List;

import com.example.lms.dto.author.AuthorCreateDTO;
import com.example.lms.dto.author.AuthorResponseDTO;
import com.example.lms.dto.author.AuthorUpdateDTO;
import com.example.lms.dto.common.ApiResponse;
import com.example.lms.dto.common.ApiResponseUtil;
import com.example.lms.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AuthorResponseDTO>>> getAll(){
        List<AuthorResponseDTO> response = authorService.getAllAuthors();
        return ResponseEntity.ok(
                ApiResponseUtil.success("All author fetched successfully!", response)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorResponseDTO>> getById(@PathVariable int id){
        AuthorResponseDTO response = authorService.getAuthorById(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Author fetched successfully!", response)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AuthorResponseDTO>> create(@RequestBody AuthorCreateDTO dto){
        AuthorResponseDTO response = authorService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseUtil.success("Author created successfully!", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorResponseDTO>> update(@PathVariable int id, @RequestBody AuthorUpdateDTO dto){
        AuthorResponseDTO response = authorService.update(id, dto);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Author updated successfully!", response)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable int id){
        authorService.delete(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Author deleted successfully")
        );
    }
}