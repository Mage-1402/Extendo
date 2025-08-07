package com.example.Student.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student.DTO.QualificationDTO;
import com.example.Student.Service.QualificationService;


@RestController
@RequestMapping("/qualification")
public class Qualificationcontroller {

    @Autowired
    private QualificationService qualificationService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllQualification() {
        List<QualificationDTO> qualifications = qualificationService.getAllQualification();
        if (qualifications.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No qualification found");
        }
        return ResponseEntity.ok(qualifications);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getQualificationById(@PathVariable int id) {
        return qualificationService.getQualificationById(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Qualification not found with ID: " + id));
    }


    @PostMapping("/add")
    public ResponseEntity<?> addQualification(@RequestBody QualificationDTO dto) {
        try {
            QualificationDTO saved = qualificationService.addQualification(dto);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while adding qualification: " + e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateQualification(@PathVariable int id, @RequestBody QualificationDTO dto) {
        try {
            QualificationDTO updated = qualificationService.updateQualification(id, dto);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while updating qualification: " + e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteQualification(@PathVariable int id) {
        boolean deleted = qualificationService.deleteQualificationById(id);
        if (deleted) {
            return ResponseEntity.ok("Qualification deleted successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Qualification not found with ID: " + id);
    }
}
