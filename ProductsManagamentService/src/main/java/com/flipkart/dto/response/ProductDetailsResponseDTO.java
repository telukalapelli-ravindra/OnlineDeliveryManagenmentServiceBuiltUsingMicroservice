package com.flipkart.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductDetailsResponseDTO {

	private int productId;
	private String productName;
	private String brand;
	private double price;
	private float rating;
	
}
