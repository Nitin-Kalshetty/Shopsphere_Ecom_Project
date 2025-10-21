package com.rocker.users.utils;

import com.rocker.users.dto.UserRequestDto;
import com.rocker.users.models.Address;
import com.rocker.users.models.Contact;
import com.rocker.users.models.User;

public class UserUtils {

	public static Contact dtoToContact(UserRequestDto userRequestDto, User userEntity) {
		Contact contact =   Contact.builder()
                .setPhoneNumber(userRequestDto.getPhoneNumber())
                .setAlternateEmail(userRequestDto.getAlternateEmail())
                .setUser(userEntity)
                .build();
		return contact;
	}
	
	
	public static Address dtoToAddress(UserRequestDto userRequestDto, User userEntity) {
		Address address = Address.builder()
                .setStreet(userRequestDto.getStreet())
                .setCity(userRequestDto.getCity())
                .setState(userRequestDto.getState())
                .setPostalCode(userRequestDto.getPostalCode())
                .setCountry(userRequestDto.getCountry())
                .setUser(userEntity)
                .build();
		return address;
		
	}
}
