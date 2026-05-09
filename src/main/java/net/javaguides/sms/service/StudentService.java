package net.javaguides.sms.service;

import net.javaguides.sms.dto.StudentDto;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();
    void createStudent(StudentDto student);
    StudentDto getStudentById(Long studentId);

    void updateStudent(StudentDto student);

    StudentDto deleteStudent(Long studentId);



}
