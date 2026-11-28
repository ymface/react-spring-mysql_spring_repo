package com.study.store.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UserAccount {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;
	
	public String name;
	public int age;
	
	public UserAccount() {}
	public UserAccount(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public Long getId() { return id; }
	public String getName() { return name; }
	public int getAge() { return age; }
	
	public void setId(Long id) { this.id = id; }
	public void setName(String name) { this.name = name; }
	public void setAge(int age) { this.age = age; }
}
