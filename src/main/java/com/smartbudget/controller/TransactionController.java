package com.smartbudget.controller;
import com.smartbudget.dto.TransactionDtos.*;
import com.smartbudget.entity.User;
import com.smartbudget.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.time.YearMonth;
import java.util.List;
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {
 private final TransactionService service;

 @PostMapping
 public TransactionResponse create(@AuthenticationPrincipal User u,@Valid @RequestBody CreateTransactionRequest r){
  return service.create(u.getId(),r);
 }

 @GetMapping
 public List<TransactionResponse> all(@AuthenticationPrincipal User u){
  return service.all(u.getId());
 }

 @GetMapping("/month/{month}")
 public List<TransactionResponse> month(@AuthenticationPrincipal User u,@PathVariable String month){
  return service.month(u.getId(),YearMonth.parse(month));
 }
}
