package com.example.MySQLIntegration.Controller;

import com.example.MySQLIntegration.RequestObjects.AddressRequestObject;
import com.example.MySQLIntegration.ResponseObjects.AddressResponseObject;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/create")
    public AddressResponseObject createAddress(@RequestBody AddressRequestObject addressRequest) {
        return addressService.createAddress(addressRequest);
    }

    @GetMapping("/getAll")
    public List<AddressResponseObject> getAllAddresses() {
        return addressService.getAllAddresses();
    }

    @GetMapping("/get/{id}")
    public AddressResponseObject getAddressById(@PathVariable Integer id) throws Exception {
        return addressService.getAddressById(id);
    }

    @PutMapping("/update/{id}")
    public AddressResponseObject updateAddress(@RequestBody AddressRequestObject addressRequest) throws Exception {
        return addressService.updateAddress(addressRequest);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteAddress(@PathVariable Integer id) {
        addressService.deleteAddress(id);
        return "Address deleted successfully";
    }
}

