package com.flipkart.entity.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AddressReponseDTO {

	private int addhressId;
	
	private String street;
	
	private String city;
	
	private int pincode;
	
	private String state;
}
