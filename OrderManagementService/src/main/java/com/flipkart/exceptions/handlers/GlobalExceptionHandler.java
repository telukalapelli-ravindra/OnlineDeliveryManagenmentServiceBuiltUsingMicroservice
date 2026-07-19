package com.flipkart.exceptions.handlers;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.flipkart.dto.response.ExceptionResponseDTO;
import com.flipkart.exceptions.OrderNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ExceptionResponseDTO> orderNotFoundExceptionHandler(OrderNotFoundException exception){
		
		ExceptionResponseDTO responseDTO=new ExceptionResponseDTO
				(LocalDateTime.now(),HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.name(), exception.getMessage());
		
		return new ResponseEntity<ExceptionResponseDTO>(responseDTO,HttpStatus.NOT_FOUND);
	}
}
