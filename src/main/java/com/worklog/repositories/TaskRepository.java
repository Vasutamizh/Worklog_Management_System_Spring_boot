package com.worklog.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.worklog.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

	@Query(value = "SELECT * FROM task", nativeQuery = true)
	public Optional<List<Task>> getAllTasks();

	@Query(value = "SELECT * FROM task WHERE id=?1", nativeQuery = true)
	public Optional<List<Task>> getTaskById();

}
