package com.example.Student.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int addressId;

    private String doorNo;
    private String street;
    private String city;
    private String state;
    private String pincode;

    private int studentId; 
}
