package com.smartbudget.mapper;

import com.smartbudget.dto.BudgetDtos;
import com.smartbudget.entity.Budget;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BudgetMapper {

 @Mapping(target = "categoryId", source = "category.id")
 @Mapping(target = "categoryName", source = "category.name")
 BudgetDtos.BudgetResponse toResponse(Budget entity);
}
