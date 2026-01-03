package com.example.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MovieNotFoundException.class)
	private ResponseEntity<?> handleMovieNotFoundException(){
		return ResponseEntity.notFound().build();
	}
}
