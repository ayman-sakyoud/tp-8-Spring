package org.example.tp8.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CoursRequestDTO {

    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
}
