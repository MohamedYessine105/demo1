package tn.esprit.demo1.Services;

import tn.esprit.demo1.Entities.Foyer;

import java.util.List;

public interface IFoyerServices {
    Foyer addFoyer(Foyer foyer);
    Foyer updateFoyer(Foyer foyer);
    void deleteFoyer(Foyer foyer);
    List<Foyer> getAllFoyers();
    Foyer getFoyer(int id);
}
