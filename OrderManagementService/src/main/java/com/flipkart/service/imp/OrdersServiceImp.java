package com.flipkart.service.imp;


import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.flipkart.builder.OrdersBuilder;
import com.flipkart.dto.request.SaveOrdersRequestDTO;
import com.flipkart.dto.response.OrdersResponseDTO;
import com.flipkart.dto.response.UserResponseDTO;
import com.flipkart.entity.Orders;
import com.flipkart.exceptions.OrderNotFoundException;
import com.flipkart.repository.OrdersRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrdersServiceImp implements com.flipkart.service.OrdersService{

	@Autowired
	private OrdersRepository orderRepo;
	
	@Autowired
	private RestTemplate restTemplate;
	

	@Override
	public OrdersResponseDTO save(SaveOrdersRequestDTO requestDTO) {
		
		Orders orders = OrdersBuilder.buildOrdersFromSaveOrdersRequestDto(requestDTO);
		
		log.debug("Orders are copied From DTO to Entity: {}",orders);
		
		Orders savedOrders = orderRepo.save(orders);
		
		log.debug("Saved Orders in DB: {}",savedOrders);
		
		OrdersResponseDTO responseDTO = OrdersBuilder.buildOrdersResponseDtoFromOrders(savedOrders);
		UserResponseDTO userResponseDTO = restTemplate.getForObject("http://UserManagement/user//get/"+responseDTO.getUserId(), UserResponseDTO.class);
		  responseDTO.setUsername(userResponseDTO.getUsername());
		log.debug("OrdersReponseDTO :{}",requestDTO);
		return responseDTO;
	}


	@Override
	public List<OrdersResponseDTO> getAllOrders() {
		
		List<Orders> listOfOrders = orderRepo.findAll();
		
		 List<OrdersResponseDTO> list = listOfOrders.stream()
					.map(n -> {
						
						return OrdersBuilder.buildOrdersResponseDtoFromOrders(n);
					}).toList();
		
		 return list;
		
	}
	
	@Override
	public OrdersResponseDTO getById(int orderId) {
		
		  Orders orders = orderRepo.findById(orderId).orElseThrow(
				  OrderNotFoundException::new
				  );
		  
		  OrdersResponseDTO responseDTO = OrdersBuilder.buildOrdersResponseDtoFromOrders(orders);
		
	
		UserResponseDTO userResponseDTO = restTemplate.getForObject("http://localhost:8080/user//get/"+responseDTO.getUserId(), UserResponseDTO.class);
		  responseDTO.setUsername(userResponseDTO.getUsername());
		return  responseDTO;
	}

	
}
