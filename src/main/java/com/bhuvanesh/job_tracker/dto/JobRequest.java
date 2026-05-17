package com.bhuvanesh.job_tracker.dto;

import lombok.Data;
import java.time.LocalDate;
import com.bhuvanesh.job_tracker.entity.Job;

@Data
public class JobRequest {
    private String company;
    private String role;
    private LocalDate appliedDate;
    private Job.JobStatus status;
    private String notes;
}