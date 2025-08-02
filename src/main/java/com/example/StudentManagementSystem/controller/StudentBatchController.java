package com.example.StudentManagementSystem.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students/batch")
public class StudentBatchController {

    private final JobLauncher jobLauncher;
    private final Job studentJob;

    public StudentBatchController(JobLauncher jobLauncher, Job studentJob) {
        this.jobLauncher = jobLauncher;
        this.studentJob = studentJob;
    }

    @PostMapping("/import")
    public ResponseEntity<String> importStudents(@RequestParam String filePath) {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addString("filePath", filePath)
                    .addLong("timestamp", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(studentJob, jobParameters);
            return ResponseEntity.ok("Job started!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Job failed: " + e.getMessage());
        }
    }
}

