package com.springSecurity.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.springSecurity.model.User;

@Service
public class UserService {

	List<User> userList = new ArrayList<>();

	public UserService() {

		userList.add(new User("Deepak", "12345", "Dee@gmail.com"));
		userList.add(new User("Suhas", "11111", "Suhas@gmail.com"));
//		userList.add(new User("Sushant", "22222", "Sushant@gmail.com"));

	}

	public List<User> getAllUsers() {

		return this.userList;
	}

	public User getUser(String userName) {

		return this.userList.stream().filter(user -> user.getUserName().equals(userName)).findAny().orElse(null);
	}

	public User addUser(User user) {

		this.userList.add(user);

		return user;
	}

}
