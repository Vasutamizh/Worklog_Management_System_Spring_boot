package com.worklog.request_dto;

import com.worklog.entities.Employee;

public class CreateEmployeeRequestDTO extends Employee {

	public CreateEmployeeRequestDTO(String name, String email, String password, String role) {
		super(name, email, password, role);
	}
}
