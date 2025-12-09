package com.example.MySQLIntegration.Repository;

import com.example.MySQLIntegration.Entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InstructorRepository extends JpaRepository<Instructor,Integer> {

    @Query("SELECT c.mark FROM Course c WHERE c.courseId=:courseId")
    List<Integer> findAllMarksFromACourse (Integer courseId);

    @Query("SELECT COUNT(i) FROM Instructor i")
    Integer numberOfInstructors();

    @Query("SELECT i FROM Instructor i WHERE i.name=:name")
    Instructor findByName(String name);


}
