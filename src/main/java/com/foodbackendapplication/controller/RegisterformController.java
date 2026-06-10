package com.foodbackendapplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foodbackendapplication.entity.RegisterForm;
import com.foodbackendapplication.service.RegisterFormService;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class RegisterformController {
	
	@Autowired
	RegisterFormService registerFormService;
	
	@PostMapping("/savedregister")
	public ResponseEntity<RegisterForm> saveddetails(@RequestBody RegisterForm registerForm){

	    RegisterForm register =registerFormService.savedregisterdetails(registerForm);
//	    System.out.println("Name: " + registerForm.getFullname());
//	    System.out.println("Email: " + registerForm.getEmail());
//	    System.out.println("Password: " + registerForm.getPassword());
//	    System.out.println("Phone: " + registerForm.getPhonenumber());

	    return ResponseEntity.ok(register);
}
	@GetMapping("/login")
	public ResponseEntity<RegisterForm> getingdata(@RequestParam String Email,
			                                        @RequestParam String password){
		RegisterForm login = registerFormService.gettingdetails(Email,password);
		return ResponseEntity.ok(login);
	}
}
