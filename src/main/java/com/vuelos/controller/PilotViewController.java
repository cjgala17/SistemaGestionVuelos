package com.vuelos.controller;

import com.vuelos.repository.PilotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PilotViewController {

    @Autowired
    private PilotRepository pilotRepository;

    @GetMapping("/pilotos")
    public String showPilots(Model model) {
        model.addAttribute("pilots", pilotRepository.findAll());
        return "pilots";
    }
}
