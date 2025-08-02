package com.example.StudentManagementSystem.mapper;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import com.example.StudentManagementSystem.dto.StudentDTO;
import com.example.StudentManagementSystem.dto.StudentSearchDTO;
import com.example.StudentManagementSystem.dto.StudentUpdateDTO;
import com.example.StudentManagementSystem.entity.StudentEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentEntity toEntity(StudentCreateDTO studentCreateDTO);

    StudentDTO toDto(StudentEntity studentEntity);

    StudentUpdateDTO toUpdateDto(StudentEntity studentEntity);

    StudentSearchDTO toSearchDto( StudentEntity studentEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateStudentFromDto(StudentUpdateDTO studentUpdateDTO,@MappingTarget StudentEntity entityExist);
}