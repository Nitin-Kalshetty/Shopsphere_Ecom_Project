package com.rocker.users.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rocker.users.dto.UserDTO;
import com.rocker.users.dto.UserRequestDto;
import com.rocker.users.exceptions.BadRequestException;
import com.rocker.users.exceptions.userExceptions.UserNotFoundException;
import com.rocker.users.models.User;
import com.rocker.users.repository.UserRepository;
import com.rocker.users.service.UserService;
import com.rocker.users.utils.SecurityUtils;
import com.rocker.users.utils.UserUtils;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private SecurityUtils securityUtils;

	@Override
	public UserDTO registerUser(UserRequestDto userRequestDto) {
		 	if (userRepository.existsByUsername(userRequestDto.getUsername())) {
	            throw new BadRequestException("Username already exists");
	        }
	        if (userRepository.existsByEmail(userRequestDto.getEmail())) {
	            throw new BadRequestException("Email already exists");
	        }
	        User userEntity = User.builder()
	                .setUsername(userRequestDto.getUsername())
	                .setEmail(userRequestDto.getEmail())
	                .setPassword(securityUtils.getEncodedPassword(userRequestDto.getPassword()))
	                .setFirstName(userRequestDto.getFirstName())
	                .setLastName(userRequestDto.getLastName())
	                .setRole("CUSTOMER")
	                .build();

	        userEntity.setContact(UserUtils.dtoToContact(userRequestDto, userEntity));
	        userEntity.setAddresses(List.of(UserUtils.dtoToAddress(userRequestDto, userEntity)));

	        User savedUser = userRepository.save(userEntity);
	        
	        return UserDTO.buildFromEntity(savedUser);
	}

	@Override
	public UserDTO getUserDetailsByUserName(String userName) {
		 User user = userRepository.findByUsername(userName).orElseThrow(() -> new UserNotFoundException("User not found with username: " + userName));
	        return UserDTO.buildFromEntity(user);
	}

	@Override
	public UserDTO getUserDetailsById(Long id) {
		User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        return UserDTO.buildFromEntity(user);
	}

	@Override
	public UserDTO updateUserDetails(User user) {
	    User existingUser = userRepository.findById(user.getUserId())
	            .orElseThrow(() -> new UserNotFoundException("User not found with id: " + user.getUserId()));

	    existingUser = User.builder()
	            .setUsername(user.getUsername())
	            .setEmail(user.getEmail())
	            .setFirstName(user.getFirstName())
	            .setLastName(user.getLastName())
	            .setRole(user.getRole())
	            .setContact(user.getContact())
	            .setAddresses(user.getAddresses())
	            .build();

	    User updatedUser = userRepository.save(existingUser);

	    return UserDTO.buildFromEntity(updatedUser);
	}


	@Override
	public UserDTO deleteUserById(Long id) {
		 User user = userRepository.findById(id)
	                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
	        userRepository.delete(user);
	        return UserDTO.buildFromEntity(user);
	}

	@Override
	public UserDTO deleteUserByUserName(String userName) {
		 User user = userRepository.findByUsername(userName)
	                .orElseThrow(() -> new UserNotFoundException("User not found with username: " + userName));
	        userRepository.delete(user);
	        return UserDTO.buildFromEntity(user);
	}

}
