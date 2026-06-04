package com.example.demo.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DashboardDTO;
import com.example.demo.servicio.DashboardServicio;

@RestController
public class DashboardControlador {

    @Autowired
    private DashboardServicio dashboardServicio;

    @GetMapping("/dashboard")
    public DashboardDTO obtenerDashboard() {
        return dashboardServicio.obtenerDashboard();
    }
}