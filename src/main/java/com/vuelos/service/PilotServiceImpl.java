package com.vuelos.service;

import com.vuelos.entity.Pilot;
import com.vuelos.repository.PilotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PilotServiceImpl implements PilotService {

    @Autowired
    private PilotRepository pilotRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Pilot> getAllPilots() {
        return pilotRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pilot> getPilotById(int id) {
        return pilotRepository.findById(id);
    }

    @Override
    @Transactional
    public Pilot savePilot(Pilot pilot) {

        if (pilot.getName() == null || pilot.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre del piloto no puede ser nulo o vacío.");
        }
        if (pilot.getLicenseNumber() == null || pilot.getLicenseNumber().isBlank()) {
            throw new IllegalArgumentException("El número de licencia no puede ser nulo o vacío.");
        }

        if (pilotRepository.findByLicenseNumber(pilot.getLicenseNumber()).isPresent()) {
            throw new IllegalStateException(
                    "Ya existe un piloto con el número de licencia: " + pilot.getLicenseNumber()
            );
        }

        return pilotRepository.save(pilot);
    }

    @Override
    @Transactional
    public Optional<Pilot> updatePilot(int id, Pilot updatedPilot) {

        if (updatedPilot.getName() == null || updatedPilot.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre del piloto no puede ser nulo o vacío.");
        }
        if (updatedPilot.getLicenseNumber() == null || updatedPilot.getLicenseNumber().isBlank()) {
            throw new IllegalArgumentException("El número de licencia no puede ser nulo o vacío.");
        }

        return pilotRepository.findById(id).map(pilot -> {
            pilot.setName(updatedPilot.getName());
            pilot.setLicenseNumber(updatedPilot.getLicenseNumber());
            return pilotRepository.save(pilot);
        });
    }

    @Override
    @Transactional
    public boolean deletePilot(int id) {
        return pilotRepository.findById(id).map(pilot -> {
            pilotRepository.delete(pilot);
            return true;
        }).orElse(false);
    }
}
