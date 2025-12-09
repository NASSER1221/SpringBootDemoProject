package com.example.MySQLIntegration.Repository;

import com.example.MySQLIntegration.Entity.PhoneNumber;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneNumberRepository extends JpaRepository<PhoneNumber,Integer> {
}
