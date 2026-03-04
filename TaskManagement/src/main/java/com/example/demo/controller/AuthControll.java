package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modell.AuthModel;
import com.example.demo.modell.JwtResponse;
import com.example.demo.modell.Task;
import com.example.demo.repository.TaskRepo;
import com.example.demo.service.myService;
import com.example.demo.util.JwtUtiltoken;


@RestController
public class AuthControll {
	
//	@Autowired
//	private TaskRepo taskrepo;
//	
//	@GetMapping("/login")
//	public ResponseEntity<String> login(){
//		
//		return ResponseEntity.ok("successfull login");
//	}
//	
//	@GetMapping("/getTask")
//	
//	public List<Task> getTasks(){
//		return taskrepo.findAll();
//	}
	@Autowired
	private myService userService;
	@Autowired
	private JwtUtiltoken jwtutil;
	@Autowired
	private AuthenticationManager authmanager;
	@PostMapping("/login")
	private ResponseEntity<JwtResponse>login(@RequestBody AuthModel authmodel) throws Exception{
		System.out.println("LOGIN METHOD CALLED");
		authenticate(authmodel.getEmail(),authmodel.getPassword());
		final UserDetails userdetails=userService.loadUserByUsername(authmodel.getEmail());
		final String token=jwtutil.generateJwttoken(userdetails);
		return new ResponseEntity<JwtResponse>(new JwtResponse(token),HttpStatus.OK);
	}
	private void authenticate(String email,String password) throws Exception{
		try {
			
			authmanager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
			
		}
		catch(DisabledException e) {
			throw new Exception("user is disabled");
			
		}
		catch(BadCredentialsException e) {
			throw new Exception("Bad credentials");
		}
	}
	
}
