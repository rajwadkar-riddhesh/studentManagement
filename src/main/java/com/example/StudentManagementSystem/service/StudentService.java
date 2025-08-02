package com.example.StudentManagementSystem.service;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import com.example.StudentManagementSystem.dto.StudentDTO;
import com.example.StudentManagementSystem.dto.StudentSearchDTO;
import com.example.StudentManagementSystem.dto.StudentUpdateDTO;
import com.example.StudentManagementSystem.enums.StudentStatus;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface StudentService {

    Page<StudentDTO> getAllStudents(int page, int size);

    StudentDTO getStudentById(Long studentId);

    Page<StudentSearchDTO> searchStudents(StudentSearchDTO studentSearchDTO, int page, int size);

    StudentDTO insertStudent(StudentCreateDTO studentCreateDTO);

    StudentUpdateDTO updateStudent(Long studentId, StudentUpdateDTO studentUpdateDTO);

    StudentUpdateDTO patchStudent(Long studentId, StudentStatus status);

    void deleteStudent(Long studentId);

    String importStudents(MultipartFile file) throws IOException;

    void exportStudents(HttpServletResponse response) throws IOException;

    void savestudents(StudentCreateDTO studentCreateDTO);
}
