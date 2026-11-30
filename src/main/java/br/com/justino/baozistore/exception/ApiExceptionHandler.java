package br.com.justino.baozistore.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(RecursoNaoEncontradoException.class)
 public ResponseEntity<Map<String,String>> naoEncontrado(RecursoNaoEncontradoException ex){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro",ex.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,String>> validacao(MethodArgumentNotValidException ex){
  String msg=ex.getBindingResult().getFieldErrors().stream().findFirst().map(e->e.getDefaultMessage()).orElse("Dados inválidos.");
  return ResponseEntity.badRequest().body(Map.of("erro",msg));
 }
}