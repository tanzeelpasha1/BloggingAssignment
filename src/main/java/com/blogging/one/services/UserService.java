package com.blogging.one.services;

import java.util.List;


import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.blogging.one.payloads.UserDto;


public interface UserService {
	
	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user, Integer userId);
	UserDto getUserById(Integer userid);
	List<UserDto> getAllusers();
	void deleteUser(Integer userId);
}
