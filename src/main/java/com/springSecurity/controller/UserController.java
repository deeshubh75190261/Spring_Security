package com.springSecurity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springSecurity.model.User;
import com.springSecurity.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping("/")
	public List<User> getAllUsers() {

		return this.userService.getAllUsers();
	}

	@GetMapping("/{userId}")
	public User getUser(@PathVariable("userId") String userName) {

		return this.userService.getUser(userName);
	}

	@PostMapping("/")
	public User addUser(@RequestBody User user) {

		userService.addUser(user);

		return user;
	}

}
