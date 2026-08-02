package com.smartbudget.controller;
import com.smartbudget.entity.User;
import com.smartbudget.enums.TransactionType;
import com.smartbudget.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.Map;
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
 private final TransactionService service;

 @GetMapping public Map<String,Object> dashboard(@AuthenticationPrincipal User u,@RequestParam(required=false) String month){
  YearMonth m=month==null?YearMonth.now():YearMonth.parse(month);
  BigDecimal income=service.sum(u.getId(),TransactionType.INCOME,m);
  BigDecimal expense=service.sum(u.getId(),TransactionType.EXPENSE,m);
  return Map.of("month",m.toString(),"income",income,"expense",expense,"savings",income.subtract(expense));
 }
}
