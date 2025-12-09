package com.example.MySQLIntegration.Repository;

import com.example.MySQLIntegration.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {

    @Query("SELECT COUNT(d) FROM Department d")
    Integer numberOfTheDepartments();


}
