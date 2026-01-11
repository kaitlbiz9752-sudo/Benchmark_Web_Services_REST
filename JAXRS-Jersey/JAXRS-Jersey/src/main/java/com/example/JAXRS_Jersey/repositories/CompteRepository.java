package com.example.JAXRS_Jersey.repositories;

import com.example.JAXRS_Jersey.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Le dépôt JPA pour l'entité Compte.
 *
 * Cette interface hérite de JpaRepository, ce qui fournit automatiquement :
 * - findAll()     → récupérer tous les comptes
 * - findById(id)  → récupérer un compte par son ID
 * - save(compte)  → ajouter ou mettre à jour un compte
 * - deleteById(id) → supprimer un compte
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
    // Tu peux plus tard ajouter tes propres requêtes ici, par exemple :
    // List<Compte> findByType(TypeCompte type);
}
