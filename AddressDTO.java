package com.example.Student;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO {
    private String doorNo;
    private String street;
    private String city;
    private String state;
    private String pincode;
    private int studentId; 
}

