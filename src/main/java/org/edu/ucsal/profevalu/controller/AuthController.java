package org.edu.ucsal.profevalu.controller;

import org.edu.ucsal.profevalu.model.Student;
import org.edu.ucsal.profevalu.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
class AuthController {
    private final AuthService authService;

    AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Student login(@RequestBody Student student) {
        return authService.login(student.getEmail());
    }
}
