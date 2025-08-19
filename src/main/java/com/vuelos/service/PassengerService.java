package com.vuelos.service;

import com.vuelos.entity.Passenger;
import java.util.List;
import java.util.Optional;

public interface PassengerService {

    List<Passenger> getAllPassengers();
    Optional<Passenger> getPassengerById(int id);
    Passenger savePassenger(Passenger passenger);
    Optional<Passenger> updatePassenger(int id, Passenger updatedPassenger);
    boolean deletePassenger(int id);
    Optional<Passenger> assignPassengerToFlight(int passengerId, int flightId);

}
