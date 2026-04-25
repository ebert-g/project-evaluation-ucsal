package org.edu.ucsal.profevalu.controller;

import org.edu.ucsal.profevalu.model.Evaluation;
import org.edu.ucsal.profevalu.service.EvaluationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/evaluations")
class EvaluationController {
    private  final EvaluationService evaluationService;

    EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;

    }

    @PostMapping
    public Evaluation evaluate(@RequestBody Evaluation evaluation) {
        return evaluationService.saveOrUpdate(evaluation);
    }
}
