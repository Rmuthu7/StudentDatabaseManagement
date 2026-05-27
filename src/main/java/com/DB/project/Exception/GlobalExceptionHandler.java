package com.DB.project.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
   
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String , String>> handleNotFound(ResourceNotFoundException excp){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", excp.getMessage()));
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String , String>>  handleValidation(MethodArgumentNotValidException excp){
		Map<String , String> error = new HashMap<>();
		
		excp.getBindingResult().getFieldError().getDefaultMessage();
		return ResponseEntity.badRequest().body(error) ;
		
	}
}
