package com.example.StudentManagementSystem.batch;

import com.example.StudentManagementSystem.dto.StudentCreateDTO;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.ItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

@Component
@StepScope
public class StudentReader implements ItemReader<StudentCreateDTO> {

    private final Iterator<Row> rowIterator;
    private final Workbook workbook;

    public StudentReader(@Value("#{jobParameters['filePath']}") String filePath) throws IOException {
        InputStream inputStream = new FileInputStream(filePath);
        this.workbook = new XSSFWorkbook(inputStream);
        Sheet sheet = workbook.getSheetAt(0);
        this.rowIterator = sheet.iterator();
        if (this.rowIterator.hasNext()){ this.rowIterator.next(); }
    }

    @Override
    public StudentCreateDTO read() throws Exception {
        if(!rowIterator.hasNext()) return null;

        Row row = rowIterator.next();
        StudentCreateDTO studentCreateDTO = new StudentCreateDTO();

        DataFormatter formatter = new DataFormatter();

        String studentId = formatter.formatCellValue(row.getCell(1)).trim();
        studentCreateDTO.setStudentId(studentId);

        String firstName = formatter.formatCellValue(row.getCell(2)).trim();
        studentCreateDTO.setFirstName(firstName);

        String lastName = formatter.formatCellValue(row.getCell(3)).trim();
        studentCreateDTO.setLastName(lastName);

        String email = formatter.formatCellValue(row.getCell(4)).trim();
        studentCreateDTO.setEmail(email);

        Double averageMarks = row.getCell(17).getNumericCellValue();
        studentCreateDTO.setAverageMarks(averageMarks);

        return studentCreateDTO;
    }

    public void close() throws IOException {
        workbook.close();
    }
}
