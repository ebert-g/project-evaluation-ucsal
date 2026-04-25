package org.edu.ucsal.profevalu.service;

import org.edu.ucsal.profevalu.model.Evaluation;
import org.edu.ucsal.profevalu.repository.EvaluationRepository;
import org.edu.ucsal.profevalu.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
 public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final ProfessorRepository professorRepository;

    public EvaluationService(EvaluationRepository evaluationRepository, ProfessorRepository professorRepository) {
        this.evaluationRepository = evaluationRepository;
        this.professorRepository = professorRepository;
    }


    public Evaluation saveOrUpdate(Evaluation evaluation) {
        Optional<Evaluation> existing = evaluationRepository.findByStudentIdAndProfessorId(evaluation.getStudent().getId(), evaluation.getProfessor().getId());

        Evaluation saved;

        if (existing.isPresent()) {
            Evaluation oldEval  = existing.get();
            oldEval.setScore(evaluation.getScore());
            saved = evaluationRepository.save(oldEval);
        } else {
            saved = evaluationRepository.save(evaluation);
        }

        Double newAverage = evaluationRepository.getAverageScoreByProfessorId(evaluation.getProfessor().getId());
        professorRepository.findById(evaluation.getProfessor().getId()).ifPresent(prof ->{
            prof.setAvgEvaluation(newAverage);
            professorRepository.save(prof);
        });

        return saved;

    }
}
