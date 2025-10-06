package com.cjc.app.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.User;
import com.cjc.app.service.UserService;

@RestController
public class UserController {
	private UserService userservice;

	public UserController(UserService userservice) {
		super();
		this.userservice = userservice;
	}

	/*------------------------------------------------------------------
	 		ResposeEntity CRUD = PostMapping 
	-------------------------------------------------------------------- */
	@PostMapping(value = "/users")
	public ResponseEntity<User> adduser(@RequestBody User user) {
		User savedUser = userservice.saveUser(user);
		if (savedUser != null) {
			return new ResponseEntity<User>(savedUser, HttpStatus.CREATED);
		}
		return new ResponseEntity<User>(HttpStatus.NO_CONTENT);
	}

	/*------------------------------------------------------------------
		ResposeEntity CRUD = PostMapping 
	-------------------------------------------------------------------- */
	@GetMapping(value = "/student")
	public String studentPage() {
		return "Student Page Called..........!";
	}

	/*------------------------------------------------------------------
		ResposeEntity CRUD = PostMapping 
	-------------------------------------------------------------------- */
	@GetMapping(value = "/employee")
	public String employeePage() {
		return "Employee Page Called..........!";
	}

	/*------------------------------------------------------------------
		CRUD = GetMapping 
	-------------------------------------------------------------------- */
	@GetMapping(value = "/admin")
	public String adminPage() {
		return "Admin Page Called..........!";
	}

	/*------------------------------------------------------------------
		CRUD = GetMapping 
	-------------------------------------------------------------------- */
	@GetMapping(value = "/welcome")
	public String welcome() {
		return "Welcome Page Called";
	}

	/*------------------------------------------------------------------
		CRUD = GetMapping 
	-------------------------------------------------------------------- */
	@GetMapping(value = "/home")
	public String homePage() {
		return "Home Page Called";
	}
}
