package com.smartbudget.dto;
import com.smartbudget.enums.CategoryType;
import jakarta.validation.constraints.NotBlank;
import java.util.UUID;
public final class CategoryDtos {
 private CategoryDtos(){}
 public record CreateCategoryRequest(
         @NotBlank String name,
         CategoryType type){
 }
 public record CategoryResponse(
         UUID id,
         String name,
         CategoryType type,
         boolean active){

 }
}