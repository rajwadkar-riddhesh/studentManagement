package com.example.StudentManagementSystem.serviceImpl;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import com.example.StudentManagementSystem.dto.StudentDTO;
import com.example.StudentManagementSystem.dto.StudentSearchDTO;
import com.example.StudentManagementSystem.dto.StudentUpdateDTO;
import com.example.StudentManagementSystem.entity.StudentEntity;
import com.example.StudentManagementSystem.enums.StudentStatus;
import com.example.StudentManagementSystem.mapper.StudentMapper;
import com.example.StudentManagementSystem.repository.StudentRepository;
import com.example.StudentManagementSystem.service.StudentService;
import com.example.StudentManagementSystem.specification.StudentSpecification;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    StudentRepository studentRepository;

    StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public Page<StudentDTO> getAllStudents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("StudentId").ascending());
        return studentRepository.findAll(pageable).map(studentMapper::toDto);
    }

    @Override
    public StudentDTO getStudentById(Long studentId) {
        StudentEntity studentEntity = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        return studentMapper.toDto(studentEntity);
    }

    @Override
    public Page<StudentSearchDTO> searchStudents(StudentSearchDTO studentSearchDTO, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<StudentEntity> searchSpecification = StudentSpecification.studentHelper(studentSearchDTO);

        Page<StudentEntity> studentEntities = studentRepository.findAll(searchSpecification, pageable);
        return studentEntities.map(studentMapper::toSearchDto);
    }

    @Override
    public StudentDTO insertStudent(StudentCreateDTO studentCreateDTO) {
        StudentEntity studentEntity = studentMapper.toEntity(studentCreateDTO);
        return  studentMapper.toDto(studentRepository.save(studentEntity));
    }

    @Override
    public StudentUpdateDTO updateStudent(Long studentId, StudentUpdateDTO studentUpdateDTO) {
        StudentEntity entityExist = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        studentMapper.updateStudentFromDto(studentUpdateDTO, entityExist);
        return studentMapper.toUpdateDto(studentRepository.save(entityExist));
    }

    @Override
    public StudentUpdateDTO patchStudent(Long studentId, StudentStatus status) {
        StudentEntity patchEntity = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));
        return studentMapper.toUpdateDto(studentRepository.save(patchEntity));
    }

    @Override
    public void deleteStudent(Long studentId) {
        StudentEntity deleteEntity = studentRepository.findById(studentId)
                .orElseThrow(()-> new RuntimeException("Student not found with id: " + studentId));
        if (deleteEntity.getStatus() == StudentStatus.ACTIVE){
            studentRepository.delete(deleteEntity);
        }
    }

    @Override
    public String importStudents(MultipartFile file) throws IOException {
        String filename = file.getOriginalFilename();
        if (filename == null || !filename.endsWith(".xlsx")){
            throw new IllegalArgumentException("Only supports .xlsx files");
        }

        Workbook workbook = new XSSFWorkbook(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        sheet.forEach(row -> {
            if (row.getRowNum() != 0){
                StudentEntity studentEntity = new StudentEntity();
                studentEntity.setStudentId( row.getCell(1).getStringCellValue());
                studentEntity.setFirstName(row.getCell(2).getStringCellValue());
                studentEntity.setLastName(row.getCell(3).getStringCellValue());
                studentEntity.setEmail(row.getCell(4).getStringCellValue());
                studentEntity.setAverageMarks(row.getCell(17).getNumericCellValue());
                studentRepository.save(studentEntity);
            }
        });
        return "Data inserted successfully";
    }

    @Override
    public void exportStudents(HttpServletResponse response) throws IOException {

        List<StudentEntity> studentEntities = studentRepository.findAll();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Export-students");

        String [] columns = {"StudentId", "FirstName", "LastName", "Email", "AverageMarks"};

        Font headerFont = workbook.createFont();
        headerFont.setBold(true);

        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFont(headerFont);

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(cellStyle);
        }

        int rowIndex = 1;
        for (StudentEntity studentEntity : studentEntities){
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(studentEntity.getStudentId());
            row.createCell(1).setCellValue(studentEntity.getFirstName());
            row.createCell(2).setCellValue(studentEntity.getLastName());
            row.createCell(3).setCellValue(studentEntity.getEmail());
            row.createCell(4).setCellValue(studentEntity.getAverageMarks());
        }

        response.setContentType("application/vnd/openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=export-students.xlsx");

        workbook.write(response.getOutputStream());
        workbook.close();
    }

    @Override
    public void savestudents(StudentCreateDTO studentCreateDTO) {
        Optional<StudentEntity> studentEntity = Optional.ofNullable(studentRepository.findBystudentIdIgnoreCase(studentCreateDTO.getStudentId()));
        StudentEntity student = new StudentEntity();
        if (studentEntity.isPresent()) {
            student = studentEntity.get();
            student.setFirstName(studentCreateDTO.getFirstName());
            student.setLastName(studentCreateDTO.getLastName());
            student.setEmail(studentCreateDTO.getEmail());
            student.setAverageMarks(studentCreateDTO.getAverageMarks());
        } else {
            student = studentMapper.toEntity(studentCreateDTO);
        }
        studentRepository.save(student);
    }
}
