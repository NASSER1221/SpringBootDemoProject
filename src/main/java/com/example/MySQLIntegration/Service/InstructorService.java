package com.example.MySQLIntegration.Service;

import com.example.MySQLIntegration.Entity.Department;
import com.example.MySQLIntegration.Entity.Instructor;
import com.example.MySQLIntegration.Exceptions.EntityIdMismatchException;
import com.example.MySQLIntegration.Mapper.InstructorMapper;
import com.example.MySQLIntegration.Repository.DepartmentRepository;
import com.example.MySQLIntegration.Repository.InstructorRepository;
import com.example.MySQLIntegration.RequestObjects.InstructorRequestObject;
import com.example.MySQLIntegration.ResponseObjects.InstructorResponseObject;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.MySQLIntegration.Validations.Validations;

import java.util.List;

/*@Service
@RequiredArgsConstructor
public class InstructorService {

    @Autowired
    private final InstructorRepository instructorRepository;
    private final DepartmentRepository departmentRepository;
    private final InstructorMapper instructorMapper;

    public InstructorDTO createInstructor(InstructorDTO dto) throws Exception {
        Department department=departmentRepository.findById(dto.getDepartmentId()).get();
        if (!dto.getName().isBlank() && dto.getAge() != null && !dto.getAddress().isBlank() && dto.getDepartmentId() != null) {
            Instructor instructor=instructorMapper.toEntity(dto);
            instructor.setDepartment(department);
            instructorRepository.save(instructor);
            return instructorMapper.toDTO(instructor);
        }
        throw new EntityIdMismatchException(Instructor.class,dto.getInstructorId());
    }

    public List<Instructor> getAllInstructors() {
        return (List<Instructor>) instructorRepository.findAll();

    }

    public Instructor getInstructorById(Integer id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor was not found"));
    }

    public Object updateInstructor(InstructorDTO dto) throws Exception {

        if (dto.getInstructorId() != null &&
                instructorRepository.findById(dto.getInstructorId()).isPresent() &&
                departmentRepository.findById(dto.getDepartmentId()).isPresent()) {
            Instructor updatedInstructor = Instructor.builder().id(dto.getInstructorId()).
                    department(departmentRepository.findById(dto.getDepartmentId()).get()).
                    age(dto.getAge()).
                    name(dto.getName()).
                    address(dto.getAddress()).build();
            instructorRepository.save(updatedInstructor);
            return "Instructor updated";
        }
        throw new Exception("instructor or department was not found.");
    }

    public void deleteInstructor(Integer id) {
        Instructor instructor=instructorRepository.findById(id).orElseThrow(()-> new EntityIdMismatchException(Instructor.class,id));
        if (instructor!=null){
            instructorRepository.deleteById(id);
            System.out.println("Instructor deleted");
            return;
        }
        System.out.println("Instructor was not found");
    }
}
*/
@Service
@RequiredArgsConstructor
public class InstructorService {

    @Autowired
    private final InstructorRepository instructorRepository;
    private final DepartmentRepository departmentRepository;
    private final InstructorMapper instructorMapper;


    public static InstructorResponseObject responseToRequest(InstructorRequestObject instructorRequestObject) {
        return InstructorResponseObject.builder().id(instructorRequestObject.getInstructorId())
                .name(instructorRequestObject.getName()).departmentId(instructorRequestObject.getDepartmentId()).build();
    }

    public static InstructorResponseObject toResponseObject(Instructor instructor) throws Exception {
        if (Validations.isNotNull(instructor) && Validations.isNotNull(instructor.getDepartment().getId())) {

            return InstructorResponseObject.builder()
                    .id(instructor.getId())
                    .name(instructor.getName())
                    .departmentId(instructor.getDepartment().getId())
                    .build();
        }
        throw new Exception("instructor cannot be null");
    }

    public InstructorResponseObject createInstructor(InstructorRequestObject requestObject) throws Exception {
        Department department = departmentRepository.findById(requestObject.getDepartmentId()).
                orElseThrow(() -> new Exception("Not found"));

        if (Validations.isNotBlank(requestObject.getName()) && Validations.isPositive(requestObject.getAge()) &&
                Validations.isNotBlank(requestObject.getAddress()) && Validations.isNotNull(requestObject.getDepartmentId())) {

            Instructor instructor = Instructor.builder()
                    .name(requestObject.getName()).age(requestObject.getAge()).
                    address(requestObject.getAddress()).
                    department(department)
                    .build();
            instructorRepository.save(instructor);
            return toResponseObject(instructor);
        }
        throw new Exception("Invalid input or Type mismatch");
    }

    public List<Instructor> getAllInstructors() {
        return (List<Instructor>) instructorRepository.findAll();

    }

    public Instructor getInstructorById(Integer id) throws Exception {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new EntityIdMismatchException(Instructor.class,id));
    }

    public InstructorResponseObject updateInstructor(InstructorRequestObject requestObject) throws Exception {
        Instructor instructor = instructorRepository.findById(requestObject.getInstructorId())
                .orElseThrow(() -> new Exception("Instructor not found"));

        Department department = departmentRepository.findById(requestObject.getDepartmentId())
                .orElseThrow(() -> new Exception("Department not found"));

        if (!Validations.isNotBlank(requestObject.getName()) ||
                !Validations.isPositive(requestObject.getAge()) ||
                !Validations.isNotBlank(requestObject.getAddress()) ||
                !Validations.isNotNull(requestObject.getDepartmentId())) {
            throw new Exception("Invalid input or type mismatch");
        }
        instructor.setName(requestObject.getName());
        instructor.setAge(requestObject.getAge());
        instructor.setAddress(requestObject.getAddress());
        instructor.setDepartment(department);
        instructorRepository.save(instructor);
        return toResponseObject(instructor);
    }


    public void deleteInstructor(Integer instructorId) throws Exception {
        if(Validations.isNotNull(instructorId)) {
            Instructor instructor = instructorRepository.findById(instructorId).
                    orElseThrow(() -> new Exception("instructor was not found"));
            instructor.setIsActive(Boolean.FALSE);
            instructorRepository.save(instructor);
        }
        throw new EntityIdMismatchException(Instructor.class,instructorId);
    }

}

