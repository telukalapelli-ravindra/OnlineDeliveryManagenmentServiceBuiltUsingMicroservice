package com.flipkart.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddInventoryRequestDTO {

	private int productId;
	private int sellerId;
	private int availableQuantity;
	private int warehouseId;
}
