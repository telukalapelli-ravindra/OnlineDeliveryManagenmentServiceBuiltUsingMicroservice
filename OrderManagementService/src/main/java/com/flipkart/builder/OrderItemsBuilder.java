package com.flipkart.builder;

import com.flipkart.dto.request.SaveOrderItemsRequestDTO;
import com.flipkart.dto.response.OrderItemsResponseDTO;
import com.flipkart.entity.OrderItems;

public class OrderItemsBuilder {

	public static OrderItems buildOrderItemsFromSaveOrderRequesstDto(SaveOrderItemsRequestDTO requestDTO) {
		
		return OrderItems.builder()
					.itemsQuantity(requestDTO.getItemsQuantity())
					.productId(requestDTO.getProductId())
					.totalOrderedItemsPrice(requestDTO.getTotalOrderedItemsPrice())
					.build();
		
	}
	
	public static OrderItemsResponseDTO buildOrderItemsResponseDtoFromOrderItems(OrderItems orderItems) {
		
		return OrderItemsResponseDTO.builder()
									.orderItemId(orderItems.getOrderItemId())
									.itemsQuantity(orderItems.getItemsQuantity())
									.productId(orderItems.getProductId())
									.totalOrderedItemsPrice(orderItems.getTotalOrderedItemsPrice())
									.build();
		
	}
}
