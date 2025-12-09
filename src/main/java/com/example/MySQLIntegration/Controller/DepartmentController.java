package com.example.MySQLIntegration.Controller;

import com.example.MySQLIntegration.Entity.Department;
import com.example.MySQLIntegration.RequestObjects.DepartmentRequestObject;
import com.example.MySQLIntegration.ResponseObjects.DepartmentResponseObject;
import com.example.MySQLIntegration.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping("/create")
    public DepartmentResponseObject createDepartment(@RequestBody DepartmentRequestObject department) throws Exception {
        return departmentService.createDepartment(department);
    }

    @GetMapping("/getAll")
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/get")
    public Department getDepartment(@RequestParam Integer id) {
        return departmentService.getDepartmentById(id);
    }

    @PutMapping("/update")
    public DepartmentResponseObject updateDepartment(@RequestBody DepartmentRequestObject department) throws Exception {
        return departmentService.updateDepartment(department);
    }

    @DeleteMapping("/delete")
    public String deleteDepartment(@RequestParam Integer id) throws Exception {
        departmentService.deleteDepartment(id);
        return "Department deleted";
    }
}
