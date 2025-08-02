package com.example.StudentManagementSystem.batch;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.io.IOException;


@Configuration
@EnableBatchProcessing
public class StudentConfig {

    @Bean
    public Job studentJob(JobRepository jobRepository, Step studentStep) {
        return new JobBuilder("studentJob", jobRepository)
                .start(studentStep)
                .build();
    }

    @Bean
    public Step studentStep(JobRepository jobRepository,
                            PlatformTransactionManager transactionManager,
                            ItemReader<StudentCreateDTO> itemReader,
                            ItemWriter<StudentCreateDTO> itemWriter) {
        return new StepBuilder("studentStep", jobRepository)
                .<StudentCreateDTO, StudentCreateDTO>chunk(10, transactionManager)
                .reader(itemReader)
                .writer(itemWriter)
                .build();
    }
}
