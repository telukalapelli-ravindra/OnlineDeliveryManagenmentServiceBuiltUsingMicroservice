package com.flipkart.entity.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder

public class UserSignUpDTO {

	private String username;
	private String emailId;
	private String password;

	public UserSignUpDTO(String username, String emailId, String password) {
		super();
		this.username = username;
		this.emailId = emailId;
		this.password = password;
	
	}
	
	
}
