package com.fixify.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.fixify.backend.model.User;
import com.fixify.backend.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin

public class UserController {

@Autowired
private UserService userService;

@PostMapping("/signup")
public User signup(@RequestBody User user){
return userService.registerUser(user);
}

@PostMapping("/login")
public User login(@RequestBody User user){
return userService.login(user.getEmail(), user.getPassword());
}
}