package org.example.tp8.mapper;

import org.example.tp8.dto.CoursRequestDTO;
import org.example.tp8.dto.CoursResponseDTO;
import org.example.tp8.dto.StudentResponseDTO;
import org.example.tp8.entity.Cours;
import org.example.tp8.entity.Student;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CoursMapper {

    public CoursResponseDTO toDTO(Cours cours) {
        if (cours == null) return null;

        CoursResponseDTO dto = new CoursResponseDTO();
        dto.setId(cours.getId());
        dto.setTitre(cours.getTitre());
        dto.setDescription(cours.getDescription());
        dto.setDateDebut(cours.getDateDebut());
        dto.setDateFin(cours.getDateFin());

        List<Student> students = cours.getStudents();
        if (students != null && !students.isEmpty()) {
            dto.setStudents(students.stream()
                    .map(this::toStudentDTO)
                    .collect(Collectors.toList()));
        } else {
            dto.setStudents(Collections.emptyList());
        }

        return dto;
    }

    public Cours toEntity(CoursRequestDTO requestDTO) {
        if (requestDTO == null) return null;

        Cours cours = new Cours();
        cours.setTitre(requestDTO.getTitre());
        cours.setDescription(requestDTO.getDescription());
        cours.setDateDebut(requestDTO.getDateDebut());
        cours.setDateFin(requestDTO.getDateFin());
        return cours;
    }

    private StudentResponseDTO toStudentDTO(Student student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getMajor(),
                student.getAge()
        );
    }
}