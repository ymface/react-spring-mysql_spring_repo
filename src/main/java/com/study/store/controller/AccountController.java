package com.study.store.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.study.store.repository.UserAccountRepository;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins="http://localhost:5173")
public class AccountController {
	
	private final UserAccountRepository userAccountRepo;
	
	public AccountController(UserAccountRepository repo) {
		this.userAccountRepo = repo;
	}
	
	@PostMapping()
	public void MakeNewAccount() {
		
	}
	
	
}
