package com.flipkart.service;

import java.util.List;



import com.flipkart.dto.request.SaveOrdersRequestDTO;
import com.flipkart.dto.response.OrdersResponseDTO;

public interface OrdersService {

	public OrdersResponseDTO save(SaveOrdersRequestDTO requestDTO);
	public List<OrdersResponseDTO> getAllOrders();
	public OrdersResponseDTO getById(int orderId);
}
