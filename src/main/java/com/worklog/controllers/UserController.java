package com.worklog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worklog.entities.Employee;
import com.worklog.request_dto.CreateEmployeeRequestDTO;
import com.worklog.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	UserService service;

	@GetMapping
	public List<Employee> getAllUsers() {
		return service.getAlEmployees();
	}
	
	@PostMapping
	public Employee createEmployee(@RequestBody CreateEmployeeRequestDTO employee) {
		return service.createEmployee(employee);
	}

}
