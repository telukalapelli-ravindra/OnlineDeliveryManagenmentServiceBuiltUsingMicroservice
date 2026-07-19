package com.flipkart.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.GenerationType;

@Entity
@Data
@Builder
@NoArgsConstructor
public class ProductsDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int productId;
	private String productName;
	private String brand;
	private double price;
	private float rating;
	
	public ProductsDetails(int productId, String productName, String brand, double price, float rating) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.brand = brand;
		this.price = price;
		this.rating = rating;
	}
	public ProductsDetails(String productName, String brand, double price, float rating) {
		super();
		this.productName = productName;
		this.brand = brand;
		this.price = price;
		this.rating = rating;
	}
	
	
}
