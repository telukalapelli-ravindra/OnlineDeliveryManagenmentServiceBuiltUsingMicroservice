package com.flipkart.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemsResponseDTO {

	private int orderItemId;
	private int productId;
	private int itemsQuantity;
	private double totalOrderedItemsPrice;
}
