package com.example.demo.modell;

import jakarta.persistence.Entity;


public class JwtResponse {
	
	private final String jwttoken;

	public String getJwttoken() {
		return jwttoken;
	}

	public JwtResponse(String jwttoken) {
		super();
		this.jwttoken = jwttoken;
	}
	
}
