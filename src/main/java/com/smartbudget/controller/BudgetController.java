package com.smartbudget.controller;
import com.smartbudget.dto.BudgetDtos.*;
import com.smartbudget.entity.User;
import com.smartbudget.service.BudgetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/budgets")
@RequiredArgsConstructor
public class BudgetController {
 private final BudgetService service;

 @PostMapping
 public BudgetResponse create(
         @AuthenticationPrincipal User u,
         @Valid @RequestBody CreateBudgetRequest r){
  return service.create(u.getId(),r);
 }

 @GetMapping
 public List<BudgetResponse> all(
         @AuthenticationPrincipal User u){
  return service.all(u.getId());
 }
}