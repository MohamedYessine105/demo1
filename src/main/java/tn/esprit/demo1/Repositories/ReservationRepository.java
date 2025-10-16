package tn.esprit.demo1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.esprit.demo1.Entities.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
}
