package org.edu.ucsal.profevalu.repository;

import org.edu.ucsal.profevalu.model.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    Optional<Evaluation> findByStudentIdAndProfessorId(Long studentId, Long professorId);

    @org.springframework.data.jpa.repository.Query("SELECT AVG(e.score) FROM Evaluation e WHERE e.professor.id = :professorId")
    Double getAverageScoreByProfessorId(Long professorId);
}
