package com.example.StudentManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentManagement.model.UserModel;
import com.example.StudentManagement.repository.UserRepository;

@Service
public class UserService {
	@Autowired UserRepository userRepository;

	public UserModel save(UserModel usermodel) {
		return userRepository.save(usermodel);
	}

	public List<UserModel> getall() {
		return userRepository.findAll();
	}

	public UserModel getuser(int id) {
		return userRepository.findById(id).orElseThrow(()-> new RuntimeException("user not found"+id));
	}

	public String delete(int id) {
		 userRepository.deleteById(id);
		 return " user sucessfully deleted"+id;
	}

	public UserModel updateid(UserModel user) {
		return userRepository.save(user);
	}
	


	

}
