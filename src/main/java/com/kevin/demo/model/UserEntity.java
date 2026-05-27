package com.kevin.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//UserEntity.java
@Entity
@Table(name = "users")
public class UserEntity {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @Column(unique = true, nullable = false)
 private String username;

 @Column(nullable = false)
 private String password; // Store as BCrypt hash, not plain text

 private String role; // e.g., "USER" or "ADMIN"

 public Long getId() {
	return id;
 }

 public void setId(Long id) {
	this.id = id;
 }

 public String getUsername() {
	return username;
 }

 public void setUsername(String username) {
	this.username = username;
 }

 public String getPassword() {
	return password;
 }

 public void setPassword(String password) {
	this.password = password;
 }

 public String getRole() {
	return role;
 }

 public void setRole(String role) {
	this.role = role;
 }

 // Standard getters and setters
 
}
