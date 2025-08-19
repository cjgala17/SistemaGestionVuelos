package com.vuelos.controller;

import com.vuelos.entity.Pilot;
import com.vuelos.service.PilotService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pilots")
public class PilotController {

    @Autowired
    private PilotService pilotService;

    @GetMapping
    public ResponseEntity<List<Pilot>> getAllPilots() {
        return ResponseEntity.ok(pilotService.getAllPilots());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pilot> getPilotById(@PathVariable("id") int id) {
        return pilotService.getPilotById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pilot> createPilot(@Valid @RequestBody Pilot pilot) {
        return ResponseEntity.ok(pilotService.savePilot(pilot));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pilot> updatePilot(@PathVariable("id") int id, @RequestBody Pilot updatedPilot) {
        return pilotService.updatePilot(id, updatedPilot)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePilot(@PathVariable("id") int id) {
        if (pilotService.deletePilot(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
