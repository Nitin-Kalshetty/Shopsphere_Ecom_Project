package com.rocker.users.service;

import com.rocker.users.dto.UserDTO;
import com.rocker.users.dto.UserRequestDto;
import com.rocker.users.models.User;

public interface UserService {
	
	public UserDTO registerUser(UserRequestDto user);
	public UserDTO getUserDetailsByUserName(String userName);
	public UserDTO getUserDetailsById(Long id);
	public UserDTO updateUserDetails(User user);
	public UserDTO deleteUserById(Long id);
	public UserDTO deleteUserByUserName(String userName);
}
