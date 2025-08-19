package com.vuelos.soap;

import com.vuelos.entity.Passenger;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService
public interface PassengerSoapService {

    @WebMethod
    List<Passenger> getAllPassengers();

    @WebMethod
    Passenger getPassengerById(@WebParam(name = "id") int id);

    @WebMethod
    String createPassenger(@WebParam(name = "passenger") Passenger passenger);
}