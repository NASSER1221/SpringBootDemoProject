package com.example.MySQLIntegration.Controller;

import com.example.MySQLIntegration.RequestObjects.StudentRequestObject;
import com.example.MySQLIntegration.ResponseObjects.StudentResponseObject;
import com.example.MySQLIntegration.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/create")
    public StudentResponseObject createStudent(@RequestBody StudentRequestObject studentRequest) throws Exception {
        return studentService.createStudent(studentRequest);
    }

    @GetMapping("/getAll")
    public List<StudentResponseObject> getAllStudents() {
        return studentService.showAllStudents();
    }

    @GetMapping("/get/{id}")
    public StudentResponseObject getStudentById(@PathVariable Integer id) throws Exception {
        return studentService.getStudentById(id);
    }

    @PutMapping("/update/{id}")
    public StudentResponseObject updateStudent(@RequestBody StudentRequestObject studentRequest) throws Exception {
        return studentService.updateStudent(studentRequest);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) throws Exception {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
}
