package com.bhuvanesh.job_tracker.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.bhuvanesh.job_tracker.dto.JobRequest;
import com.bhuvanesh.job_tracker.entity.*;
import com.bhuvanesh.job_tracker.repository.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Job addJob(JobRequest request, String email) {
        User user = getUser(email);
        Job job = Job.builder()
                .company(request.getCompany())
                .role(request.getRole())
                .appliedDate(request.getAppliedDate())
                .status(request.getStatus())
                .notes(request.getNotes())
                .user(user)
                .build();
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs(String email) {
        return jobRepository.findByUser(getUser(email));
    }

    public List<Job> getJobsByStatus(String email, Job.JobStatus status) {
        return jobRepository.findByUserAndStatus(getUser(email), status);
    }

    public Job updateJob(Long id, JobRequest request, String email) {
        Job job = jobRepository.findByIdAndUser(id, getUser(email))
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setCompany(request.getCompany());
        job.setRole(request.getRole());
        job.setAppliedDate(request.getAppliedDate());
        job.setStatus(request.getStatus());
        job.setNotes(request.getNotes());

        return jobRepository.save(job);
    }

    public void deleteJob(Long id, String email) {
        Job job = jobRepository.findByIdAndUser(id, getUser(email))
                .orElseThrow(() -> new RuntimeException("Job not found"));
        jobRepository.delete(job);
    }
}