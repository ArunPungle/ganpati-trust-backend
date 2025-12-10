package com.data.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.service.UserService;

import dto.UserLoginDTO;
import dto.UserRegisterDTO;
import dto.UserResponseDTO;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody UserRegisterDTO dto){
		try {
			userService.registerUser(dto);
			return ResponseEntity.ok("User Registered Successfully");
		}catch(Exception e) {
			return ResponseEntity.badRequest().body("Registration failed: "+e.getMessage());
		}
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<?>login(@RequestBody UserLoginDTO dto){
		UserResponseDTO user = userService.validateUser(dto);
		if(user != null) {
			return ResponseEntity.ok(user);
		}else {
			return ResponseEntity.status(401).body("Invalid email or password");
		}
	}

}
