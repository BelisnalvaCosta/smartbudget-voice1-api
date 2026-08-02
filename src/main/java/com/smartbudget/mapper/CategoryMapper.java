package com.smartbudget.mapper;
import com.smartbudget.dto.CategoryDtos.CategoryResponse;
import com.smartbudget.entity.Category;
import org.mapstruct.Mapper;
@Mapper(componentModel="spring")
public interface CategoryMapper { CategoryResponse toResponse(Category entity); }
