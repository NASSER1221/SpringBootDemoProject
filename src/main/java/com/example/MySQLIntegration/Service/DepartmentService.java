package com.example.MySQLIntegration.Service;

import com.example.MySQLIntegration.Entity.Department;
import com.example.MySQLIntegration.Exceptions.EntityIdMismatchException;
import com.example.MySQLIntegration.Exceptions.InvalidEntityInsertion;
import com.example.MySQLIntegration.Repository.DepartmentRepository;
import com.example.MySQLIntegration.RequestObjects.DepartmentRequestObject;
import com.example.MySQLIntegration.ResponseObjects.DepartmentResponseObject;
import com.example.MySQLIntegration.Validations.Validations;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentResponseObject createDepartment(DepartmentRequestObject request) throws Exception {
        if (Validations.isNotBlank(request.getName()) &&
                Validations.isNotNull(request)) {
            Department department = Department.builder()
                    .name(request.getName())
                    .build();
            departmentRepository.save(department);
            return toResponseObject(department);
        }

        throw new InvalidEntityInsertion("Invalid input or type mismatch");
    }


    public List<Department> getAllDepartments() {
        return (List<Department>) departmentRepository.findAll();
    }


    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new EntityIdMismatchException(Department.class,id));
    }


    public DepartmentResponseObject updateDepartment(DepartmentRequestObject request) throws Exception {
        Department existing = departmentRepository.findById(request.getId())
                .orElseThrow(() -> new InvalidEntityInsertion("Department not found"));

        if (Validations.isNotBlank(request.getName())) {
            existing.setName(request.getName());
            departmentRepository.save(existing);
            return toResponseObject(existing);
        }

        throw new InvalidEntityInsertion("Invalid input");
    }


    public void deleteDepartment(Integer id) throws Exception {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        department.setIsActive(Boolean.FALSE);
        departmentRepository.save(department);
    }


    private DepartmentResponseObject toResponseObject(Department department) {
        return DepartmentResponseObject.builder()
                .id(department.getId())
                .name(department.getName())
                .build();
    }
}


