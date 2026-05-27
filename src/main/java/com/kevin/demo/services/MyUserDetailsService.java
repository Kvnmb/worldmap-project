package com.kevin.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kevin.demo.model.UserEntity;
import com.kevin.demo.repository.UserRepository;

//MyUserDetailsService.java
@Service
public class MyUserDetailsService implements UserDetailsService {

 @Autowired
 private UserRepository userRepository; // Your standard JpaRepository

 @Override
 public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    // 1. Find your user in the database
	    UserEntity user = userRepository.findByUsername(username)
	            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

	    // 2. Return Spring's internal UserDetails object using the full path
	    return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
	            .password(user.getPassword()) 
	            .roles(user.getRole()) // Ensure user.getRole() is not null (e.g., "USER")
	            .build();
	}
}
