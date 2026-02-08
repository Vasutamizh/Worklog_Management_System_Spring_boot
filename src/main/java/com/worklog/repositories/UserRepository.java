package com.worklog.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.worklog.entities.Employee;

public interface UserRepository extends JpaRepository<Employee, Long> {

	@Query(value = "SELECT * FROM employees WHERE active=true", nativeQuery = true)
	public Optional<List<Employee>> getAllUsers();
	
	
	@Query(value = "SELECT * FROM employees WHERE email = ?1", nativeQuery = true)
	public Optional<Employee> findByEmail(String email);
}
