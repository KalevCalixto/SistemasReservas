package com.example.demo.dto;

public class DashboardDTO {

    private Long totalUsuarios;
    private Long totalLaboratorios;

    public DashboardDTO() {
    }

    public DashboardDTO(Long totalUsuarios, Long totalLaboratorios) {
        this.totalUsuarios = totalUsuarios;
        this.totalLaboratorios = totalLaboratorios;
    }

    public Long getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(Long totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public Long getTotalLaboratorios() {
        return totalLaboratorios;
    }

    public void setTotalLaboratorios(Long totalLaboratorios) {
        this.totalLaboratorios = totalLaboratorios;
    }
}