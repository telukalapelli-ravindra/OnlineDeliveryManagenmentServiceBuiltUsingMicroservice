package com.flipkart.service.interfaces;

import com.flipkart.entity.dto.request.UserSignUpDTO;
import com.flipkart.entity.dto.response.UserResponseDTO;
import com.flipkart.entity.dto.response.UserSignUpResponseDTO;

public interface UserDetailsService {

	public UserSignUpResponseDTO saveUser(UserSignUpDTO requestDTO);
	public UserResponseDTO getById(int userId);
}
