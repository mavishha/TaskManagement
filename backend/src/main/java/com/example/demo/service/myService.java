package com.example.demo.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.example.demo.customexception.ResourceNotfound;
import com.example.demo.modell.Users;
import com.example.demo.repository.UserRepo;
@Service
public class myService implements UserDetailsService{
	
	@Autowired
	private UserRepo userrepository;
	@Override
	public UserDetails loadUserByUsername(String email) throws ResourceNotfound {
		Users userdet=userrepository.findByemail(email).orElseThrow(()->new ResourceNotfound("user not found"));
		return User.builder()
				.username(userdet.getEmail ())
				.password(userdet.getPassword())
				.authorities(userdet.getRole())
				.build();
	}

}
