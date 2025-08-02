package com.example.StudentManagementSystem.batch;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import com.example.StudentManagementSystem.service.StudentService;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;


@Component
public class StudentWriter implements ItemWriter<StudentCreateDTO> {

    private StudentService studentService;

    public StudentWriter(StudentService studentService) {
        this.studentService = studentService;
    }

    @Override
    public void write(Chunk<? extends StudentCreateDTO> chunk) throws Exception {
        for(StudentCreateDTO studentCreateDTO : chunk) {
            studentService.savestudents(studentCreateDTO);
        }
    }
}

