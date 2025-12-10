package com.example.MySQLIntegration.Service;

import com.example.MySQLIntegration.DTO.CourseDTO;
import com.example.MySQLIntegration.Entity.Course;
import com.example.MySQLIntegration.Entity.Instructor;
import com.example.MySQLIntegration.Repository.CourseRepository;
import com.example.MySQLIntegration.Repository.InstructorRepository;
import com.example.MySQLIntegration.RequestObjects.CourseRequestObject;
import com.example.MySQLIntegration.ResponseObjects.CourseResponseObject;
import com.example.MySQLIntegration.Validations.Validations;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/*
@Service
@RequiredArgsConstructor
public class CourseService {
    @Autowired
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public String createCourse(CourseDTO dto) throws Exception {
        if (dto.getCourseId() != null &&
                !dto.getCourseName().isBlank() &&
                dto.getMark() != null &&
                instructorRepository.findById(dto.getInstructorId()).isPresent()) {
            Course course = Course.builder().courseId(dto.getCourseId()).courseName(dto.getCourseName()).mark(dto.getMark()).
                    instructor(instructorRepository.findById(dto.getInstructorId()).get()).build();
            courseRepository.save(course);
            return "Course Saved";
        } else throw new Exception("invalid Input");
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Object updateCourse(CourseDTO dto) throws Exception {
        if (dto.getCourseId() != null) {
            Course courseToUpdate = courseRepository.findById(dto.getCourseId()).orElseThrow(() -> new Exception("Course was not found"));
            courseToUpdate.setCourseName(dto.getCourseName());
            courseToUpdate.setMark(dto.getMark());
            courseRepository.save(courseToUpdate);
            return "Course Updated";
        } else {
            throw new Exception("Course was not found");
        }

    }

    public void deleteCourse(Integer id) {
        if (courseRepository.findById(id).isPresent()) {
            courseRepository.deleteById(id);
            System.out.println("Course deleted");
            return;
        }
        System.out.println("Course was not found");
    }

}
*/

@Service
@RequiredArgsConstructor
public class CourseService {
    @Autowired
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseResponseObject courseToResponse(Course course) throws Exception {
        if (Validations.isNotNull(course)) {
            return CourseResponseObject.builder()
                    .courseName(course.getCourseName())
                    .courseCode(course.getCourseCode())
                    .build();
        }
        throw new Exception("Course should not be null");
    }


    public CourseResponseObject createCourse(CourseRequestObject requestObject) throws Exception {
        Instructor instructor = instructorRepository.findById(requestObject.getInstructorId()).
                orElseThrow(() -> new Exception("Instructor was not found"));
        if (Validations.isNotNull(requestObject.getCourseId()) &&
                Validations.isNotBlank(requestObject.getCourseName()) &&
                Validations.isNotNull(requestObject.getMark())) {
            Course course = Course.builder().courseId(requestObject.getCourseId()).
                    courseName(requestObject.getCourseName()).
                    mark(requestObject.getMark()).
                    instructor(instructor).build();
            courseRepository.save(course);
            return courseToResponse(course);
        } else throw new Exception("invalid Input");
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public CourseResponseObject updateCourse(CourseRequestObject requestObject) throws Exception {
        if (Validations.isNotNull(requestObject)) {
            Course courseToUpdate = courseRepository.findById(requestObject.getCourseId())
                    .orElseThrow(() -> new Exception("Course was not found"));

            courseToUpdate.setCourseName(requestObject.getCourseName());
            courseToUpdate.setMark(requestObject.getMark());
            courseRepository.save(courseToUpdate);
            return courseToResponse(courseToUpdate);
        } else {
            throw new Exception("Course was not found");
        }

    }

    public void deleteCourse(Integer id) throws Exception {

        Course course = courseRepository.findById(id).orElseThrow(() -> new Exception("Course was not found"));
        if (Validations.isNotNull(course)) {
            course.setIsActive(Boolean.FALSE);
            courseRepository.save(course);
        }
    }

}
