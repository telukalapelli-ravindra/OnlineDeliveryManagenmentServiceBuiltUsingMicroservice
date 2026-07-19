package com.flipkart.exception.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorResponseDTO {

	private LocalDateTime time;
	private int statuscode;
	private String error;
	private String message;
}
