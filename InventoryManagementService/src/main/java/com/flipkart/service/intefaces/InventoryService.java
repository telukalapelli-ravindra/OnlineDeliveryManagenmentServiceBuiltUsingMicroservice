package com.flipkart.service.intefaces;

import java.util.List;

import com.flipkart.dto.request.AddInventoryRequestDTO;
import com.flipkart.dto.response.AddInventoryResponseDTO;
import com.flipkart.dto.response.InventoryResponseDTO;

public interface InventoryService {

	public AddInventoryResponseDTO addInventory(AddInventoryRequestDTO requestDto);
	
	public InventoryResponseDTO getInventoryById(int id);
	public List<InventoryResponseDTO> getAllInventories();
}
