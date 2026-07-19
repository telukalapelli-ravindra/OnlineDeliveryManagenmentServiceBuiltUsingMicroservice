package com.flipkart.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipkart.builder.UserDetailsBuilder;
import com.flipkart.dao.UserDetailsRepo;
import com.flipkart.entity.Adhress;
import com.flipkart.entity.UserDetails;
import com.flipkart.entity.dto.request.UserSignUpDTO;
import com.flipkart.entity.dto.response.UserResponseDTO;
import com.flipkart.entity.dto.response.UserSignUpResponseDTO;
import com.flipkart.exception.UserNotFoundException;
import com.flipkart.service.interfaces.UserDetailsService;

@Service
public class UserDetailsServiceImp implements UserDetailsService {

	@Autowired
	UserDetailsRepo userDao;

	public UserSignUpResponseDTO saveUser(UserSignUpDTO requestDTO) {
		
		UserDetails userDetails = UserDetailsBuilder.buildUserDetailsFromUserSignUpRequestDTO(requestDTO);
		
		Adhress address=new Adhress();
		userDetails.setAddhress(address);
		System.out.println(userDetails);
		
		 UserDetails savedUserDetails = userDao.save(userDetails);
		
	return	UserDetailsBuilder.buildUserSignUpResponseDTOFromUserDetails(savedUserDetails);
	}

	@Override
	public UserResponseDTO getById(int userId) {
		
		UserDetails userDetails = userDao.findById(userId).orElseThrow(UserNotFoundException::new);
		
		return UserDetailsBuilder.buildUserResponseDtoFromUserDetails(userDetails);
		
		
	}
}
