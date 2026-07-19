package com.flipkart.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
public class AddProductDeatailsRequestDTO {
	
	private String productName;
	private double price;
	private String brand;
	public AddProductDeatailsRequestDTO(String productName, double price, String brand) {
		super();
		this.productName = productName;
		this.price = price;
		this.brand = brand;
	}
	
	
	
}
