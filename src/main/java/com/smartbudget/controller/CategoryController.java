package com.smartbudget.controller;
import com.smartbudget.dto.CategoryDtos.*;
import com.smartbudget.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
 private final CategoryService service;

 @PostMapping
 public CategoryResponse create(@Valid @RequestBody CreateCategoryRequest r){
  return service.create(r);
 }

 @GetMapping
 public List<CategoryResponse> all(){
  return service.all();
 }
}
