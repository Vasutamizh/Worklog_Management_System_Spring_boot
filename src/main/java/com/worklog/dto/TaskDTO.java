package com.worklog.dto;

import java.time.LocalDate;

public class TaskDTO {

	private String title;
	private String description;
	private String status;
	private LocalDate deadline;
	private long assigned_to;
	private long created_by;

	public TaskDTO() {

	}

	public TaskDTO(String title, String description, String status, LocalDate deadline, long assigned_to,
			long created_by) {
		super();
		this.title = title;
		this.description = description;
		this.status = status;
		this.deadline = deadline;
		this.assigned_to = assigned_to;
		this.created_by = created_by;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getDeadline() {
		return deadline;
	}

	public void setDeadline(LocalDate deadline) {
		this.deadline = deadline;
	}

	public long getAssigned_to() {
		return assigned_to;
	}

	public void setAssigned_to(long assigned_to) {
		this.assigned_to = assigned_to;
	}

	public long getCreated_by() {
		return created_by;
	}

	public void setCreated_by(long created_by) {
		this.created_by = created_by;
	}

}
