package tn.esprit.demo1.Entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Reservation {
    @Id
    private String idReservation;

    private LocalDate anneeUniversitaire;
    private boolean estValide;

    @ManyToMany
    List<Etudiant> etudiants ;
}
