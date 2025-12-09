package com.example.MySQLIntegration.Repository;

import com.example.MySQLIntegration.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Integer> {

}
