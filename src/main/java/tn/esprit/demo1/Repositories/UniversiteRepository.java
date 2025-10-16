package tn.esprit.demo1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.demo1.Entities.Universite;

public interface UniversiteRepository extends JpaRepository<Universite, Integer> {
}
