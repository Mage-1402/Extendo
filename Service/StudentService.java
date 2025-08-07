package com.example.Student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student.DTO.AddressDTO;
import com.example.Student.DTO.QualificationDTO;
import com.example.Student.DTO.Studentdto;
import com.example.Student.Entity.Address;
import com.example.Student.Entity.Qualification;
import com.example.Student.Entity.Student;
import com.example.Student.Repository.AddressRepository;
import com.example.Student.Repository.QualificationRepository;
import com.example.Student.Repository.StudentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private QualificationRepository qualificationRepository;

    public Studentdto convertToDTO(Student student) {
        List<Address> addresses = addressRepository.findByStudentId(student.getStudentId());
        List<Qualification> qualifications = qualificationRepository.findByStudentId(student.getStudentId());

        List<AddressDTO> addressDTOs = addresses.stream()
            .map(a -> new AddressDTO(
                a.getDoorNo(),
                a.getStreet(),
                a.getCity(),
                a.getState(),
                a.getPincode(),
                a.getStudentId()
            ))
            .collect(Collectors.toList());

        List<QualificationDTO> qualificationDTOs = qualifications.stream()
            .map(q -> new QualificationDTO(
                q.getUniversityName(),
                q.getCourse(),
                q.getYop(),
                q.getPercentage(),
                q.getStudentId()
            ))
            .collect(Collectors.toList());

        Studentdto dto = new Studentdto();
        dto.setStudentId(student.getStudentId());
        dto.setName(student.getName());
        dto.setEmailId(student.getEmailId());
        dto.setPhNo(student.getPhNo());
        dto.setAddresses(addressDTOs); // ✅ ADD THIS LINE
        dto.setQualifications(qualificationDTOs);

        return dto;
    }

    // Add this if you want full list or by ID
    public List<Studentdto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public Studentdto getStudentById(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
        return convertToDTO(student);
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Student student) {
        return studentRepository.existsById(student.getStudentId()) ?
                studentRepository.save(student) : null;
    }

    public boolean deleteStudentById(int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
