package com.example.Student.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QualificationDTO {
    private String universityName;
    private String course;
    private int yop;
    private double percentage;
    private int studentId;
}
