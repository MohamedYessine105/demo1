package tn.esprit.demo1.Services;

import tn.esprit.demo1.Entities.Bloc;
import tn.esprit.demo1.Entities.Chambre;

import java.util.List;

public interface IBlocServices {
    Bloc addBloc(Bloc bloc);
    Bloc updateBloc(Bloc bloc);
    Bloc getBlocById(int id);
    void deleteBloc(Long id);
    List<Bloc> findAll();

}
