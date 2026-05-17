package com.bhuvanesh.job_tracker.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.bhuvanesh.job_tracker.dto.JobRequest;
import com.bhuvanesh.job_tracker.entity.Job;
import com.bhuvanesh.job_tracker.service.JobService;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<Job> addJob(@RequestBody JobRequest request,
                                      @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(jobService.addJob(request, user.getUsername()));
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs(
                                      @AuthenticationPrincipal UserDetails user,
                                      @RequestParam(required = false) Job.JobStatus status) {
        if (status != null) {
            return ResponseEntity.ok(jobService.getJobsByStatus(user.getUsername(), status));
        }
        return ResponseEntity.ok(jobService.getAllJobs(user.getUsername()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id,
                                         @RequestBody JobRequest request,
                                         @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(jobService.updateJob(id, request, user.getUsername()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id,
                                           @AuthenticationPrincipal UserDetails user) {
        jobService.deleteJob(id, user.getUsername());
        return ResponseEntity.noContent().build();
    }
}