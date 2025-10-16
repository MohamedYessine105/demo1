package tn.esprit.demo1.Services;

import tn.esprit.demo1.Entities.Etudiant;

import java.util.List;

public interface IEtudiantServices {
    Etudiant addEtudiant(Etudiant etudiant);
    Etudiant getEtudiantById(int id);
    Etudiant updateEtudiant(Etudiant etudiant);
    void deleteEtudiant(Etudiant etudiant);
    List<Etudiant> getAllEtudiants();
}
