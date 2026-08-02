package com.smartbudget.service;
import com.smartbudget.dto.BudgetDtos.*;
import com.smartbudget.entity.Budget;
import com.smartbudget.exception.NotFoundException;
import com.smartbudget.mapper.BudgetMapper;
import com.smartbudget.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
@RequiredArgsConstructor
public class BudgetService {
 private final BudgetRepository repo;
 private final UserRepository users;
 private final CategoryRepository categories;
 private final BudgetMapper mapper;
 public BudgetResponse create(UUID uid,CreateBudgetRequest r){
  var u=users.findById(uid).orElseThrow(()->new NotFoundException("Usuário não encontrado."));
  var c=r.categoryId()==null?null:categories.findById(r.categoryId()).orElseThrow(()->new NotFoundException("Categoria não encontrada."));
  return mapper.toResponse(repo.save(Budget.builder().limitAmount(r.limitAmount()).month(r.month()).category(c).user(u).build()));
 }

 public List<BudgetResponse> all(UUID uid){
  return repo.findByUserIdOrderByMonthDesc(uid).stream().map(mapper::toResponse).toList();}
}
