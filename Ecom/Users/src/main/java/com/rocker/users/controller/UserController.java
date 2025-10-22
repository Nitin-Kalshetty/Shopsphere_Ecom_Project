package com.rocker.users.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rocker.users.dto.UserDTO;
import com.rocker.users.dto.UserRequestDto;
import com.rocker.users.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userService;

	@PostMapping("/registerUser")
	public ResponseEntity<UserDTO> registerUser(@Valid @RequestBody UserRequestDto user) {
	    UserDTO savedUser = userService.registerUser(user);
	    URI location = URI.create("/user/" + savedUser.getUserId());
	    return ResponseEntity.created(location).body(savedUser);
	}

	@GetMapping("/getByUsername")
	public ResponseEntity<UserDTO> getByUserName(@RequestParam("username") String username) {
	    UserDTO user = userService.getUserDetailsByUserName(username);
	    URI location = URI.create("/user/" + user.getUserId());
	    return ResponseEntity.created(location).body(user);
	}
}
