package com.vuelos.soap;

import com.vuelos.entity.Flight;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService
public interface FlightSoapService {

    @WebMethod
    List<Flight> getAllFlights();

    @WebMethod
    Flight getFlightById(@WebParam(name = "id") int id);

    @WebMethod
    String createFlight(@WebParam(name = "flight") Flight flight);
}