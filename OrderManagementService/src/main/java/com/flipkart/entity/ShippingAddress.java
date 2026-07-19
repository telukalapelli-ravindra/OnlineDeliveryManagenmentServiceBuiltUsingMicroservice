package com.flipkart.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShippingAddress {

	private int pinNumber;
	private String street;
	private String city;
	private String state;
	private String houseNumber;
}
