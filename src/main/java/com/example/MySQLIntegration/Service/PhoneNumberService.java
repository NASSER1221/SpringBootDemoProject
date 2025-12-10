package com.example.MySQLIntegration.Service;


import com.example.MySQLIntegration.Entity.PhoneNumber;
import com.example.MySQLIntegration.Entity.Student;
import com.example.MySQLIntegration.Repository.PhoneNumberRepository;
import com.example.MySQLIntegration.Repository.StudentRepository;
import com.example.MySQLIntegration.RequestObjects.PhoneNumberRequestObject;
import com.example.MySQLIntegration.ResponseObjects.PhoneNumberResponseObject;
import com.example.MySQLIntegration.Validations.Validations;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PhoneNumberService {

    private final PhoneNumberRepository phoneNumberRepository;
    private final StudentRepository studentRepository;

    public PhoneNumberResponseObject entityToResponse(PhoneNumber phoneNumber){
        return PhoneNumberResponseObject.builder().id(phoneNumber.getId()).
                countryCode(phoneNumber.getCountryCode()).inLandLine(phoneNumber.getInLandLine()).
                number(phoneNumber.getNumber()).build();

    }

    public Boolean validPhoneNumber(PhoneNumberRequestObject requestObject){
        return Validations.isNotNull(requestObject.getNumber())&&
                Validations.isNotNull(requestObject.getId())&&
                Validations.isNotNull(requestObject.getCountryCode())&&
                Validations.isNotNull(requestObject.getInLandLine());

    }

    public PhoneNumberResponseObject createPhoneNumber(PhoneNumberRequestObject requestObject) throws Exception {

        if (validPhoneNumber(requestObject)) {

            Student student = studentRepository.findById(requestObject.getStudent_id()).
                    orElseThrow(() -> new Exception("student with this id was not found"));
            PhoneNumber phoneNumber = PhoneNumber.builder().number(requestObject.getNumber()).
                    createdDate(LocalDate.now()).countryCode(requestObject.getCountryCode()).
                    inLandLine(requestObject.getInLandLine()).student(student).isActive(Boolean.TRUE)
                    .build();
            phoneNumberRepository.save(phoneNumber);
            return entityToResponse(phoneNumber);
        }
        throw new Exception("Invalid Phone Number");
    }

    public PhoneNumberResponseObject updatePhoneNumber(PhoneNumberRequestObject requestObject) throws Exception {

        PhoneNumber phoneNumber=phoneNumberRepository.findById(requestObject.getId()).
                orElseThrow(()-> new Exception("there is no phone number with this id"));

        if(validPhoneNumber(requestObject)){
            phoneNumber.setNumber(requestObject.getNumber());
            phoneNumber.setUpdatedDate(LocalDate.now());
            phoneNumber.setCountryCode(requestObject.getCountryCode());
            phoneNumber.setInLandLine(requestObject.getInLandLine());

            phoneNumberRepository.save(phoneNumber);
            return entityToResponse(phoneNumber);
        }

        else throw new Exception("Invalid Phone number");

    }

    public List<PhoneNumberResponseObject> displayAllPhoneNumbers(){

        return phoneNumberRepository.findAll().stream().map(this::entityToResponse).toList();

    }

    public void deletePhoneNumber(Integer id) throws Exception {
        if (Validations.isNotNull(id)) {
            PhoneNumber phoneNumber = phoneNumberRepository.findById(id).
                    orElseThrow(() -> new Exception("phone number was not found"));
            phoneNumber.setIsActive(Boolean.FALSE);
            phoneNumberRepository.save(phoneNumber);
        }
    throw new Exception("id is not valid");
    }
    public PhoneNumberResponseObject getPhoneNumberById(Integer id) throws Exception {
        if(Validations.isNotNull(id)) {
            return entityToResponse(phoneNumberRepository.findById(id).
                    orElseThrow(() -> new Exception("Phone Number was not found")));
        }
        throw new Exception("invalid id");
    }
}
