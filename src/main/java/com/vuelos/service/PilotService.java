package com.vuelos.service;

import com.vuelos.entity.Pilot;
import java.util.List;
import java.util.Optional;

public interface PilotService {
    List<Pilot> getAllPilots();
    Optional<Pilot> getPilotById(int id);
    Pilot savePilot(Pilot pilot);
    Optional<Pilot> updatePilot(int id, Pilot updatedPilot);
    boolean deletePilot(int id);
}
