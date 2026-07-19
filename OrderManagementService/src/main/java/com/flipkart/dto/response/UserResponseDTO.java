package com.flipkart.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {

     private int userId;
	private String emailId;
	private String username;
	private long phoneNumber;
	private AddressReponseDTO addhress;
}
