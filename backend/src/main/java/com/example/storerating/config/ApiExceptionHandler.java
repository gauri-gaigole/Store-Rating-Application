package com.example.storerating.config;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> bad(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("error",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,String>> invalid(MethodArgumentNotValidException e){
  String m=e.getBindingResult().getFieldErrors().isEmpty()?"Invalid input":e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
  return ResponseEntity.badRequest().body(Map.of("error",m));
 }
}
