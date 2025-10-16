package tn.esprit.demo1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.esprit.demo1.Entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {



}
