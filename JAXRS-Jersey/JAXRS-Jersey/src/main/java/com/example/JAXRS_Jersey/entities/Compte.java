package com.example.JAXRS_Jersey.entities;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "compte")          // racine XML <compte>…</compte>
@XmlAccessorType(XmlAccessType.FIELD)     // JAXB sérialise directement les champs
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double solde;

    @Temporal(TemporalType.DATE)          // stocke uniquement la date (sans heure)
    @XmlSchemaType(name = "date")         // format XML adapté pour la date
    private Date dateCreation;

    // CONSEIL: préfère STRING pour éviter les soucis si l’ordre de l'énum change
    @Enumerated(EnumType.STRING)          // en DB: "COURANT" / "EPARGNE"
    private TypeCompte type;
}
