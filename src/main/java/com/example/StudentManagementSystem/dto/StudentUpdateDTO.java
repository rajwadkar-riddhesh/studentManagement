package com.example.StudentManagementSystem.dto;

import com.example.StudentManagementSystem.enums.StudentStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class StudentUpdateDTO {

    private  String studentId;

    @NotNull
    private  String firstName;

    @NotNull
    private String lastName;

    @NotNull
    @Email
    private String email;

    @NotNull
    private Double averageMarks;

    @NotNull
    private StudentStatus status;

    public StudentUpdateDTO() {
    }

    public StudentUpdateDTO(String studentId, String firstName, String lastName, String email, Double averageMarks, StudentStatus status) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.averageMarks = averageMarks;
        this.status = status;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAverageMarks(Double averageMarks) {
        this.averageMarks = averageMarks;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }
}
