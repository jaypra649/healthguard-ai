package com.healthpredict.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.*;
import java.util.Map;
@RestControllerAdvice
public class ApiErrors {
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<?> invalid(MethodArgumentNotValidException e) {
    var f = e.getBindingResult().getFieldErrors().get(0);
    return ResponseEntity.badRequest().body(Map.of("error", f.getField() + " " + f.getDefaultMessage()));
  }
  @ExceptionHandler(HttpClientErrorException.class)
  ResponseEntity<?> ml(HttpClientErrorException e) {
    return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
  }
  @ExceptionHandler(RestClientException.class)
  ResponseEntity<?> down(RestClientException e) {
    return ResponseEntity.status(503).body(Map.of("error", "Prediction service is unavailable. Try again shortly."));
  }
}
