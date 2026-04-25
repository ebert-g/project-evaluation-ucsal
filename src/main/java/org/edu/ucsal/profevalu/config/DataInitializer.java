package org.edu.ucsal.profevalu.config;

import org.edu.ucsal.profevalu.model.Professor;
import org.edu.ucsal.profevalu.repository.ProfessorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProfessorRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Professor p1 = new Professor();
                p1.setName("Prof. João");
                p1.setPhotoUrl("https://via.placeholder.com/150");
                p1.setAvgEvaluation(4.95);

                Professor p2 = new Professor();
                p2.setName("Prof. Maria");
                p2.setPhotoUrl("https://via.placeholder.com/150");
                p2.setAvgEvaluation(4.80);

                repository.save(p1);
                repository.save(p2);

                System.out.println("Banco de dados populado com sucesso!");
            }
        };
    }
}