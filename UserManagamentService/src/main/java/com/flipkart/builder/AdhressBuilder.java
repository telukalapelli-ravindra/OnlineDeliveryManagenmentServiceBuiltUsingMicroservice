package com.flipkart.builder;

import com.flipkart.entity.Adhress;
import com.flipkart.entity.dto.request.AddressRequestDTO;
import com.flipkart.entity.dto.response.AddressReponseDTO;

public class AdhressBuilder {

public static AddressReponseDTO buildAddhressResponseDtoFromAddress(Adhress address) {
		
		return	AddressReponseDTO.builder()
						.addhressId(address.getAdhressId())
						.city(address.getCity())
						.state(address.getState())
						.street(address.getStreet())
						.pincode(address.getPincode())
						.build();
		
	}
	
	public static Adhress buildAdhressFromAdhressRequestDto(AddressRequestDTO requestDTO) {
		
		return Adhress.builder()
			.street(requestDTO.getStreet())
			.build();
		
	}
}
