package com.flipkart.dto.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaveOrdersRequestDTO {

	private int userId;
	private double totalPrice;
	private int totalQuantity;
	private String status;
	private int pinNumber;
	private String street;
	private String city;
	private String state;
	private String houseNumber;
	private List<SaveOrderItemsRequestDTO> orderItems;
}
