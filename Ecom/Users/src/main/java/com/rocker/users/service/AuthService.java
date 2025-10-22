package com.rocker.users.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.rocker.users.configs.JwtService;
import com.rocker.users.dto.LoginRequestDTO;
import com.rocker.users.dto.LoginResponseDTO;
import com.rocker.users.models.User;

@Service
public class AuthService {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtService jwtService;

	public LoginResponseDTO login(LoginRequestDTO loginRequestDto) {
		
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword()));
				
		User user = (User) authentication.getPrincipal();
		
		String accessToken = jwtService.generateAccessToken(user);
		
		return new LoginResponseDTO(accessToken,user.getUsername());
	}
	
	

}
