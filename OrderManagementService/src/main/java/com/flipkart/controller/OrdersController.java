package com.flipkart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flipkart.dto.request.SaveOrdersRequestDTO;
import com.flipkart.dto.response.OrdersResponseDTO;
import com.flipkart.service.OrdersService;

@RestController
@RequestMapping("/order")
public class OrdersController {

	@Autowired
	private OrdersService orderService;
	
	@PostMapping("/save")
	private ResponseEntity<OrdersResponseDTO> saveOrders(@RequestBody SaveOrdersRequestDTO requestDto) {
		
		return ResponseEntity.ok(orderService.save(requestDto));
	}
	
	@GetMapping("/getAll")
	private ResponseEntity<List<OrdersResponseDTO>> getOrders() {
		
		return ResponseEntity.ok(orderService.getAllOrders());
		
	}
	
	@GetMapping("/getById/{id}")
	private ResponseEntity<OrdersResponseDTO> getOrderById(@PathVariable int id){
		
		return ResponseEntity.ok(orderService.getById(id));
	}
}
