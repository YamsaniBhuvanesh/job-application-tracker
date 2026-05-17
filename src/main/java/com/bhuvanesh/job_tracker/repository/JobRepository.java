package com.bhuvanesh.job_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhuvanesh.job_tracker.entity.Job;
import com.bhuvanesh.job_tracker.entity.User;
import java.util.List;
import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByUser(User user);
    List<Job> findByUserAndStatus(User user, Job.JobStatus status);
    Optional<Job> findByIdAndUser(Long id, User user);
}