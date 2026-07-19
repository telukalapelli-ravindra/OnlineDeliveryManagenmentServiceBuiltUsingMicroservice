package com.flipkart.dto.response;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersResponseDTO {

	private int orderId;
	private int userId;
	private String username;
	private double totalPrice;
	private int totalQuantity;
	private Date orderedDate;
	private String status;
	private int pinNumber;
	private String street;
	private String city;
	private String state;
	private String houseNumber;
	private List<OrderItemsResponseDTO> orderItems;
}
