package org.example.tp8.service;

import lombok.RequiredArgsConstructor;
import org.example.tp8.dto.CoursRequestDTO;
import org.example.tp8.dto.CoursResponseDTO;
import org.example.tp8.dto.StudentResponseDTO;
import org.example.tp8.entity.Cours;
import org.example.tp8.exception.ResourceNotFoundException;
import org.example.tp8.mapper.CoursMapper;
import org.example.tp8.mapper.StudentMapper;
import org.example.tp8.repository.CoursRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CoursService {

    private final CoursRepository coursRepository;
    private final CoursMapper coursMapper;
    private final StudentMapper studentMapper;


    public CoursResponseDTO createCours(CoursRequestDTO requestDTO) {
        Cours cours = coursMapper.toEntity(requestDTO);
        Cours saved = coursRepository.save(cours);
        return coursMapper.toDTO(saved);
    }

    public List<CoursResponseDTO> getAllCours() {
        return coursRepository.findAll()
                .stream()
                .map(coursMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CoursResponseDTO getCoursById(Long id) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cours non trouvé avec l'id : " + id));
        return coursMapper.toDTO(cours);
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getStudentsByCours(Long coursId) {
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new ResourceNotFoundException("Cours non trouvé avec l'id : " + coursId));
        return cours.getStudents()
                .stream()
                .map(studentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CoursResponseDTO updateCours(Long id, CoursRequestDTO requestDTO) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cours non trouvé avec l'id : " + id));
        cours.setTitre(requestDTO.getTitre());
        cours.setDescription(requestDTO.getDescription());
        cours.setDateDebut(requestDTO.getDateDebut());
        cours.setDateFin(requestDTO.getDateFin());
        return coursMapper.toDTO(coursRepository.save(cours));
    }

    public void deleteCours(Long id) {
        if (!coursRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cours non trouvé avec l'id : " + id);
        }
        coursRepository.deleteById(id);
    }

    public List<CoursResponseDTO> getCoursEntreDates(LocalDate dateDebut, LocalDate dateFin) {
        return coursRepository
                .findByDateDebutGreaterThanEqualAndDateFinLessThanEqual(dateDebut, dateFin)
                .stream()
                .map(coursMapper::toDTO)
                .collect(Collectors.toList());
    }
}