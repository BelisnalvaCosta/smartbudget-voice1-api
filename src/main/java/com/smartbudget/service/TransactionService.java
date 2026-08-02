package com.smartbudget.service;
import com.smartbudget.dto.*;
import com.smartbudget.dto.TransactionDtos.*;
import com.smartbudget.entity.Transaction;
import com.smartbudget.enums.TransactionType;
import com.smartbudget.exception.NotFoundException;
import com.smartbudget.mapper.TransactionMapper;
import com.smartbudget.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Service
@RequiredArgsConstructor
public class TransactionService {
 private final TransactionRepository repo;
 private final UserRepository users;
 private final CategoryRepository categories;
 private final TransactionMapper mapper;

 public TransactionResponse create(UUID uid,CreateTransactionRequest r){
  var u=users.findById(uid).orElseThrow(()->new NotFoundException("Usuário não encontrado."));
  var c=r.categoryId()==null?null:categories.findById(r.categoryId()).orElseThrow(()->new NotFoundException("Categoria não encontrada."));
  var t=Transaction.builder().amount(r.amount()).description(r.description()).transactionDate(r.transactionDate()).type(r.type()).category(c).source(r.source()==null?"MANUAL":r.source()).user(u).build();
  return mapper.toResponse(repo.save(t));
 }

 public List<TransactionResponse> all(UUID uid){
  return repo.findByUserIdOrderByTransactionDateDescCreatedAtDesc(uid).stream().map(mapper::toResponse).toList();
 }

 public List<TransactionResponse> month(UUID uid,YearMonth m){
  return repo.findByUserIdAndTransactionDateBetweenOrderByTransactionDateDesc(uid,m.atDay(1),m.atEndOfMonth()).stream().map(mapper::toResponse).toList();
 }

 public BigDecimal sum(UUID uid,TransactionType type,YearMonth m){
  return repo.sumAmount(uid,type,m.atDay(1),m.atEndOfMonth());
 }
 public TransactionResponse fromAI(UUID uid,AIDtos.ParsedCommand c,CategoryService cs){
  if(c.amount()==null||c.type()==null)throw new IllegalArgumentException("Comando sem valor ou tipo.");
  var cat=cs.getOrCreate(c.category());
  return create(uid,new CreateTransactionRequest(c.amount(),c.description()==null?"Transação por voz":c.description(),c.date()==null?LocalDate.now():c.date(),c.type(),cat==null?null:cat.getId(),"AI"));
 }
}
