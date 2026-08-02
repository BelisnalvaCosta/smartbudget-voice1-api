package com.smartbudget.service;
import com.smartbudget.dto.CategoryDtos.*;
import com.smartbudget.entity.Category;
import com.smartbudget.exception.NotFoundException;
import com.smartbudget.mapper.CategoryMapper;
import com.smartbudget.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
@RequiredArgsConstructor
public class CategoryService {
 private final CategoryRepository repo;
 private final CategoryMapper mapper;

 public CategoryResponse create(CreateCategoryRequest r){
  return mapper.toResponse(repo.save(Category.builder().name(r.name().trim()).type(r.type()==null?com.smartbudget.enums.CategoryType.BOTH:r.type()).build()));
 }

 public List<CategoryResponse> all(){
  return repo.findAll().stream().map(mapper::toResponse).toList();
 }

 public Category get(UUID id){
  return repo.findById(id).orElseThrow(()->new NotFoundException("Categoria não encontrada."));
 }

 public Category getOrCreate(String name){if(name==null||name.isBlank())return null;
  return repo.findByNameIgnoreCase(name.trim()).orElseGet(()->repo.save(Category.builder().name(name.trim()).build()));
 }
}
