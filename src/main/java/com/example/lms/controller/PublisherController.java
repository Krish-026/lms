package com.example.lms.controller;
import com.example.lms.dto.common.ApiResponse;
import com.example.lms.dto.common.ApiResponseUtil;
import com.example.lms.dto.publisher.PublisherCreateDTO;
import com.example.lms.dto.publisher.PublisherResponseDTO;
import com.example.lms.dto.publisher.PublisherUpdateDTO;
import com.example.lms.service.PublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/publishers")
public class PublisherController {
    @Autowired
    private PublisherService publisherService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PublisherResponseDTO>>> getAll(){
        List<PublisherResponseDTO> response = publisherService.getAllPublishers();
        return ResponseEntity.ok(
                ApiResponseUtil.success("All publishers fetched successfully!", response)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PublisherResponseDTO>> getById(@PathVariable int id) {
        PublisherResponseDTO response = publisherService.getPublisherById(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Publisher fetched successfully!",  response)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PublisherResponseDTO>> create(@RequestBody PublisherCreateDTO dto) {
        PublisherResponseDTO response = publisherService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponseUtil.success("Publisher created successfully!", response)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PublisherResponseDTO>> update(@PathVariable int id, @RequestBody PublisherUpdateDTO dto){
        PublisherResponseDTO response = publisherService.update(id, dto);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Publisher updated successfully!", response)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable int id){
        publisherService.delete(id);
        return ResponseEntity.ok(
                ApiResponseUtil.success("Publisher deleted successfully!")
        );
    }
}


