package com.vuelos.service;

import com.vuelos.entity.Flight;
import com.vuelos.entity.Passenger;
import com.vuelos.repository.FlightRepository;
import com.vuelos.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    private static final List<String> VALID_STATUSES = Arrays.asList("ON_TIME", "DELAYED", "CANCELLED", "BOARDING", "IN_FLIGHT", "LANDED");

    @Override
    @Transactional(readOnly = true)
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Flight> getFlightById(int id) {
        return flightRepository.findById(id);
    }

    @Override
    @Transactional
    public Flight createFlight(Flight flight) {
        if (flightRepository.findByFlightNumber(flight.getFlightNumber()).isPresent()) {
            throw new IllegalStateException("Ya existe un vuelo con el número: " + flight.getFlightNumber());
        }
        if (flight.getStatus() == null || !VALID_STATUSES.contains(flight.getStatus().toUpperCase())) {
            throw new IllegalArgumentException("El estado '" + flight.getStatus() + "' no es válido.");
        }
        flight.addHistoryRecord(flight.getStatus());
        return flightRepository.save(flight);
    }

    @Override
    @Transactional
    public Flight updateFlightStatus(int flightId, String newStatus) {
        if (newStatus == null || !VALID_STATUSES.contains(newStatus.toUpperCase())) {
            throw new IllegalArgumentException("El estado '" + newStatus + "' no es válido.");
        }
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado con id: " + flightId));
        if (!flight.getStatus().equalsIgnoreCase(newStatus)) {
            flight.setStatus(newStatus);
            flight.addHistoryRecord(newStatus);
            return flightRepository.save(flight);
        }
        return flight;
    }

    @Override
    @Transactional
    public boolean deleteFlight(int id) {
        return flightRepository.findById(id).map(flight -> {
            if (!flight.getPassengers().isEmpty()) {
                throw new IllegalStateException("No se puede borrar un vuelo con pasajeros asignados. Considere cancelarlo.");
            }
            flightRepository.delete(flight);
            return true;
        }).orElse(false);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<List<Passenger>> getPassengersByFlight(int flightId) {
        return flightRepository.findById(flightId).map(Flight::getPassengers);
    }

    @Override
    @Transactional
    public Optional<Passenger> addPassengerToFlight(int flightId, Passenger passenger) {
        return flightRepository.findById(flightId).map(flight -> {
            if ("CANCELLED".equalsIgnoreCase(flight.getStatus()) || flight.getDepartureTime().isBefore(LocalDateTime.now())) {
                throw new IllegalStateException("No se pueden agregar pasajeros a vuelos cancelados o que ya partieron.");
            }
            boolean passengerExists = passengerRepository.findByPassportNumber(passenger.getPassportNumber()).isPresent();
            if (!passengerExists) {
                throw new IllegalStateException("El pasajero con pasaporte " + passenger.getPassportNumber() + " no existe. Créelo primero.");
            }
            boolean alreadyOnFlight = flight.getPassengers().stream()
                    .anyMatch(p -> p.getPassportNumber().equalsIgnoreCase(passenger.getPassportNumber()));
            if (alreadyOnFlight) {
                throw new IllegalStateException("Este pasajero ya está registrado en este vuelo.");
            }
            passenger.getFlights().add(flight);
            return passengerRepository.save(passenger);
        });
    }
}