package com.example.demo.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.modelo.Laboratorio;
import com.example.demo.servicio.LaboratorioServicio;

@RestController
@RequestMapping("/laboratorios")
public class LaboratorioControlador {

    @Autowired
    private LaboratorioServicio laboratorioServicio;

    @GetMapping
    public List<Laboratorio> listarLaboratorios() {
        return laboratorioServicio.listarLaboratorios();
    }

    @PostMapping
    public Laboratorio guardarLaboratorio(@RequestBody Laboratorio laboratorio) {
        return laboratorioServicio.guardarLaboratorio(laboratorio);
    }
}