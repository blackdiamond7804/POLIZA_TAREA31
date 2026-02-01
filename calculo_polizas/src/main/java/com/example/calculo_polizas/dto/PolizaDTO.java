package com.example.calculo_polizas.dto;

public class PolizaDTO {

    private String propietario;
    private double costoTotal;

    public PolizaDTO(String propietario, double costoTotal) {
        this.propietario = propietario;
        this.costoTotal = costoTotal;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }
}
