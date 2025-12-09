package com.example.MySQLIntegration.Repository;

import com.example.MySQLIntegration.Entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Integer> {


}
