package org.edu.ucsal.profevalu.controller;

import org.edu.ucsal.profevalu.model.Professor;
import org.edu.ucsal.profevalu.repository.ProfessorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/professors")
class ProfessorController {
    private final ProfessorRepository professorRepository;

    public ProfessorController(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @GetMapping
    public List<Professor> getAll() {
        return professorRepository.findAll();
    }
}
