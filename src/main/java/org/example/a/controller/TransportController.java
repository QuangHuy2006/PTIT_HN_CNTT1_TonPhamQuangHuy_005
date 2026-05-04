package org.example.a.controller;

import lombok.RequiredArgsConstructor;
import org.example.a.model.Vehicle;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.example.a.service.TransportService;

import java.util.List;

@Controller
@RequestMapping("/transport")
@RequiredArgsConstructor
public class TransportController {
    private final TransportService transportService;


    @GetMapping("/vehicles")
    public String getAllVehicles(Model model) {
        List<Vehicle> vehicles = transportService.findAllVehicles();
        model.addAttribute("vehicles", vehicles);
        return "vehicles";
    }

    @GetMapping("/vehicles/{id}")
    public String getVehicleById(@PathVariable("id") Long id, Model model) {
        Vehicle vehicle = transportService.findVehicleById(id);
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("preview", true);
        model.addAttribute("isEdit", false);
        return "create-vehicle";
    }

    @GetMapping("/vehicles/new")
    public String showCreateVehicleForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("preview", false);
        model.addAttribute("isEdit", false);
        return "create-vehicle";
    }

    @GetMapping("/vehicles/delete/{id}")
    public String deleteVehicleById(@PathVariable("id") Long id) {
        transportService.deleteVehicleById(id);
        return "redirect:/transport/vehicles";
    }

    @GetMapping("/vehicles/update/{id}")
    public String showUpdateVehicleForm(@PathVariable("id") Long id, Model model) {
        Vehicle vehicle = transportService.findVehicleById(id);
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("preview", false);
        model.addAttribute("isEdit", true);
        return "create-vehicle";
    }

    @PostMapping("/vehicles/save")
    public String saveVehiclePost(Vehicle vehicle) {
        transportService.saveVehicle(vehicle);
        return "redirect:/transport/vehicles";
    }

    @PostMapping("/vehicles/update")
    public String updateVehicle(Vehicle vehicle) {
        transportService.saveVehicle(vehicle);
        return "redirect:/transport/vehicles";
    }

    @PostMapping("/vehicles/delete")
    public String deleteVehicle(Long id) {
        transportService.deleteVehicleById(id);
        return "redirect:/transport/vehicles";
    }

    @PostMapping("/vehicles/search")
    public String searchVehicles(String keyword, Model model) {
        List<Vehicle> vehicles = transportService.findAllVehicles().stream().filter(v -> v.getLicense_plate().contains(keyword) || v.getDriver_name().contains(keyword)).toList();
        model.addAttribute("vehicles", vehicles);
        return "vehicles";
    }
}
