package com.flipkart.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponseDTO {

private int inventoryId;
	
	private int productId;

	private int sellerId;

	private int warehouseId;
	
	private int availableQuantity;
	private int reservedQuantity;
	private int reorderedLevel;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
}
