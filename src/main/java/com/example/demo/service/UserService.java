package com.example.demo.service;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.user;
import com.example.demo.repository.UserRepo;

@Service
public class UserService {
	@Autowired 
	private UserRepo repo;

	public user savedata(user User) {
		// TODO Auto-generated method stub
		return repo.save(User);
	}

	public List<user> findalluser() {
		return repo.findAll();
	}

	

}
