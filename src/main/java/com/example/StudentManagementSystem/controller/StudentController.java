package com.example.StudentManagementSystem.controller;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import com.example.StudentManagementSystem.dto.StudentDTO;
import com.example.StudentManagementSystem.dto.StudentSearchDTO;
import com.example.StudentManagementSystem.dto.StudentUpdateDTO;
import com.example.StudentManagementSystem.enums.StudentStatus;
import com.example.StudentManagementSystem.service.StudentService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<Page<StudentDTO>> getAllStudents(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(studentService.getAllStudents(page, size));
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long studentId){
        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<StudentSearchDTO>> searchStudents(@RequestBody StudentSearchDTO studentSearchDTO,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size){
        return ResponseEntity.ok(studentService.searchStudents(studentSearchDTO, page, size));
    }

    @PostMapping("/insert")
    public ResponseEntity<StudentDTO> insertStudent(StudentCreateDTO studentCreateDTO){
        return ResponseEntity.ok(studentService.insertStudent(studentCreateDTO));
    }

    @PutMapping("/update/{studentId}")
    public ResponseEntity<StudentUpdateDTO> updateStudent(@PathVariable Long studentId,@RequestBody StudentUpdateDTO studentUpdateDTO){
        return ResponseEntity.ok(studentService.updateStudent(studentId, studentUpdateDTO));
    }

    @PatchMapping("/patch/{studentId}")
    public ResponseEntity<StudentUpdateDTO> patchStudent(@PathVariable Long studentId,@RequestBody StudentStatus status){
        return ResponseEntity.ok(studentService.patchStudent(studentId, status));
    }

    @DeleteMapping
    public void deleteStudent(@PathVariable Long studentId){
        studentService.deleteStudent(studentId);
    }

    @PostMapping(value = "/import", consumes = "multipart/form-data")
    public ResponseEntity<String> importStudents(@RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(studentService.importStudents(file));
    }

    @GetMapping("export")
    public void exportStudents(HttpServletResponse response) throws IOException{
        studentService.exportStudents(response);
    }
}
