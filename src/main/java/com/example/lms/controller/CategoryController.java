package com.example.lms.controller;

import com.example.lms.dto.category.CategoryCreateDTO;
import com.example.lms.dto.category.CategoryResponseDTO;
import com.example.lms.dto.category.CategoryUpdateDTO;
import com.example.lms.dto.common.ApiResponse;
import com.example.lms.dto.common.ApiResponseUtil;
import com.example.lms.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponseDTO>>> getAll(){
        List<CategoryResponseDTO> response = categoryService.getAllCategories();
        return ResponseEntity.ok(
                ApiResponseUtil.success("All category fetched successfully!", response)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>> getById(@PathVariable int id) {
        CategoryResponseDTO response = categoryService.getCategoryById(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Category fetched successfully!", response)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponseDTO>> create(@RequestBody CategoryCreateDTO dto){
        CategoryResponseDTO response = categoryService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseUtil.success("Category created successfully!", response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponseDTO>> update(@PathVariable int id, @RequestBody CategoryUpdateDTO dto){
        CategoryResponseDTO response = categoryService.update(id, dto);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Category updated successfully!", response)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable int id) {
        categoryService.delete(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Category deleted successfully!")
        );
    }

}
