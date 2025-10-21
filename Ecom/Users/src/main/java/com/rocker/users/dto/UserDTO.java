package com.rocker.users.dto;

import java.util.ArrayList;
import java.util.List;

import com.rocker.users.models.Address;
import com.rocker.users.models.Contact;
import com.rocker.users.models.User;

public class UserDTO {

	private Long userId;
	private String username;
    private String firstName;
    private String lastName;
    private String role;
    
    private Contact contact;
    private List<Address> addresses = new ArrayList<>();
    
	private UserDTO(Long userId,String username, String firstName, String lastName, String role, Contact contact,
			List<Address> addresses) {
		super();
		this.userId = userId;
		this.username = username;
		this.firstName = firstName;
		this.lastName = lastName;
		this.role = role;
		this.contact = contact;
		this.addresses = addresses;
	}
	
	public static UserDTO buildFromEntity(User user) {
		return new UserDTO(user.getUserId(),user.getUsername(), user.getFirstName(),user.getLastName(), user.getRole(), user.getContact(),
				user.getAddresses());
	}
	public Long getUserId() {
		return userId;
	}
	
	public String getUsername() {
		return username;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public String getRole() {
		return role;
	}
	public Contact getContact() {
		return contact;
	}

	public List<Address> getAddresses() {
		return addresses;
	}
}