package com.worklog.services;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.worklog.entities.Employee;
import com.worklog.entities.Role;
import com.worklog.exceptions.ValidationException;
import com.worklog.repositories.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository repo;

	public Employee createEmployee(Employee employee) {

		String name = employee.getName();
		if (name == null || name.strip().length() < 3) {
			throw new ValidationException("Invalid Fullname", 4001, HttpStatus.BAD_REQUEST);
		}
		employee.setName(name.strip());

		// email validation
		String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";

		String email = employee.getEmail();

		if (email == null || !email.matches(emailRegex)) {
			throw new ValidationException("Invalid Email Format", 4002, HttpStatus.BAD_REQUEST);
		}
		
		// password validation (one a-z, one A-Z, one 0-9, one special char, no space)
		String passwordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";

		String password = employee.getPassword();
		if (password == null || !password.matches(passwordRegex)) {
			throw new ValidationException("Password should contains Uppercase, Lowercase, Special Character, Digits",
					4003, HttpStatus.BAD_REQUEST);
		}

		// Role must be either Employee or Manager
		Role role = employee.getRole();
		String roleStr = role.getRole();
		if (!roleStr.equals("EMPLOYEE") && !roleStr.equals("MANAGER")) {
			throw new ValidationException("Invalid Role", 4004, HttpStatus.BAD_REQUEST);
		}


		Employee employeeExists = repo.findByEmail(employee.getEmail()).orElse(null);
		if (employeeExists != null) {
			throw new ValidationException("Email already exists", 5005, HttpStatus.BAD_REQUEST);
		}


		Employee emp = new Employee();
		emp.setName(name);
		emp.setEmail(email);
		emp.setPassword(password);
		emp.setRole(role);
		emp.setActive(true);
		emp.setCreated_at(LocalDateTime.now());

		return repo.save(emp);
	}


	public List<Employee> getAlEmployees() {
		return repo.getAllUsers().orElse(Collections.emptyList());
	}

}
