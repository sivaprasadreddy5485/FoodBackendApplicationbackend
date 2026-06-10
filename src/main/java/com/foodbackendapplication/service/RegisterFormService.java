package com.foodbackendapplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foodbackendapplication.entity.RegisterForm;
import com.foodbackendapplication.repository.RegisterFormRepository;

@Service
public class RegisterFormService {
	
	@Autowired
	RegisterFormRepository registerFormRepository;

	public  RegisterForm savedregisterdetails(RegisterForm registerForm) {
		return registerFormRepository.save(registerForm);
	}

	public RegisterForm gettingdetails(String Email, String password) {
		return registerFormRepository.findByEmailAndPassword(Email, password);
	}

}
