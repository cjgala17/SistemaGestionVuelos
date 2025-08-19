package com.vuelos.soap;

import com.vuelos.entity.Flight;
import com.vuelos.entity.FlightHistory;
import com.vuelos.repository.FlightRepository;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@WebService(endpointInterface = "com.vuelos.soap.FlightHistorySoapService")
@Service
public class FlightHistorySoapServiceImpl implements FlightHistorySoapService {

    @Autowired
    private FlightRepository flightRepository;

    @Override
    @Transactional(readOnly = true)
    public List<FlightHistory> getHistoryForFlight(int flightId) {
        return flightRepository.findById(flightId)
                .map(Flight::getHistory)
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado con id: " + flightId));
    }
}