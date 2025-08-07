package com.example.Student.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.Student.DTO.AddressDTO;
import com.example.Student.Service.AddressService;

import java.util.*;

@RestController
@RequestMapping("/address")
public class Addresscontroller {

    @Autowired
    private AddressService addressService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllAddress() {
        List<AddressDTO> list = addressService.getAllAddresses();
        if (list.isEmpty()) {
            return new ResponseEntity<>("No address found", HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAddressById(@PathVariable int id) {
        Optional<AddressDTO> result = addressService.getAddressById(id);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Address not found with ID: " + id);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAddress(@RequestBody AddressDTO address) {
        try {
            AddressDTO savedAddress = addressService.save(address);
            return ResponseEntity.ok(savedAddress);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while adding address: " + e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable int id) {
        boolean deleted = addressService.deleteAddressById(id);
        if (deleted) {
            return ResponseEntity.ok("Address deleted successfully.");
        } else {
            return new ResponseEntity<>("Address not found with ID: " + id, HttpStatus.NOT_FOUND);
        }
    }
}
