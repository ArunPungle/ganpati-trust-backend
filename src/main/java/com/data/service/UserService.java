package com.data.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.data.entity.User;
import com.data.repository.UserRepo;

import dto.UserLoginDTO;
import dto.UserRegisterDTO;
import dto.UserResponseDTO;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	public User registerUser(UserRegisterDTO dto) {
		User user = new User();
		user.setFullname(dto.getFullname());
		user.setEmail(dto.getEmail());
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		user.setRole("USER");
		return userRepository.save(user);
	}

	public UserResponseDTO validateUser(UserLoginDTO dto) {
		Optional<User> optionalUser = userRepository.findByEmail(dto.getEmail());
		if(optionalUser.isPresent()) {
			User user =optionalUser.get();
			if(passwordEncoder.matches(dto.getPassword(),user.getPassword())) {
				UserResponseDTO response =new UserResponseDTO();
				response.setId(user.getId());
				response.setName(user.getFullname());
				response.setEmail(user.getEmail());
				response.setRole(user.getRole());
				return response;
			}
		}
		return null;
	}

}
