package com.vuelos.controller;

import com.vuelos.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PassengerViewController {

    @Autowired
    private PassengerRepository passengerRepository;

    @GetMapping("/pasajeros")
    public String showPassengers(Model model) {
        model.addAttribute("passengers", passengerRepository.findAll());
        return "passengers";
    }
}
