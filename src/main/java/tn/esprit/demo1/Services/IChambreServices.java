package tn.esprit.demo1.Services;

import tn.esprit.demo1.Entities.Chambre;

import java.util.List;

public interface IChambreServices {
    Chambre addChambre(Chambre chambre);
    Chambre updateChambre(Chambre chambre);
    Chambre getChambreById(int id);
    void deleteChambre(Long id);
    List<Chambre> findAll();

}
