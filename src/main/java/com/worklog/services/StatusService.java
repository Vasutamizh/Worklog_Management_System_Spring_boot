package com.worklog.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.worklog.entities.Status;
import com.worklog.repositories.StatusRepository;

@Service
public class StatusService {
	@Autowired
	StatusRepository statusRepo;

	public Status createStatus(Status status) {
		return statusRepo.save(status);
	}

	public List<Status> getAllStatus() {
		return statusRepo.findAll();
	}
}
