package com.worklog.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.worklog.entities.Status;

@Repository
public interface StatusRepository extends JpaRepository<Status, Integer> {

	@Query(value = "SELECT * FROM status WHERE status=?1", nativeQuery = true)
	public Optional<Status> findByStatus(String status);

}
