package com.example.JAXRS_Jersey;

import com.example.JAXRS_Jersey.entities.Compte;
import com.example.JAXRS_Jersey.entities.TypeCompte;
import com.example.JAXRS_Jersey.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

/**
 * Classe principale de l’application Spring Boot.
 * Elle initialise automatiquement quelques comptes dans la base H2 au démarrage.
 */
@SpringBootApplication
public class MsBanqueApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            // Création et sauvegarde de quelques comptes de test
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));

            // Vérification : affichage dans la console
            compteRepository.findAll().forEach(c -> {
                System.out.println("----> " + c);
            });
        };
    }
}
