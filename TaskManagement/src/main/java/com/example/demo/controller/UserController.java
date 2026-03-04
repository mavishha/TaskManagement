package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modell.Users;
import com.example.demo.repository.UserRepo;

@RestController
public class UserController {
	@Autowired
	private UserRepo userrepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@PostMapping("/adduser")
	public Users userRegister(@RequestBody Users user)
	{	
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userrepo.save(user);
	}
	@GetMapping("/getuser")
	public List<Users>getusers(){
		return userrepo.findAll();
	}
}
