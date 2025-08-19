/*package com.vuelos;

import com.vuelos.repository.FlightRepository;
import com.vuelos.repository.PassengerRepository;
import com.vuelos.repository.PilotRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import jakarta.transaction.Transactional;

@Component
public class DataResetRunner implements CommandLineRunner {

    private final FlightRepository flightRepo;
    private final PassengerRepository passengerRepo;
    private final PilotRepository pilotRepo;

    @PersistenceContext
    private EntityManager entityManager;

    public DataResetRunner(FlightRepository flightRepo, PassengerRepository passengerRepo, PilotRepository pilotRepo) {
        this.flightRepo = flightRepo;
        this.passengerRepo = passengerRepo;
        this.pilotRepo = pilotRepo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        passengerRepo.deleteAll();
        flightRepo.deleteAll();
        pilotRepo.deleteAll();

        entityManager.createNativeQuery("ALTER TABLE passenger AUTO_INCREMENT = 1").executeUpdate();
        entityManager.createNativeQuery("ALTER TABLE flight AUTO_INCREMENT = 1").executeUpdate();
        entityManager.createNativeQuery("ALTER TABLE pilot AUTO_INCREMENT = 1").executeUpdate();
    }
}
*/