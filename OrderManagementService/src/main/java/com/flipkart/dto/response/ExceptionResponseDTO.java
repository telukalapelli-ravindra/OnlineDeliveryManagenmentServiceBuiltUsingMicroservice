package com.flipkart.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;

import lombok.Data;


@Data
@AllArgsConstructor
public class ExceptionResponseDTO {

	private LocalDateTime timestamp;
	private int status;
	private String error;
	private String message;

}
