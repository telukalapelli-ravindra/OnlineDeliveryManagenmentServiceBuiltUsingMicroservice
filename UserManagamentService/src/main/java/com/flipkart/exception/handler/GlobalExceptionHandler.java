package com.flipkart.exception.handler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.flipkart.exception.UserNotFoundException;
import com.flipkart.exception.dto.response.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> userdetailsNotFoundExceptionHandler(UserNotFoundException exception){
		
		ErrorResponseDTO responseDTO=new ErrorResponseDTO
				(LocalDateTime.now(),HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.name(), exception.getMessage());
				
		return new ResponseEntity<ErrorResponseDTO>(responseDTO,HttpStatus.NOT_FOUND);
	}
}
