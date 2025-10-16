package tn.esprit.demo1.Services;

import tn.esprit.demo1.Entities.Reservation;

import java.util.List;

public interface IReservationServices {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Reservation reservation);
    List<Reservation> getAllReservations();
    Reservation getReservation(int id);
}
