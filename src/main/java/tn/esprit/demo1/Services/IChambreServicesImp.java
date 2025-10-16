package tn.esprit.demo1.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.demo1.Entities.Chambre;
import tn.esprit.demo1.Repositories.ChambreRepository;

import java.util.List;
@Service
public class IChambreServicesImp implements IChambreServices {


    @Autowired
    private ChambreRepository chambreRepository;


    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre getChambreById(int id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteChambre(Long id) {
        chambreRepository.deleteById(id);

    }

    @Override
    public List<Chambre> findAll() {
        return chambreRepository.findAll();
    }
}
