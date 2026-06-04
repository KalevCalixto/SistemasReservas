package com.example.demo.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DashboardDTO;
import com.example.demo.repositorio.LaboratorioRepositorio;
import com.example.demo.repositorio.UsuarioRepositorio;

@Service
public class DashboardServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private LaboratorioRepositorio laboratorioRepositorio;

    public DashboardDTO obtenerDashboard() {

        Long totalUsuarios = usuarioRepositorio.count();

        Long totalLaboratorios = laboratorioRepositorio.count();

        return new DashboardDTO(totalUsuarios, totalLaboratorios);
    }
}