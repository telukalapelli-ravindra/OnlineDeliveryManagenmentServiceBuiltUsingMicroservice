package com.flipkart.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaveOrderItemsRequestDTO {

	private int productId;
	private int itemsQuantity;
	private double totalOrderedItemsPrice;
}
