package tn.esprit.demo1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.demo1.Entities.Chambre;

public interface ChambreRepository extends JpaRepository<Chambre, Integer> {
    void deleteById(Long id);
}
