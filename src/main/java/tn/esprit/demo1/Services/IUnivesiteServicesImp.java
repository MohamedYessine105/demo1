package tn.esprit.demo1.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.demo1.Entities.Foyer;
import tn.esprit.demo1.Entities.Universite;
import tn.esprit.demo1.Repositories.FoyerRepository;
import tn.esprit.demo1.Repositories.UniversiteRepository;

import java.util.List;
@Service
public class IUnivesiteServicesImp implements IUnivesiteServices {
    @Autowired
    private UniversiteRepository universiteRepository;
    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void deleteUniversite(Universite universite) {
        universiteRepository.delete(universite);
    }

    @Override
    public List<Universite> getAllUniversites() {
        universiteRepository.findAll();
    }

    @Override
    public Universite getUniversite(int id) {
        return universiteRepository.getOne(id);
    }

    @Override
    public void deleteFoyer(Foyer foyer) {
        universiteRepository.deleteById(foyer);
    }
}
