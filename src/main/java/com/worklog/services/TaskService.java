package com.worklog.services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.worklog.dto.TaskDTO;
import com.worklog.entities.Employee;
import com.worklog.entities.Status;
import com.worklog.entities.Task;
import com.worklog.exceptions.ValidationException;
import com.worklog.repositories.StatusRepository;
import com.worklog.repositories.TaskRepository;
import com.worklog.repositories.UserRepository;

@Service
public class TaskService {

	@Autowired
	TaskRepository taskRepo;
	@Autowired
	UserRepository userRepo;
	@Autowired
	StatusRepository statusRepo;

	public Task createTask(TaskDTO taskDto) {
		String taskTitle = taskDto.getTitle();
		if (taskTitle == null || taskTitle.strip().length() <= 0) {
			throw new ValidationException("Invalid task title", 4006, HttpStatus.BAD_REQUEST);
		}

		String taskDescription = taskDto.getDescription();
		if (taskDescription == null || taskDescription.strip().length() <= 0) {
			throw new ValidationException("Invalid task description", 4007, HttpStatus.BAD_REQUEST);
		}

		LocalDate taskDeadline = taskDto.getDeadline();
		if (taskDeadline == null) {
			throw new ValidationException("Invalid task deadline", 4008, HttpStatus.BAD_REQUEST);
		}
		else if (taskDeadline.isBefore(LocalDate.now())) {
			throw new ValidationException("Task deadline must be future date", 4009, HttpStatus.BAD_REQUEST);
		}

		String status = taskDto.getStatus();
		if (status == null || status.strip().length() <= 0) {
			throw new ValidationException("Invalid task status", 40013, HttpStatus.BAD_REQUEST);
		}

		Status taskStatus = statusRepo.findByStatus(taskDto.getStatus()).orElseThrow(() -> {
			throw new ValidationException("Invalid status", 4013, HttpStatus.BAD_REQUEST);
		});

		long assignedTo = taskDto.getAssigned_to();
		long createdBy = taskDto.getCreated_by();

		if (assignedTo <= 0) {
			throw new ValidationException("Invalid assigned employee", 4010, HttpStatus.BAD_REQUEST);
		}
		if (createdBy <= 0) {
			throw new ValidationException("Invalid created manager", 4011, HttpStatus.BAD_REQUEST);
		}

		Employee assignedEmployee = userRepo.findById(assignedTo).orElseThrow(() -> {
			throw new ValidationException("Assigned employee records not found", 4011, HttpStatus.BAD_REQUEST);
		});

		Employee manager = userRepo.findById(createdBy).orElseThrow(() -> {
			throw new ValidationException("Created manager records not found", 4012, HttpStatus.BAD_REQUEST);
		});

		Task task = new Task();
		task.setTitle(taskTitle);
		task.setDescription(taskDescription);
		task.setDeadline(taskDeadline);
		task.setStatus(taskStatus);
		task.setAssigned_to(assignedEmployee);
		task.setCreated_by(manager);
		task.setCreated_at(LocalDateTime.now());
		task.setUpdated_at(LocalDateTime.now());

		return taskRepo.save(task);

	}

	public List<Task> getAllTasks() {
		return taskRepo.getAllTasks().orElse(Collections.emptyList());
	}

}
