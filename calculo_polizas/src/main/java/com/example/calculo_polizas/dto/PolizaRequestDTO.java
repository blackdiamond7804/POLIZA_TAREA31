package com.example.calculo_polizas.dto;

public class PolizaRequestDTO {

    private String nombre;
    private int edad;
    private int accidentes;
    private double valorAuto;
    private String modelo;

    public PolizaRequestDTO(){
    }

    public PolizaRequestDTO(String nombre, int edad, int accidentes, double valorAuto, String modelo) {
        this.nombre = nombre;
        this.edad = edad;
        this.accidentes = accidentes;
        this.valorAuto = valorAuto;
        this.modelo = modelo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getAccidentes() {
        return accidentes;
    }

    public void setAccidentes(int accidentes) {
        this.accidentes = accidentes;
    }

    public double getValorAuto() {
        return valorAuto;
    }

    public void setValorAuto(double valorAuto) {
        this.valorAuto = valorAuto;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
