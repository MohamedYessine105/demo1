package tn.esprit.demo1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.demo1.Entities.Bloc;

public interface BlocRepository extends JpaRepository<Bloc, Long> {
}
