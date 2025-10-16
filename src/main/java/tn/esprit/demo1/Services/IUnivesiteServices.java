package tn.esprit.demo1.Services;

import tn.esprit.demo1.Entities.Foyer;
import tn.esprit.demo1.Entities.Universite;

import java.util.List;

public interface IUnivesiteServices {
    Universite addUniversite(Universite universite);
    void deleteUniversite(Universite universite);
    List<Universite> getAllUniversites();
    Universite getUniversite(int id);
    void deleteFoyer(Foyer foyer);
}
