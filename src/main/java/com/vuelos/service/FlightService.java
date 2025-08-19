package com.vuelos.service;

import com.vuelos.entity.Flight;
import com.vuelos.entity.Passenger;
import java.util.List;
import java.util.Optional;

public interface FlightService {

    List<Flight> getAllFlights();

    Optional<Flight> getFlightById(int id);

    Flight createFlight(Flight flight);

    Flight updateFlightStatus(int flightId, String newStatus);

    boolean deleteFlight(int id);

    Optional<List<Passenger>> getPassengersByFlight(int flightId);

    Optional<Passenger> addPassengerToFlight(int flightId, Passenger passenger);
}