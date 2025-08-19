package com.vuelos.soap;

import com.vuelos.entity.Passenger;
import com.vuelos.service.PassengerService;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@WebService(endpointInterface = "com.vuelos.soap.PassengerSoapService")
@Service
public class PassengerSoapServiceImpl implements PassengerSoapService {

    @Autowired
    private PassengerService passengerService;

    @Override
    public List<Passenger> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    @Override
    public Passenger getPassengerById(int id) {
        return passengerService.getPassengerById(id).orElse(null);
    }

    @Override
    public String createPassenger(Passenger passenger) {
        passengerService.savePassenger(passenger);
        return "Pasajero creado correctamente.";
    }
}