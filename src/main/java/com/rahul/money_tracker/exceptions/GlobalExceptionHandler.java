package com.rahul.money_tracker.exceptions;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 ResponseEntity<?> notFound(ResourceNotFoundException e){return error(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(BadRequestException.class)
 ResponseEntity<?> badRequest(BadRequestException e){return error(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(IllegalArgumentException.class)
 ResponseEntity<?> illegal(IllegalArgumentException e){return error(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<?> validation(MethodArgumentNotValidException e){
  Map<String,String> errors=new LinkedHashMap<>();
  e.getBindingResult().getFieldErrors().forEach(x->errors.put(x.getField(),x.getDefaultMessage()));
  return ResponseEntity.badRequest().body(Map.of("status",400,"error","Validation failed","details",errors,"time",LocalDateTime.now()));
 }
 @ExceptionHandler(Exception.class)
 ResponseEntity<?> other(Exception e){return error(HttpStatus.INTERNAL_SERVER_ERROR,"Unexpected server error");}
 private ResponseEntity<?> error(HttpStatus s,String m){return ResponseEntity.status(s).body(Map.of("status",s.value(),"error",s.getReasonPhrase(),"message",m,"time",LocalDateTime.now()));}
}
