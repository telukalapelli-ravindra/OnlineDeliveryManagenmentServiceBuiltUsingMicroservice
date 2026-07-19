package com.flipkart.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddInventoryResponseDTO {

	private int inventoryId;
	private int productId;
	private int sellerId;
	private int warehouseId;
	private int availableQuantity;
	private LocalDateTime createdAt;
}
