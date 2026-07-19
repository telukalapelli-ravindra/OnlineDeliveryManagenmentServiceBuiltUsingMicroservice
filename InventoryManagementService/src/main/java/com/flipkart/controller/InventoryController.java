package com.flipkart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flipkart.dto.request.AddInventoryRequestDTO;
import com.flipkart.dto.response.AddInventoryResponseDTO;
import com.flipkart.dto.response.InventoryResponseDTO;
import com.flipkart.service.intefaces.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
	
	@Autowired
	private InventoryService inventoryService;

	@PostMapping("/add")
	public AddInventoryResponseDTO addInventory(@RequestBody AddInventoryRequestDTO requestDto) {
		
		AddInventoryResponseDTO inventory = inventoryService.addInventory(requestDto);
		
		return inventory;
		
	}
	
	@GetMapping("{id}")
	public InventoryResponseDTO getInventory(@PathVariable int id) {
		
		InventoryResponseDTO responseDTO = inventoryService.getInventoryById(id);
		
		return responseDTO;
	}
	
	@GetMapping("allInventories")
	public List<InventoryResponseDTO> getAllInventories(){
		
		return inventoryService.getAllInventories();
		
	}
}
