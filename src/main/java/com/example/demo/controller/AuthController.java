package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.config.JwtProvider;
import com.example.demo.dto.LoginResponse;
import com.example.demo.model.User;
import com.example.demo.service.CustomUserDetailsService;
import com.example.demo.service.UserService;

// this is authController
@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private UserService userService;
	

	 BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(10);
	 
	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@PostMapping("/signup")
	public ResponseEntity<LoginResponse> signup(@RequestBody User user) throws Exception{		
		boolean isUserExists=userService.isEmailExists(user.getEmail());
		if(isUserExists)throw new Exception ("User already exists");
		user.setPassword(encoder.encode(user.getPassword()));
		User savedUser=userService.createUser(user);
		 Authentication auth = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
		 SecurityContextHolder.getContext().setAuthentication(auth);
		 String jwt=JwtProvider.generateToken(auth,savedUser.getId());
		 LoginResponse response=new LoginResponse();
		response.setName(savedUser.getName());
		response.setMessage("User is created successfully");
		response.setToken(jwt);
		return new ResponseEntity<>(response,HttpStatus.CREATED);
	}
	
	@PostMapping("/signin")
	public ResponseEntity<LoginResponse> signin(@RequestBody User user) throws Exception{	
		 Authentication auth = authenticate(user.getEmail(),user.getPassword());
		 SecurityContextHolder.getContext().setAuthentication(auth);
			User savedUser=userService.findByEmail(user.getEmail());
		 String jwt=JwtProvider.generateToken(auth,savedUser.getId());
		
		 LoginResponse response=new LoginResponse();
			response.setName(auth.getName());
			response.setMessage("Logged in successfully");
			response.setToken(jwt);
			return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	
	private Authentication authenticate(String userName, String password) throws Exception {
		UserDetails userDetails =customUserDetailsService.loadUserByUsername(userName);
		if(userDetails==null) {
			throw new Exception("invalid username");
		};
		 if (!encoder.matches(password, userDetails.getPassword())) {
            throw new Exception("Invalid password");
        }
		return new UsernamePasswordAuthenticationToken(userDetails,password, userDetails.getAuthorities());
	}	
}