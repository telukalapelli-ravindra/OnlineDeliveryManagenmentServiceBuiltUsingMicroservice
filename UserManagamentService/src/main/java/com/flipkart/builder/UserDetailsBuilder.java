package com.flipkart.builder;





import com.flipkart.entity.UserDetails;
import com.flipkart.entity.dto.request.UserSignUpDTO;
import com.flipkart.entity.dto.response.UserResponseDTO;
import com.flipkart.entity.dto.response.UserSignUpResponseDTO;


public class UserDetailsBuilder {
	


	public static UserDetails buildUserDetailsFromUserSignUpRequestDTO(UserSignUpDTO signRequestDTO ) {
		
		return UserDetails.builder()
					.username(signRequestDTO.getUsername())
					.emailId(signRequestDTO.getEmailId())
					.password(signRequestDTO.getPassword())
					.build();
		
		
	}
	
	public static UserSignUpResponseDTO buildUserSignUpResponseDTOFromUserDetails(UserDetails user) {
		
		return UserSignUpResponseDTO.builder()
							.userId(user.getUserId())
							.username(user.getUsername())
							.phonenumber(user.getPhoneNumber())
							.emailId(user.getEmailId())
							.address(AdhressBuilder.buildAddhressResponseDtoFromAddress(user.getAddhress()))
							.build();
		
	}
	
	
	public static UserResponseDTO buildUserResponseDtoFromUserDetails(UserDetails user) {
		
		return UserResponseDTO.builder()
						.addhress(AdhressBuilder.buildAddhressResponseDtoFromAddress(user.getAddhress()))
						.emailId(user.getEmailId())
						.phoneNumber(user.getPhoneNumber())
						.userId(user.getUserId())
						.username(user.getUsername())
						.build();
	}
	
	
}

