package com.flipkart.entity.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserSignUpResponseDTO {

	private int userId;
	private String username;
	private String emailId;
	private Long phonenumber;
	private AddressReponseDTO address;
}
