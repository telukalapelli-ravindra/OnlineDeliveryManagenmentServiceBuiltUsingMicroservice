package com.flipkart.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="order_item")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItems {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderItemId;
	private int productId;
	private int itemsQuantity;
	private double totalOrderedItemsPrice;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="orderId")
	private Orders orders;

	@Override
	public String toString() {
		return "OrderItems [orderItemId=" + orderItemId + ", productId=" + productId + ", itemsQuantity="
				+ itemsQuantity + ", totalOrderedItemsPrice=" + totalOrderedItemsPrice + "]";
	}
	
	
	
}
