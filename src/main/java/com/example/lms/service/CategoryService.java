package com.example.lms.service;

import com.example.lms.dto.category.CategoryCreateDTO;
import com.example.lms.dto.category.CategoryResponseDTO;
import com.example.lms.dto.category.CategoryUpdateDTO;
import com.example.lms.entity.Book;
import com.example.lms.entity.Category;
import com.example.lms.exception.ResourceNotFoundException;
import com.example.lms.repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo categoryRepo;

    public Category getById(int id) {
        return categoryRepo.findById(id).orElse(null);
    }

    // New Refactored Method
    public List<CategoryResponseDTO> getAllCategories(){
        return categoryRepo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public CategoryResponseDTO getCategoryById(int id){
        Category category = categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found with id : " + id));
        return toDTO(category);
    }

    public CategoryResponseDTO create(CategoryCreateDTO dto){
        Category category = new Category();
        category.setName(dto.getName());

        Category saved = categoryRepo.save(category);
        return toDTO(saved);
    }


    public CategoryResponseDTO update(int id, CategoryUpdateDTO dto){
        Category category = categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found with id : " + id));
        category.setName(dto.getName());

        Category updated = categoryRepo.save(category);
        return toDTO(updated);
    }

    public void delete(int id){
        Category category = categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category not found with id : " + id));
        categoryRepo.delete(category);
    }

    private CategoryResponseDTO toDTO(Category category){
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        if(category.getBooks() != null){
            dto.setBookIds(
                    category.getBooks()
                            .stream()
                            .map(Book::getId)
                            .toList()
            );
        }
        return dto;
    }
}
