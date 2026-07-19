package com.flipkart.builder;

import com.flipkart.dto.request.SaveOrdersRequestDTO;
import com.flipkart.entity.ShippingAddress;

public class ShippingAdhressBuilder {

	public static ShippingAddress buildShippingAdhressFromSaveOrdersRequestDto(SaveOrdersRequestDTO requestDto) {
		
		return ShippingAddress.builder()
				.city(requestDto.getCity())
				.houseNumber(requestDto.getHouseNumber())
				.pinNumber(requestDto.getPinNumber())
				.state(requestDto.getState())
				.street(requestDto.getStreet())
				.build();
		
	}
}
