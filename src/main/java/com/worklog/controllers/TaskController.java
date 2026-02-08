package com.worklog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worklog.dto.TaskDTO;
import com.worklog.entities.Task;
import com.worklog.services.TaskService;

@RestController
@RequestMapping("/task")
public class TaskController {
	
	@Autowired
	TaskService service;

	@GetMapping
	public List<Task> getAllTasks(){
		return service.getAllTasks();
	}

	@PostMapping
	public Task createTask(@RequestBody TaskDTO taskDto) {
		return service.createTask(taskDto);
	}

}