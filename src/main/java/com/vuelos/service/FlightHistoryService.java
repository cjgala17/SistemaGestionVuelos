package com.vuelos.service;

import com.vuelos.entity.FlightHistory;
import java.util.List;

public interface FlightHistoryService {
    List<FlightHistory> getAllHistory();
    List<FlightHistory> getHistoryByPassportNumber(String passportNumber);

}
