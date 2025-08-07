package com.example.Student.Service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student.DTO.AddressDTO;
import com.example.Student.Entity.Address;
import com.example.Student.Entity.Student;
import com.example.Student.Repository.AddressRepository;
import com.example.Student.Repository.StudentRepository;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private StudentRepository studentRepository;

    public AddressDTO convertToDTO(Address address) {
        AddressDTO dto = new AddressDTO();
        dto.setDoorNo(address.getDoorNo());
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPincode(address.getPincode());
        dto.setStudentId(address.getStudentId());
        return dto;
    }

    public Address convertToEntity(AddressDTO dto) {
        Address address = new Address();
        address.setDoorNo(dto.getDoorNo());
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPincode(dto.getPincode());
        address.setStudentId(dto.getStudentId());
        return address;
    }
    
    public List<AddressDTO> getAllAddresses() {
        return addressRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<AddressDTO> getAddressById(int id) {
        return addressRepository.findById(id)
                .map(this::convertToDTO);
    }

    public AddressDTO save(AddressDTO dto) {
        Optional<Student> studentOpt = studentRepository.findById(dto.getStudentId());

        if (studentOpt.isEmpty()) {
            throw new RuntimeException("Student not found with ID: " + dto.getStudentId());
        }

        Address address = convertToEntity(dto);
        address.setStudentId(studentOpt.get().getStudentId());

        Address saved = addressRepository.save(address);
        return convertToDTO(saved);
    }

    public boolean deleteAddressById(int id) {
        if (addressRepository.existsById(id)) {
            addressRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<AddressDTO> getAddressesByStudentId(int studentId) {
        List<Address> addresses = addressRepository.findByStudentId(studentId);
        return addresses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
}
