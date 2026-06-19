package org.example.tp8.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class CoursResponseDTO {

    private Long id;
    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    // Liste des étudiants inscrits dans ce cours
    private List<StudentResponseDTO> students;
}
