package com.example.MySQLIntegration.Controller;

import com.example.MySQLIntegration.DTO.CourseDTO;
import com.example.MySQLIntegration.Entity.Course;
import com.example.MySQLIntegration.RequestObjects.CourseRequestObject;
import com.example.MySQLIntegration.ResponseObjects.CourseResponseObject;
import com.example.MySQLIntegration.Service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping("/create")
    public CourseResponseObject createCourse(@RequestBody CourseRequestObject course) throws Exception {
        return courseService.createCourse(course);
    }

    @GetMapping("/getAll")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/get")
    public Course getCourse(@RequestParam Integer id) {
        return courseService.getCourseById(id);
    }

    @PutMapping("/update")
    public CourseResponseObject updateCourse(@RequestBody CourseRequestObject course) throws Exception {
        return courseService.updateCourse(course);
    }

    @DeleteMapping("/delete")
    public String deleteCourse(@RequestParam Integer id) throws Exception {
        courseService.deleteCourse(id);
        return "Course deleted";
    }
}
