package org.example.tp8.controller;

import lombok.RequiredArgsConstructor;
import org.example.tp8.dto.CoursRequestDTO;
import org.example.tp8.dto.CoursResponseDTO;
import org.example.tp8.dto.StudentResponseDTO;
import org.example.tp8.service.CoursService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/cours")
@RequiredArgsConstructor
public class CoursController {

    private final CoursService coursService;

    @PostMapping
    public ResponseEntity<CoursResponseDTO> createCours(@RequestBody CoursRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coursService.createCours(requestDTO));
    }

    @GetMapping
    public ResponseEntity<List<CoursResponseDTO>> getAllCours() {
        return ResponseEntity.ok(coursService.getAllCours());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursResponseDTO> getCoursById(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.getCoursById(id));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByCours(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.getStudentsByCours(id));
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<CoursResponseDTO>> getCoursDisponibles(
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {
        return ResponseEntity.ok(coursService.getCoursEntreDates(dateDebut, dateFin));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoursResponseDTO> updateCours(
            @PathVariable Long id,
            @RequestBody CoursRequestDTO requestDTO) {
        return ResponseEntity.ok(coursService.updateCours(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return ResponseEntity.noContent().build();
    }
}