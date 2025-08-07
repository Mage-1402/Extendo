package com.example.Student;


import lombok.Data;
import java.util.List;

@Data
public class Studentdto {
    private int studentId;
    private String name;
    private String emailId;
    private Long phNo;
    private List<AddressDTO> addresses;
    private List<QualificationDTO> qualifications;
}

