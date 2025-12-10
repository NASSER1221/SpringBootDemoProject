package com.example.MySQLIntegration.Service;


import com.example.MySQLIntegration.Entity.Address;
import com.example.MySQLIntegration.Exceptions.EntityIdMismatchException;
import com.example.MySQLIntegration.Exceptions.InvalidEntityInsertion;
import com.example.MySQLIntegration.GlobalExceptions.GlobalExceptionHandler;
import com.example.MySQLIntegration.Repository.AddressRepository;
import com.example.MySQLIntegration.Repository.StudentRepository;
import com.example.MySQLIntegration.RequestObjects.AddressRequestObject;
import com.example.MySQLIntegration.ResponseObjects.AddressResponseObject;
import com.example.MySQLIntegration.Validations.Validations;
import lombok.RequiredArgsConstructor;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {


    private final AddressRepository addressRepository;
    private final StudentRepository studentRepository;
    private final GlobalExceptionHandler globalExceptionHandler;

    public Boolean isValidAddress(AddressRequestObject requestObject) {

        return Validations.isNotNull(requestObject.getId()) &&
                Validations.isNotNull(requestObject.getCity()) &&
                Validations.isNotNull(requestObject.getStreetNumber()) &&
                Validations.isNotNull(requestObject.getPostalCode()) &&
                Validations.isNotNull(requestObject.getHouseNumber());

    }

    public AddressResponseObject entityToResponse(Address address) {

        return AddressResponseObject.builder().city(address.getCity()).
                houseNumber(address.getHouseNumber()).
                streetNumber(address.getStreetNumber()).
                postalCode(address.getPostalCode()).
                build();

    }


    public AddressResponseObject createAddress(AddressRequestObject requestObject) throws Exception {

        if (isValidAddress(requestObject)&& Validations.isNotNull(requestObject)) {

            Address address = Address.builder().city(requestObject.getCity()).
                    createdDate(LocalDate.now()).houseNumber(requestObject.getHouseNumber()).
                    streetNumber(requestObject.getStreetNumber()).
                    isActive(true).postalCode(requestObject.getPostalCode()).
                    build();

            addressRepository.save(address);
            return entityToResponse(address);
        }
        else throw new InvalidEntityInsertion("address is not valid");

    }

    public AddressResponseObject updateAddress(AddressRequestObject requestObject) throws Exception {
        Address address=addressRepository.findById(requestObject.getId()).
                orElseThrow(()-> new Exception("address was not found"));
        if(isValidAddress(requestObject) && Validations.isNotNull(requestObject)){
            address.setCity(requestObject.getCity());
            address.setUpdatedDate(LocalDate.now());
            address.setHouseNumber(requestObject.getHouseNumber());
            address.setPostalCode(requestObject.getPostalCode());
            address.setStreetNumber(requestObject.getStreetNumber());
            addressRepository.save(address);
            return entityToResponse(address);
        }
        throw new InvalidEntityInsertion("Invalid address or incorrect id");
    }

    public List<AddressResponseObject> getAllAddresses(){

        return addressRepository.findAll().stream().map(this::entityToResponse).toList();

    }

    public void deleteAddress(Integer id) throws Exception {

        if (Validations.isNotNull(id)){
            Address address=addressRepository.findById(id).
                    orElseThrow(()->new EntityIdMismatchException(Address.class,id));
        address.setIsActive(Boolean.FALSE);
        addressRepository.save(address);


        }
        else throw new EntityIdMismatchException(Address.class,id);

    }
    public AddressResponseObject getAddressById(Integer id){
        if(Validations.isNotNull(id)){

            Address address=addressRepository.findById(id).
                    orElseThrow(()->new EntityIdMismatchException(Address.class,id));
            return entityToResponse(address);

        }
        throw new EntityIdMismatchException(Address.class,id);
    }


}
