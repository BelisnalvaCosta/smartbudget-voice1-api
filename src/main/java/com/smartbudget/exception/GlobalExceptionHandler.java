package com.smartbudget.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(NotFoundException.class) ResponseEntity<?> notFound(NotFoundException e){
  return ResponseEntity.status(404).body(Map.of("error",e.getMessage()));
 }

 @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> bad(IllegalArgumentException e){
  return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));
 }

 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e){
  var errors=e.getBindingResult().getFieldErrors().stream().collect(Collectors.toMap(x->x.getField(),x->String.valueOf(x.getDefaultMessage()),(a,b)->a));
  return ResponseEntity.badRequest().body(Map.of("errors",errors));
 }
}
