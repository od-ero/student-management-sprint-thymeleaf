package net.javaguides.sms.controller;


import jakarta.validation.Valid;
import net.javaguides.sms.dto.StudentDto;
import net.javaguides.sms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //handler to handle list students request

    @GetMapping("/students")
    public String listStudents(Model model) {
        List<StudentDto> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        return "students";
    }

    // handler for new students records
    @GetMapping("/students/new")
    public String newStudent(Model model) {
        StudentDto studentDto = new StudentDto();
        model.addAttribute("student", studentDto);
        return "create_student";
    }

    // handler method to save student on submit
    @PostMapping("/post-students")
    public String saveStudent(@Valid @ModelAttribute("student") StudentDto student, BindingResult result,
          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("student", student);
            return "create_student";
        }
        studentService.createStudent(student);
        return "redirect:/students";
    }

   //handle edit students details
@GetMapping("/students/{studentId}/edit")
    public String editStudent(@PathVariable("studentId") Long studentId, Model model) {
        StudentDto student =  studentService.getStudentById(studentId) ;
        model.addAttribute("student", student);
        return "edit_student";

    }

    // submit edit form request

    @PostMapping("/student/{studentId}")
    public String updateStudent(@PathVariable("studentId") Long studentId, @Valid @ModelAttribute("student") StudentDto studentDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("student", studentDto);
            return "edit_student";
        }
        studentDto.setId(studentId);
         studentService.updateStudent(studentDto) ;
        return "redirect:/students";

    }

    //handle delete students details
    @GetMapping("/students/{studentId}/delete")
    public String deleteStudent(@PathVariable("studentId") Long studentId) {
        StudentDto student =  studentService.deleteStudent(studentId) ;
        return "redirect:/students";

    }

    // handle view request
    @GetMapping("/students/{studentId}/view")
    public String viewStudent(@PathVariable("studentId") Long studentId, Model model) {
        StudentDto studentDto =  studentService.getStudentById(studentId) ;
        model.addAttribute("student", studentDto);
        return "view_student";

    }



}
