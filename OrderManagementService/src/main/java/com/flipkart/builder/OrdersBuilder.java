package com.flipkart.builder;

import java.util.List;

import com.flipkart.dto.request.SaveOrdersRequestDTO;
import com.flipkart.dto.response.OrderItemsResponseDTO;
import com.flipkart.dto.response.OrdersResponseDTO;
import com.flipkart.entity.OrderItems;
import com.flipkart.entity.Orders;

public class OrdersBuilder {

	public static Orders buildOrdersFromSaveOrdersRequestDto(SaveOrdersRequestDTO requestDto) {
		
		 Orders orders = Orders.builder()
				.userId(requestDto.getUserId())
				.status(requestDto.getStatus())
				.shippingAddress(ShippingAdhressBuilder.buildShippingAdhressFromSaveOrdersRequestDto(requestDto))
				.totalPrice(requestDto.getTotalPrice())
				.totalQuantity(requestDto.getTotalQuantity())
				.build();
		
		List<OrderItems> list = buildListOfOrderItemsFromSaveOrderRequestDto(requestDto);
		list.forEach(n -> n.setOrders(orders));
		
		orders.setOrdersItems(list);
		
		return orders;
		
	}
	
	public static List<OrderItems> buildListOfOrderItemsFromSaveOrderRequestDto(SaveOrdersRequestDTO requestDTO){
		
		return requestDTO.getOrderItems().stream().map(n ->{
			
			return OrderItemsBuilder.buildOrderItemsFromSaveOrderRequesstDto(n);
			
		}).toList();
		
	}
	
	
	public static OrdersResponseDTO buildOrdersResponseDtoFromOrders(Orders orders) {
		 
		return OrdersResponseDTO.builder()
				.city(orders.getShippingAddress().getCity())
				.houseNumber(orders.getShippingAddress().getHouseNumber())
				.orderedDate(orders.getOrderedDate())
				.orderId(orders.getOrderId())
				.status(orders.getStatus())
				.street(orders.getShippingAddress().getStreet())
				.pinNumber(orders.getShippingAddress().getPinNumber())
				.state(orders.getShippingAddress().getState())
				.totalPrice(orders.getTotalPrice())
				.totalQuantity(orders.getTotalQuantity())
				.userId(orders.getUserId())
				.orderItems(buildListOfOrderItemsResponseDtoFromOrderItems(orders))
				.build();
	}
	
	public static List<OrderItemsResponseDTO> buildListOfOrderItemsResponseDtoFromOrderItems(Orders orders){
		
		return orders.getOrdersItems().stream().map(n -> {
			
			return OrderItemsBuilder.buildOrderItemsResponseDtoFromOrderItems(n);
		}).toList();
		
	}
}
