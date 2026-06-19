package org.example.tp8.repository;

import org.example.tp8.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {

    List<Cours> findByDateDebutGreaterThanEqualAndDateFinLessThanEqual(
            LocalDate dateDebut, LocalDate dateFin);

}