package com.smartbudget.dto;
import com.smartbudget.enums.TransactionType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
public final class TransactionDtos {
 private TransactionDtos(){}
 public record CreateTransactionRequest(
         @NotNull
         @DecimalMin("0.01") BigDecimal amount,
         @NotBlank String description,
         @NotNull LocalDate transactionDate,
         @NotNull TransactionType type,
         UUID categoryId,
         String source) {
 }

 public record TransactionResponse(
         UUID id,
         BigDecimal amount,
         String description,
         LocalDate transactionDate,
         TransactionType type,
         UUID categoryId,
         String categoryName,
         String source){
 }
}
