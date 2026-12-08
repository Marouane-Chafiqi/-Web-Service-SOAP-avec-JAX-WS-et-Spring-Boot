package com.example.demo;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Comptes de test
    @Bean
    CommandLineRunner init(CompteRepository repository) {
        return args -> {
            repository.save(new Compte(null, 5000, new Date(), TypeCompte.COURANT));
            repository.save(new Compte(null, 12000, new Date(), TypeCompte.EPARGNE));
            repository.save(new Compte(null, 750, new Date(), TypeCompte.COURANT));
        };
    }
}
