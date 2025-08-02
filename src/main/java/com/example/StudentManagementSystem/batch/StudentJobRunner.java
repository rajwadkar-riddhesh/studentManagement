package com.example.StudentManagementSystem.batch;

import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StudentJobRunner {

    private final JobLauncher jobLauncher;
    private final Job studentJob;

    public StudentJobRunner(JobLauncher jobLauncher, Job studentJob) {
        this.jobLauncher = jobLauncher;
        this.studentJob = studentJob;
    }

    @Scheduled(initialDelay = 5000) // Runs every 5 seconds
    public void run() throws JobInstanceAlreadyCompleteException, JobExecutionAlreadyRunningException, JobParametersInvalidException, JobRestartException {
        System.out.println("Launching job");

        JobParameters parameters = new JobParametersBuilder()
                .addLong("timestamp", System.currentTimeMillis())
                .addString("filePath", "src/main/resources/insert-student-scores.xlsx")
                .toJobParameters();

        JobExecution execution = jobLauncher.run(studentJob, parameters);

        System.out.println("Job Execution Status: " + execution.getStatus());
    }
}
