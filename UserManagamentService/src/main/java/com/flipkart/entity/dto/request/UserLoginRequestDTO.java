package com.flipkart.entity.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
public class UserLoginRequestDTO {

	private String emaid;
	private String password;
	public UserLoginRequestDTO(String emaid, String password) {
		super();
		this.emaid = emaid;
		this.password = password;
	}
	
	
}
