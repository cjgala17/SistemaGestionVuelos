package com.vuelos.service;

import com.vuelos.entity.Flight;
import com.vuelos.entity.Passenger;
import com.vuelos.repository.FlightRepository;
import com.vuelos.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PassengerServiceImpl implements PassengerService {

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Passenger> getPassengerById(int id) {
        return passengerRepository.findById(id);
    }

    @Override
    @Transactional
    public Passenger savePassenger(Passenger passenger) {
        if (passengerRepository.findByPassportNumber(passenger.getPassportNumber()).isPresent()) {
            throw new IllegalStateException("Ya existe un pasajero con el número de pasaporte: " + passenger.getPassportNumber());
        }
        return passengerRepository.save(passenger);
    }

    @Override
    @Transactional
    public Optional<Passenger> updatePassenger(int id, Passenger updatedPassenger) {
        return passengerRepository.findById(id).map(passenger -> {
            passenger.setName(updatedPassenger.getName());
            passenger.setPassportNumber(updatedPassenger.getPassportNumber());
            return passengerRepository.save(passenger);
        });
    }

    @Override
    @Transactional
    public boolean deletePassenger(int id) {
        return passengerRepository.findById(id).map(passenger -> {
            passengerRepository.delete(passenger);
            return true;
        }).orElse(false);
    }

    @Override
    @Transactional
    public Optional<Passenger> assignPassengerToFlight(int passengerId, int flightId) {
        Passenger passenger = passengerRepository.findById(passengerId).orElseThrow(() -> new RuntimeException("Pasajero no encontrado"));
        Flight flight = flightRepository.findById(flightId).orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));

        if ("CANCELLED".equalsIgnoreCase(flight.getStatus())) {
            throw new IllegalStateException("No se puede asignar un pasajero a un vuelo cancelado.");
        }

        boolean alreadyOnFlight = passenger.getFlights().stream().anyMatch(f -> f.getId() == flightId);
        if (alreadyOnFlight) {
            throw new IllegalStateException("El pasajero ya está asignado a este vuelo.");
        }

        passenger.getFlights().add(flight);
        return Optional.of(passengerRepository.save(passenger));
    }
}