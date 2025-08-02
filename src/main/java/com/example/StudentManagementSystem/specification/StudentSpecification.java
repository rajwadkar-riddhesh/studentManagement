package com.example.StudentManagementSystem.specification;


import com.example.StudentManagementSystem.dto.StudentSearchDTO;
import com.example.StudentManagementSystem.entity.StudentEntity;
import com.example.StudentManagementSystem.enums.StudentStatus;
import org.springframework.data.jpa.domain.Specification;

public class StudentSpecification {

    public static Specification<StudentEntity> hasFirstName(String firstName){
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.like(root.get("firstname"), firstName));
    }

    public static Specification<StudentEntity> hasLastName(String lastName){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(root.get("lastName"), lastName);
    }

    public static Specification<StudentEntity> hasEmail(String email){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("email"), email);
    }

    public static Specification<StudentEntity> averageMarksLesserThan(Double averageMarks){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("averageMarks"), averageMarks);
    }

    public static Specification<StudentEntity> statusIs(StudentStatus status){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<StudentEntity> studentHelper(StudentSearchDTO studentSearchDTO){
        Specification<StudentEntity> specification = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(studentSearchDTO.getFirstName() != null){
            specification = specification.and(StudentSpecification.hasFirstName(studentSearchDTO.getFirstName()));
        }

        if (studentSearchDTO.getLastName() != null){
            specification = specification.and(StudentSpecification.hasLastName(studentSearchDTO.getLastName()));
        }

        if(studentSearchDTO.getEmail() != null){
            specification = specification.and(StudentSpecification.hasEmail(studentSearchDTO.getEmail()));
        }

        if(studentSearchDTO.getStatus() != null) {
            specification = specification.and(StudentSpecification.statusIs(studentSearchDTO.getStatus()));
        }

        return specification;
    }
}
