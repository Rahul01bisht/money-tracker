package com.rahul.money_tracker.exceptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import java.time.LocalDateTime;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
 private static final Logger log=LoggerFactory.getLogger(GlobalExceptionHandler.class);
 @ExceptionHandler(ResourceNotFoundException.class)
 ResponseEntity<Object> notFound(ResourceNotFoundException e){return error(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(BadRequestException.class)
 ResponseEntity<Object> badRequest(BadRequestException e){return error(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(InvalidCredentialsException.class)
 ResponseEntity<Object> unauthorized(InvalidCredentialsException e){return error(HttpStatus.UNAUTHORIZED,e.getMessage());}
 @ExceptionHandler(UserAlreadyRegisterException.class)
 ResponseEntity<Object> alreadyRegistered(UserAlreadyRegisterException e){return error(HttpStatus.CONFLICT,e.getMessage());}
 // Covers two requests registering the same email at the same moment.
 @ExceptionHandler(DataIntegrityViolationException.class)
 ResponseEntity<Object> conflict(DataIntegrityViolationException e){
  log.warn("Data integrity violation",e);
  return error(HttpStatus.CONFLICT,"Request conflicts with existing data");
 }
 @ExceptionHandler(IllegalArgumentException.class)
 ResponseEntity<Object> illegal(IllegalArgumentException e){return error(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(Exception.class)
 ResponseEntity<Object> other(Exception e){
  log.error("Unexpected error",e);
  return error(HttpStatus.INTERNAL_SERVER_ERROR,"Unexpected server error");
 }
 @Override
 protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException e,HttpHeaders headers,HttpStatusCode status,WebRequest request){
  Map<String,String> errors=new LinkedHashMap<>();
  e.getBindingResult().getFieldErrors().forEach(x->errors.put(x.getField(),x.getDefaultMessage()));
  return ResponseEntity.badRequest().body(Map.of("status",400,"error","Validation failed","details",errors,"time",LocalDateTime.now()));
 }
 // Standard Spring MVC errors (bad JSON, wrong method, unknown URL, ...) keep their own 4xx status.
 @Override
 protected ResponseEntity<Object> handleExceptionInternal(Exception e,Object body,HttpHeaders headers,HttpStatusCode status,WebRequest request){
  HttpStatus s=HttpStatus.valueOf(status.value());
  String message=s==HttpStatus.BAD_REQUEST?"Invalid request: check the JSON body and parameter values":s.getReasonPhrase();
  return ResponseEntity.status(s).headers(headers).body(body(s,message));
 }
 private ResponseEntity<Object> error(HttpStatus s,String m){return ResponseEntity.status(s).body(body(s,m));}
 private Map<String,Object> body(HttpStatus s,String m){return Map.of("status",s.value(),"error",s.getReasonPhrase(),"message",m,"time",LocalDateTime.now());}
}
