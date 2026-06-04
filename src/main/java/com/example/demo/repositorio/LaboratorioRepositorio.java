package com.example.demo.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.modelo.Laboratorio;

public interface LaboratorioRepositorio extends JpaRepository<Laboratorio, Long> {

}