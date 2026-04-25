package org.edu.ucsal.profevalu.service;

import org.edu.ucsal.profevalu.model.Student;
import org.edu.ucsal.profevalu.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private  final StudentRepository studentRepository;

    AuthService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student login(String email) {
        if (!email.endsWith("@ucsal.edu.br")){
            throw new RuntimeException("Apenas emails @ucsal.edu.br são permitidos");
        };
        Optional<Student>  studentOpt = studentRepository.findByEmail(email);

        return studentOpt.orElseGet(()  -> {
            Student newStudent = new Student();
            newStudent.setEmail(email);
            return studentRepository.save(newStudent);
        });

    }
}
