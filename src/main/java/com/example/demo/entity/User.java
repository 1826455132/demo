package com.example.demo.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

/**
 * @author YJW
 *
 */
@Data
@Entity
@Table(name="user")
public class User {
	@Id
	private String id;
	private String password;
	private int role;
	public User(String id, String password, int role) {
		super();
		this.id = id;
		this.password = password;
		this.role = role;
	}
	public User() {
		super();
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getRole() {
		return role;
	}
	public void setRole(int role) {
		this.role = role;
	}
	
}
