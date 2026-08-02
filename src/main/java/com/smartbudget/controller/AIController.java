package com.smartbudget.controller;
import com.smartbudget.ai.AIService;
import com.smartbudget.dto.AIDtos.*;
import com.smartbudget.entity.User;
import com.smartbudget.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIController {
 private final AIService ai;
 private final TransactionService transactions;
 private final CategoryService categories;

 @PostMapping("/interpret")
 public AIResponse interpret(@RequestBody Map<String,String> b){
  var c=ai.interpret(b.getOrDefault("text",""));
  return new AIResponse("Comando interpretado.",c);
 }
 @PostMapping("/execute")
 public Object execute(@AuthenticationPrincipal User u,@RequestBody Map<String,String> b){
  var c=ai.interpret(b.getOrDefault("text",""));
  if("CREATE_TRANSACTION".equals(c.intent())) return transactions.fromAI(u.getId(),c,categories);
  return new AIResponse("Comando interpretado; nenhuma escrita automática foi executada.",c);
 }
}