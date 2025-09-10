package com.user.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.entities.User;
import com.user.servicelayer.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;


	@PostMapping("/create_user")
	public ResponseEntity<?> signup(@RequestBody User user)
	{
		User user1 = userService.create_user(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user1);
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<?> getUserById(@PathVariable long userId)
	{
		User user1 = userService.getUserById(userId);
		return ResponseEntity.ok(user1);
	}
	
	@GetMapping("/allusers")
	public ResponseEntity<List<?>> getAllUsers()
	{
		List<User> user1 = userService.getAllUser();
		return ResponseEntity.ok(user1);
	}
}
