package com.worklog.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(length = 100)
	private String title;

	@Column(length = 1000)
	private String description;

	@ManyToOne
	@JoinColumn(name = "status_id")
	private Status status;

	private LocalDate deadline;

	@ManyToOne
	@JoinColumn(name = "assigned_to")
	private Employee assigned_to;

	@ManyToOne
	@JoinColumn(name = "created_by")
	private Employee created_by;

	private LocalDateTime created_at = LocalDateTime.now();

	private LocalDateTime updated_at = LocalDateTime.now();


	public Task() {

	}

	public Task(String title, String description, Status status, LocalDate deadline, Employee assigned_to,
			Employee created_by) {
		super();
		this.title = title;
		this.description = description;
		this.status = status;
		this.deadline = deadline;
		this.assigned_to = assigned_to;
		this.created_by = created_by;
		this.created_at = LocalDateTime.now();
		this.updated_at = LocalDateTime.now();
	}

	public Task(long id, String title, String description, Status status, LocalDate deadline, Employee assigned_to,
			Employee created_by, LocalDateTime created_at, LocalDateTime updated_at) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.status = status;
		this.deadline = deadline;
		this.assigned_to = assigned_to;
		this.created_by = created_by;
		this.created_at = created_at;
		this.updated_at = updated_at;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public LocalDate getDeadline() {
		return deadline;
	}

	public void setDeadline(LocalDate deadline) {
		this.deadline = deadline;
	}

	public Employee getAssigned_to() {
		return assigned_to;
	}

	public void setAssigned_to(Employee assigned_to) {
		this.assigned_to = assigned_to;
	}

	public Employee getCreated_by() {
		return created_by;
	}

	public void setCreated_by(Employee created_by) {
		this.created_by = created_by;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}

	public LocalDateTime getUpdated_at() {
		return updated_at;
	}

	public void setUpdated_at(LocalDateTime updated_at) {
		this.updated_at = updated_at;
	}

}
