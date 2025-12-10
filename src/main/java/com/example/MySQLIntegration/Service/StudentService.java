package com.example.MySQLIntegration.Service;

import com.example.MySQLIntegration.Entity.Address;
import com.example.MySQLIntegration.Entity.PhoneNumber;
import com.example.MySQLIntegration.Entity.Student;
import com.example.MySQLIntegration.Repository.AddressRepository;
import com.example.MySQLIntegration.Repository.PhoneNumberRepository;
import com.example.MySQLIntegration.Repository.StudentRepository;
import com.example.MySQLIntegration.RequestObjects.StudentRequestObject;
import com.example.MySQLIntegration.ResponseObjects.StudentResponseObject;
import com.example.MySQLIntegration.Validations.Validations;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;


@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final PhoneNumberRepository phoneNumberRepository;
    private final AddressRepository addressRepository;

    private boolean isValidStudentRequest(StudentRequestObject request) {
        return Validations.isNotNull(request) &&
                Validations.isNotNull(request.getId()) &&
                Validations.isNotNull(request.getFirstName()) &&
                Validations.isNotNull(request.getLastName()) &&
                Validations.isNotEmpty(request.getPhoneNumber()) &&
                Validations.isNotNull(request.getGender()) &&
                Validations.isNotNull(request.getDateOfBirth()) &&
                Validations.isNotNull(request.getEmail()) &&
                Validations.isNotNull(request.getAddressId());
    }

    public StudentResponseObject studentToResponse(Student student) throws Exception {
        if (Validations.isNotNull(student.getId()) && Validations.isNotNull(student.getFirstName()) &&
                Validations.isNotNull(student.getLastName()) && Validations.isNotNull(student.getEmail()) &&
                Validations.isNotNull(student.getDateOfBirth()) && Validations.isNotNull(student.getGender())) {

            return StudentResponseObject.builder().id(student.getId()).firstName(student.getFirstName()).
                    lastName(student.getLastName()).dateOfBirth(student.getDateOfBirth()).
                    email(student.getEmail()).gender(student.getGender()).build();
        }
        throw new Exception("Null values are not allowed");
    }

    public StudentResponseObject createStudent(StudentRequestObject requestObject) throws Exception {
        if (isValidStudentRequest(requestObject)) {

            Address address = addressRepository.findById(requestObject.getAddressId()).
                    orElseThrow(() -> new Exception("address was not found for this student"));

            Student student = Student.builder().isActive(true).email(requestObject.getEmail()).
                    firstName(requestObject.getFirstName()).lastName(requestObject.getLastName()).
                    address(address).gender(requestObject.getGender()).
                    dateOfBirth(requestObject.getDateOfBirth()).createdDate(LocalDate.now()).build();

            List<PhoneNumber> phoneNumbers = requestObject.getPhoneNumber().stream().map(phoneNum ->
                    PhoneNumber.builder().student(student).createdDate(LocalDate.now()).number(phoneNum.getNumber())
                            .countryCode(phoneNum.getCountryCode()).inLandLine(phoneNum.getInLandLine()).isActive(true)
                            .build()).toList();

            student.setPhoneNumber(phoneNumbers);
            studentRepository.save(student);
            return studentToResponse(student);
        }
        throw new Exception("Null values are not accepted");
    }

    public StudentResponseObject updateStudent(StudentRequestObject requestObject) throws Exception {

        if (isValidStudentRequest(requestObject)) {

            Student student = studentRepository.findById(requestObject.getId()).orElseThrow(() -> new Exception("the student was not found"));
            Address address = addressRepository.findById(requestObject.getAddressId()).orElseThrow(() -> new Exception("address mismatch"));
            List<PhoneNumber> phoneNumbers = requestObject.getPhoneNumber().stream().
                    map(phoneNumber -> PhoneNumber.builder().student(student)
                            .createdDate(student.getCreatedDate())
                            .number(phoneNumber.getNumber())
                            .countryCode(phoneNumber.getCountryCode())
                            .inLandLine(phoneNumber.getInLandLine())
                            .isActive(true)
                            .updatedDate(LocalDate.now()).id(phoneNumber.getId())
                            .build()).distinct().toList();

            student.setPhoneNumber(phoneNumbers);
            student.setAddress(address);
            student.setEmail(requestObject.getEmail());
            student.setUpdatedDate(LocalDate.now());
            student.setGender(requestObject.getGender());
            student.setDateOfBirth(requestObject.getDateOfBirth());
            student.setFirstName(requestObject.getFirstName());
            student.setLastName(requestObject.getLastName());

            studentRepository.save(student);
            return studentToResponse(student);
        }
        throw new Exception("inputs cannot be null");
    }



    @SneakyThrows
    public List< StudentResponseObject> showAllStudents () {
        return Collections.singletonList((StudentResponseObject) studentRepository.findAll().stream().map(this::studentToResponse).toList());
       /* List<StudentResponseObject> response=new ArrayList<>();
        List<Student> studentList=studentRepository.findAll();
        for (Student student:studentList){
            response.add(studentToResponse(student));
        }
        return response;
    }

        */
    }


    public void deleteStudent(Integer studentId) throws Exception {

        Student student=studentRepository.findById(studentId).
                orElseThrow(()-> new Exception("Student was not found"));
        student.setIsActive(Boolean.FALSE);
        studentRepository.save(student);

    }

    public StudentResponseObject getStudentById(Integer studentId) throws Exception {
        Student student=studentRepository.findById(studentId).
                orElseThrow(()-> new Exception("Student was not found"));

        return studentToResponse(student);
    }
}
