
package com.example.Student.Service;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student.DTO.QualificationDTO;
import com.example.Student.Entity.Qualification;
import com.example.Student.Repository.QualificationRepository;

import java.util.List;

@Service
public class QualificationService {

    @Autowired
    private QualificationRepository quaRepo;

    public List<QualificationDTO> getAllQualification() {
        return quaRepo.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<QualificationDTO> getQualificationById(int id) {
        return quaRepo.findById(id)
                .map(this::convertToDTO);  
    }

    public Optional<Qualification> getQualificationById1(int id) {
        return quaRepo.findById(id);
    }


    public QualificationDTO addQualification(QualificationDTO dto) {
        Qualification qualification = convertToEntity(dto);
        Qualification saved = quaRepo.save(qualification);
        return convertToDTO(saved);
    }

    public boolean deleteQualificationById(int id) {
        if (quaRepo.existsById(id)) {
            quaRepo.deleteById(id);
            return true;
        }
        return false;
    }

    public QualificationDTO updateQualification(int id, QualificationDTO newData) {
        Optional<Qualification> optional = quaRepo.findById(id);
        if (optional.isPresent()) {
            Qualification qualification = optional.get();
            qualification.setUniversityName(newData.getUniversityName());
            qualification.setCourse(newData.getCourse());
            qualification.setYop(newData.getYop());
            qualification.setPercentage(newData.getPercentage());
            qualification.setStudentId(newData.getStudentId());

            Qualification updated = quaRepo.save(qualification);
            return convertToDTO(updated);
        } else {
            throw new RuntimeException("Qualification not found for ID: " + id);
        }
    }

    public QualificationDTO convertToDTO(Qualification qualification) {
        return new QualificationDTO(
                qualification.getUniversityName(),
                qualification.getCourse(),
                qualification.getYop(),
                qualification.getPercentage(),
                qualification.getStudentId()
        );
    }

    public Qualification convertToEntity(QualificationDTO dto) {
        Qualification qualification = new Qualification();
        qualification.setUniversityName(dto.getUniversityName());
        qualification.setCourse(dto.getCourse());
        qualification.setYop(dto.getYop());
        qualification.setPercentage(dto.getPercentage());
        qualification.setStudentId(dto.getStudentId());
        return qualification;
    }
}
