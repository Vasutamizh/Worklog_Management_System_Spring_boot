package com.worklog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.worklog.entities.Status;
import com.worklog.services.StatusService;

@RestController
@RequestMapping("/status")
public class StatusController {

	@Autowired
	StatusService service;

	@GetMapping
	public List<Status> getAllStatus() {
		return service.getAllStatus();
	}

	@PostMapping
	public Status createStatus(@RequestBody Status status) {
		return service.createStatus(status);
	}
}
