package com.vuelos.soap;

import com.vuelos.entity.FlightHistory;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService
public interface FlightHistorySoapService {

    @WebMethod
    List<FlightHistory> getHistoryForFlight(@WebParam(name = "flightId") int flightId);

}
