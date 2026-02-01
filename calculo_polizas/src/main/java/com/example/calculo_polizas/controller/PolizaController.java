package com.example.calculo_polizas.controller;

import com.example.calculo_polizas.dto.PolizaDTO;
import com.example.calculo_polizas.dto.PolizaRequestDTO;
import com.example.calculo_polizas.model.Automovil;
import com.example.calculo_polizas.model.Propietario;
import com.example.calculo_polizas.service.PolizaServicio;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/poliza")
@CrossOrigin(origins = "*") //Conexion con el front
public class PolizaController {

    //Instanciar (inyeccion del servicio)
    public final PolizaServicio servicio;

    //Constructor
    public PolizaController(PolizaServicio servicio) {
        this.servicio = servicio;
    }

    //Metodo calcular
    @GetMapping
    public PolizaDTO calcular(@RequestParam String nombre, @RequestParam int edad, @RequestParam int accidentes, @RequestParam double valorAuto, @RequestParam String modelo){

        //Instanciar Propietario y Automovil
        Propietario p = new Propietario(nombre, edad, accidentes);
        Automovil a = new Automovil(valorAuto, modelo);

        //total
        double total = servicio.calculoCosto(p, a);
        return new PolizaDTO(nombre, total);
    }

    //Metodo POST
    @PostMapping
    public PolizaDTO calcularPost(@RequestBody PolizaRequestDTO requestDTO){
        Propietario p = new Propietario(requestDTO.getNombre(), requestDTO.getEdad(), requestDTO.getAccidentes());
        Automovil a = new Automovil(requestDTO.getValorAuto(), requestDTO.getModelo());

        p.setAutomovil(a);
        return servicio.crearPoliza(p, a);
        //double total = servicio.calculoCosto(p, a);
        //return new PolizaDTO(requestDTO.getNombre(), total);
    }

    //Listar Propietarios
    @GetMapping("/propietarios")
    public List<Propietario> listarPropietarios(){
        return servicio.listarPropietarios();
    }

    //Actualizar propietario
    @PutMapping("/propietario/{id}")
    public Propietario actualizarPropietario(@PathVariable Long id, @RequestBody Propietario p){
        return servicio.actualizarPropietario(id, p);
    }

    //Eliminar propietario
    @DeleteMapping("/propietario/{id}")
    public void eliminarPropietario(@PathVariable Long id){
        servicio.eliminarPropietario(id);
    }
}
