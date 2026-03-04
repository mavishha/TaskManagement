package com.example.demo.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.service.myService;
import com.example.demo.util.JwtUtiltoken;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtRequestFilter extends OncePerRequestFilter {
	@Autowired
	private JwtUtiltoken jwtUtiltoken;
	@Autowired
	private myService myservice;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		final  String authhead=request.getHeader("Authorization");
		if(authhead!=null&&authhead.startsWith("Bearer ")) {
			String token=authhead.substring(7);
			try {
					String username=jwtUtiltoken.getUserNameFromToken(token);
					if(username!=null&&SecurityContextHolder.getContext().getAuthentication()==null) {
						UserDetails userdet=myservice.loadUserByUsername(username);
						if(jwtUtiltoken.validateToken(token, userdet))
						{
							UsernamePasswordAuthenticationToken authtoken=new UsernamePasswordAuthenticationToken(userdet, null,userdet.getAuthorities());
							authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
							SecurityContextHolder.getContext().setAuthentication(authtoken);
						}
					}
			}
			catch(IllegalArgumentException|ExpiredJwtException e) {
				throw new RuntimeException(e.getMessage());
			}
		}
		filterChain.doFilter(request, response);
	}

}
