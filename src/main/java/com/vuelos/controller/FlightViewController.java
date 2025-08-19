package com.vuelos.controller;

import com.vuelos.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FlightViewController {

    @Autowired
    private FlightRepository flightRepository;

    @GetMapping("/vuelos")
    public String showFlights(Model model) {
        var flights = flightRepository.findAll();
        System.out.println("Número de vuelos encontrados: " + flights.size());
        model.addAttribute("flights", flights);
        return "flights";
    }
}