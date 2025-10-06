package com.blogging.one.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogging.one.payloads.ApiResponse;
import com.blogging.one.payloads.UserDto;
import com.blogging.one.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	private UserService userService;
	
	//POST-create User
	@PostMapping("/")
	public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
		UserDto createdUserDto = this.userService.createUser(userDto);
		return new ResponseEntity<>(createdUserDto, HttpStatus.CREATED);
	}
	//PUT -Update User
	@PutMapping("/update/{id}")
	public ResponseEntity<UserDto> updateUser(@Valid @PathVariable int id, @RequestBody UserDto userDto) {
		UserDto updatedUser = this.userService.updateUser(userDto, id);
		return  ResponseEntity.ok(updatedUser);
	}
	//Get - show user
	@GetMapping("/{userId}")
	public ResponseEntity<UserDto> getUserById(@PathVariable int userId){
		UserDto user = this.userService.getUserById(userId);
		return new ResponseEntity<>(user, HttpStatus.OK);
	}
	@GetMapping()
	public ResponseEntity<List> getAllUsers(){
		List<UserDto> listOfUsers = this.userService.getAllusers();
		return new ResponseEntity<>(listOfUsers, HttpStatus.OK);
	}
	//Delete - delete user
	@DeleteMapping("/{userId}")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable int userId){
		this.userService.deleteUser(userId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("User deleted successfully", true),HttpStatus.OK);
	}
}
