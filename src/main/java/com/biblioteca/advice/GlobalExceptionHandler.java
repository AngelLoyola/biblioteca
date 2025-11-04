package com.biblioteca.advice;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestControllerAdvice public class GlobalExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<?> badRequest(IllegalArgumentException ex){
   return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
 }
 @ExceptionHandler(IllegalStateException.class) public ResponseEntity<?> conflict(IllegalStateException ex){
   return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", ex.getMessage()));
 }
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> validation(MethodArgumentNotValidException ex){
   var field = ex.getBindingResult().getFieldError();
   String msg = field!=null ? field.getField()+" "+field.getDefaultMessage() : "Datos inválidos";
   return ResponseEntity.badRequest().body(Map.of("error", msg));
 }
}