package com.vuelos.controller;

import com.vuelos.entity.Flight;
import com.vuelos.entity.Passenger;
import com.vuelos.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        return ResponseEntity.ok(flightService.getAllFlights());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable("id") int id) {
        return flightService.getFlightById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Flight> createFlight(@Valid @RequestBody Flight flight) {
        return ResponseEntity.ok(flightService.createFlight(flight));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteFlight(@PathVariable("id") int id) {
        if (flightService.deleteFlight(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}/passengers")
    public ResponseEntity<?> getPassengersByFlight(@PathVariable("id") int id) {
        return flightService.getPassengersByFlight(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/passengers")
    public ResponseEntity<?> addPassenger(@PathVariable("id") int id, @RequestBody Passenger passenger) {
        return flightService.addPassengerToFlight(id, passenger)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Flight> updateFlightStatus(@PathVariable("id") int id, @RequestBody String newStatus) {
        try {
            String cleanedStatus = newStatus.replace("\"", "");
            Flight updatedFlight = flightService.updateFlightStatus(id, cleanedStatus);
            return ResponseEntity.ok(updatedFlight);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}