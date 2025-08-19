package com.vuelos.service;

import com.vuelos.entity.Flight;
import com.vuelos.entity.FlightHistory;
import com.vuelos.entity.Passenger;
import com.vuelos.repository.FlightHistoryRepository;
import com.vuelos.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class FlightHistoryServiceImpl implements FlightHistoryService {

    @Autowired
    private FlightHistoryRepository flightHistoryRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<FlightHistory> getAllHistory() {
        return flightHistoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FlightHistory> getHistoryByPassportNumber(String passportNumber) {
        Optional<Passenger> passengerOptional = passengerRepository.findByPassportNumber(passportNumber);
        return passengerOptional.map(passenger -> {
            List<FlightHistory> combinedHistory = new ArrayList<>();
            for (Flight flight : passenger.getFlights()) {
                combinedHistory.addAll(flight.getHistory());
            }
            return combinedHistory;
        }).orElse(Collections.emptyList());
    }
}
