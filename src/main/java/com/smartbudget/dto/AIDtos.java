package com.smartbudget.dto;
import com.smartbudget.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
public final class AIDtos {
 private AIDtos(){}
 public record ParsedCommand(
         String intent,
         BigDecimal amount,
         String description,
         TransactionType type,
         String category,
         LocalDate date){
 }

 public record AIResponse(
         String text,
         ParsedCommand command){
 }
 public record VoiceResponse(
         String transcript,
         AIResponse interpretation){
 }
}