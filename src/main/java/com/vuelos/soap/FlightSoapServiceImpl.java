package com.vuelos.soap;

import com.vuelos.entity.Flight;
import com.vuelos.service.FlightService;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@WebService(endpointInterface = "com.vuelos.soap.FlightSoapService")
@Service
public class FlightSoapServiceImpl implements FlightSoapService {

    @Autowired
    private FlightService flightService;

    @Override
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @Override
    public Flight getFlightById(int id) {
        return flightService.getFlightById(id).orElse(null);
    }

    @Override
    public String createFlight(Flight flight) {
        flightService.createFlight(flight);
        return "Vuelo creado satisfactoriamente.";
    }
}