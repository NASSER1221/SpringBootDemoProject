package com.example.MySQLIntegration.Controller;

import com.example.MySQLIntegration.Entity.Instructor;
import com.example.MySQLIntegration.RequestObjects.InstructorRequestObject;
import com.example.MySQLIntegration.ResponseObjects.InstructorResponseObject;
import com.example.MySQLIntegration.Service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructor")
@RequiredArgsConstructor
public class InstructorController {
    private final InstructorService instructorService;

    @PostMapping("/create")
    public InstructorResponseObject createInstructor(@RequestBody InstructorRequestObject instructor) throws Exception {
        return instructorService.createInstructor(instructor);
    }

    @GetMapping("/getAll")
    public List<Instructor> getAllInstructors() {
        return instructorService.getAllInstructors();
    }

    @GetMapping("/get")
    public Instructor getInstructor(@RequestParam Integer id) throws Exception {
        return instructorService.getInstructorById(id);
    }

    @PutMapping("/update")
    public InstructorResponseObject updateInstructor(@RequestBody  InstructorRequestObject instructor) throws Exception {
        return instructorService.updateInstructor(instructor);
    }

    @DeleteMapping("/delete")
    public String deleteInstructor(@RequestParam Integer id) throws Exception {
        instructorService.deleteInstructor(id);
        return "Instructor removed";
    }
}
