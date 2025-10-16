package tn.esprit.demo1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.demo1.Entities.Foyer;

public interface FoyerRepository extends JpaRepository<Foyer, Integer> {
}
