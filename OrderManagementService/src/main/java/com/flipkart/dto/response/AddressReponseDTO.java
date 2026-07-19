package com.flipkart.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressReponseDTO {

	private int addhressId;
	
	private String street;
	
	private String city;
	
	private int pincode;
	
	private String state;
}
