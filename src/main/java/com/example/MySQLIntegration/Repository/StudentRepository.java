package com.example.MySQLIntegration.Repository;

import com.example.MySQLIntegration.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}
