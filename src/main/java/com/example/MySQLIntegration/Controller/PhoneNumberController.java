package com.example.MySQLIntegration.Controller;

import com.example.MySQLIntegration.RequestObjects.PhoneNumberRequestObject;
import com.example.MySQLIntegration.ResponseObjects.PhoneNumberResponseObject;
import com.example.MySQLIntegration.Service.PhoneNumberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/phoneNumbers")
@RequiredArgsConstructor
public class PhoneNumberController {

    private final PhoneNumberService phoneNumberService;

    @PostMapping("/create")
    public PhoneNumberResponseObject createPhoneNumber(@RequestBody PhoneNumberRequestObject phoneNumberRequest) throws Exception {
        return phoneNumberService.createPhoneNumber(phoneNumberRequest);
    }

    @GetMapping("/getAll")
    public List<PhoneNumberResponseObject> getAllPhoneNumbers()
    {
        return phoneNumberService.displayAllPhoneNumbers();
    }

    @GetMapping("/get/{id}")
    public PhoneNumberResponseObject getPhoneNumberById(@PathVariable Integer id) throws Exception {
        return phoneNumberService.getPhoneNumberById(id);
    }

    @PutMapping("/update")
    public PhoneNumberResponseObject updatePhoneNumber(@RequestBody PhoneNumberRequestObject phoneNumberRequest) throws Exception {
        return phoneNumberService.updatePhoneNumber(phoneNumberRequest);
    }

    @DeleteMapping("/delete/{id}")
    public String deletePhoneNumber(@PathVariable Integer id) throws Exception {
        phoneNumberService.deletePhoneNumber(id);
        return "Phone number deleted successfully";
    }
}

