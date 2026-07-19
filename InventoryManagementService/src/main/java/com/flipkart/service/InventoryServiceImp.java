package com.flipkart.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipkart.dao.InventoryRepository;
import com.flipkart.dto.request.AddInventoryRequestDTO;
import com.flipkart.dto.response.AddInventoryResponseDTO;
import com.flipkart.dto.response.InventoryResponseDTO;
import com.flipkart.entity.Inventory;
import com.flipkart.service.intefaces.InventoryService;

@Service
public class InventoryServiceImp  implements InventoryService{
	
	@Autowired
	private InventoryRepository inventoryRepo;

	@Override
	public AddInventoryResponseDTO addInventory(AddInventoryRequestDTO requestDto) {
		
		Inventory inventory=new Inventory();
		BeanUtils.copyProperties(requestDto, inventory);
		
		Inventory savedInventory = inventoryRepo.save(inventory);
		
		AddInventoryResponseDTO responseDto=new AddInventoryResponseDTO();
		
		BeanUtils.copyProperties(savedInventory,responseDto);
		
		return responseDto;
	}

	@Override
	public InventoryResponseDTO getInventoryById(int id) {
		
		  Inventory inventory = inventoryRepo.findById(id).orElseThrow();
		  
		  InventoryResponseDTO responseDto=new InventoryResponseDTO();
		  
		  BeanUtils.copyProperties(inventory, responseDto);
		
		return responseDto;
	}

	@Override
	public List<InventoryResponseDTO> getAllInventories() {
		
		List<Inventory> listOfInventories = inventoryRepo.findAll();
		
		List<InventoryResponseDTO> listOfInventoryResponseDto = listOfInventories.stream()
							.map( n ->{
								
								InventoryResponseDTO responseDto=new InventoryResponseDTO();
								
								BeanUtils.copyProperties(n,responseDto);
								return responseDto;
							}).toList();
		
		return listOfInventoryResponseDto;
	}

}
