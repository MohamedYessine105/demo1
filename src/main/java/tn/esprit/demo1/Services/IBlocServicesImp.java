package tn.esprit.demo1.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.demo1.Entities.Bloc;
import tn.esprit.demo1.Repositories.BlocRepository;

import java.util.List;
@Service
public class IBlocServicesImp implements IBlocServices {
@Autowired

private BlocRepository blocRepository;
    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc getBlocById(int id) {
        return blocRepository.findById(id).orElse(null);;
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }

    @Override
    public List<Bloc> findAll() {
        return blocRepository.findAll();
    }
}
