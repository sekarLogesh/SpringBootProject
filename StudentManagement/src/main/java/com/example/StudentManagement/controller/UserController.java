package com.example.StudentManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagement.model.UserModel;
import com.example.StudentManagement.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired UserService userService;
	
	@PostMapping("/save")
	public UserModel save(@RequestBody UserModel usermodel) {
		return userService.save(usermodel);
	
		
	}
	@GetMapping("/getall")
	public List<UserModel> getall() {
		return userService.getall();
	}
	
	@GetMapping("/{id}")
	public UserModel getuser(@RequestBody UserModel usermodel, @PathVariable int id) {
		return userService.getuser(id);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id ) {
		return userService.delete(id);
		
	}
	@PutMapping("/{id}")
	public UserModel updateuser(@RequestBody UserModel user,@PathVariable int id) {
		user.setId(id);
		return userService.updateid(user);
	}
	
	
	@PatchMapping("/{id}")
	public UserModel updateuserpatch(@RequestBody UserModel user,@PathVariable int id) {
		user.setId(id);
		return userService.updateid(user);
	}
}
