package com.flipkart.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="inventory",
		uniqueConstraints = {
			@UniqueConstraint(
					columnNames = {
							 "product_id",
				                "seller_id",
				                "warehouse_id"
					}
					)
		}
		)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Inventory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int inventoryId;
	
	@Column(name="product_id", nullable =  false)
	private int productId;
	
	@Column(name="seller_id", nullable = false)
	private int sellerId;
	
	@Column(name="warehouse_id", nullable = false)
	private int warehouseId;
	
	private int availableQuantity;
	private int reservedQuantity;
	private int reorderedLevel;
	
	@Column(name="created_At", insertable = false,updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name="updated_At")
	private LocalDateTime updatedAt;
	
	
}
