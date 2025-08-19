package com.vuelos.soap;

import com.vuelos.entity.Pilot;
import com.vuelos.service.PilotService;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@WebService(endpointInterface = "com.vuelos.soap.PilotSoapService")
@Service
public class PilotSoapServiceImpl implements PilotSoapService {

    @Autowired
    private PilotService pilotService;

    @Override
    public List<Pilot> getAllPilots() {
        return pilotService.getAllPilots();
    }

    @Override
    public Pilot getPilotById(int id) {
        return pilotService.getPilotById(id).orElse(null);
    }

    @Override
    public String createPilot(Pilot pilot) {
        pilotService.savePilot(pilot);
        return "Piloto creado exitosamente.";
    }
}