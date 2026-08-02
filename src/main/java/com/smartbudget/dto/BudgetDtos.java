package com.smartbudget.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.UUID;

public final class BudgetDtos {

 private BudgetDtos() {
 }

 public record CreateBudgetRequest(
         @NotNull
         @DecimalMin("0.01")
         BigDecimal limitAmount,

         @NotBlank
         @Pattern(regexp = "\\d{4}-\\d{2}")
         String month,

         UUID categoryId) {
 }

 public record BudgetResponse(
         UUID id,
         BigDecimal limitAmount,
         String month,
         String status,
         UUID categoryId,
         String categoryName) {
 }
}