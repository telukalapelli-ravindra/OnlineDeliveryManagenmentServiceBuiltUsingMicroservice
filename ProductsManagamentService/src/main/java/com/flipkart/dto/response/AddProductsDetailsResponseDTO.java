package com.flipkart.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
public class AddProductsDetailsResponseDTO {

	private int productId;
	private String productName;
	private double price;
	private String brand;
	private float rating;
	
	public AddProductsDetailsResponseDTO(int productId, String productName, double price, String brand, float rating) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.brand = brand;
		this.rating = rating;
	}
	
	
}
