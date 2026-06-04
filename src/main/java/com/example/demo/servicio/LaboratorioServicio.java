package com.example.demo.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modelo.Laboratorio;
import com.example.demo.repositorio.LaboratorioRepositorio;

@Service
public class LaboratorioServicio {

    @Autowired
    private LaboratorioRepositorio laboratorioRepositorio;

    public List<Laboratorio> listarLaboratorios() {
        return laboratorioRepositorio.findAll();
    }

    public Laboratorio guardarLaboratorio(Laboratorio laboratorio) {
        return laboratorioRepositorio.save(laboratorio);
    }
}