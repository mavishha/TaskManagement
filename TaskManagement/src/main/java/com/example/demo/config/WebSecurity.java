package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.security.JwtRequestFilter;
import com.example.demo.service.myService;

@Configuration
public class WebSecurity {
	@Bean
	public  JwtRequestFilter authenticationJWTTocken() {
		return new JwtRequestFilter()
;	}
	
	@Autowired
	private myService serv;
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	    http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/login", "/getTask","/getuser","/adduser")
	            .permitAll()
	            .requestMatchers("/task/**").hasAuthority("admin")
	            .anyRequest().authenticated()
	        )
	        .sessionManagement(session -> 
	            session.sessionCreationPolicy(
	                org.springframework.security.config.http.SessionCreationPolicy.STATELESS))
	        .addFilterBefore(authenticationJWTTocken(), 
	            UsernamePasswordAuthenticationFilter.class);

	    return http.build();
	}


	
	
	
  
  @Bean
  public AuthenticationManager authManager(AuthenticationConfiguration authconfig) 
		  throws Exception {
  	return authconfig.getAuthenticationManager();
  }
  
// @Bean
// 	public PasswordEncoder passwordencode() {
//		return NoOpPasswordEncoder.getInstance();
// }
// }
  
  @Bean
  public PasswordEncoder passwordencode() {
      return new BCryptPasswordEncoder();
  }
}
  
  
	


