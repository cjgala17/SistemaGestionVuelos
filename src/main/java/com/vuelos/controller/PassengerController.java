package com.vuelos.controller;

import com.vuelos.entity.Passenger;
import com.vuelos.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    @Autowired
    private PassengerService passengerService;

    @GetMapping
    public ResponseEntity<List<Passenger>> getAllPassengers() {
        return ResponseEntity.ok(passengerService.getAllPassengers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getPassengerById(@PathVariable("id") int id) {
        return passengerService.getPassengerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Passenger> createPassenger(@Valid @RequestBody Passenger passenger) {
        return ResponseEntity.ok(passengerService.savePassenger(passenger));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Passenger> updatePassenger(@PathVariable("id") int id, @RequestBody Passenger updatedPassenger) {
        return passengerService.updatePassenger(id, updatedPassenger)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePassenger(@PathVariable("id") int id) {
        if (passengerService.deletePassenger(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{passengerId}/assign-flight/{flightId}")
    public ResponseEntity<?> assignFlightToPassenger(
            @PathVariable("passengerId") int passengerId,
            @PathVariable("flightId") int flightId) {

        Optional<Passenger> updatedPassenger = passengerService.assignPassengerToFlight(passengerId, flightId);

        if (updatedPassenger.isEmpty()) {
            return ResponseEntity.badRequest().body("Pasajero o vuelo no encontrado, o vuelo no válido.");
        }

        return ResponseEntity.ok(updatedPassenger.get());
    }
}