package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.user;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired 
	private UserService userService;
	@PostMapping("/save")
	public user saveUser(user User) {
		return userService.savedata(User);
		
	}
	@GetMapping("/getall")
	public List<user> getall(){
		return userService.findalluser();
		
	}
	

}
