package com.vuelos.controller;

import com.vuelos.service.FlightHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FlightHistoryViewController {

    @Autowired
    private FlightHistoryService flightHistoryService;


    @GetMapping("/historial-vuelos")
    public String showFlightHistory(@RequestParam(name = "passport", required = false) String passportNumber, Model model) {
        if (passportNumber != null && !passportNumber.isEmpty()) {
            model.addAttribute("historyRecords", flightHistoryService.getHistoryByPassportNumber(passportNumber));
            model.addAttribute("searchedPassport", passportNumber);
        } else {
            model.addAttribute("historyRecords", flightHistoryService.getAllHistory());
        }
        return "flight-history";
    }
}
