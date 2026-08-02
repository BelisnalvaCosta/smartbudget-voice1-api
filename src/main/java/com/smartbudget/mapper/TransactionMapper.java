package com.smartbudget.mapper;

import com.smartbudget.dto.TransactionDtos.TransactionResponse;
import com.smartbudget.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

 @Mapping(target = "categoryId", source = "category.id")
 @Mapping(target = "categoryName", source = "category.name")
 TransactionResponse toResponse(Transaction entity);
}
