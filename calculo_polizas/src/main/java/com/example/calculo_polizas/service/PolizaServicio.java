package com.example.calculo_polizas.service;

import com.example.calculo_polizas.dto.PolizaDTO;
import com.example.calculo_polizas.model.Automovil;
import com.example.calculo_polizas.model.Propietario;
import com.example.calculo_polizas.repository.AutomovilRepository;
import com.example.calculo_polizas.repository.PropietarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PolizaServicio {

    private final PropietarioRepository propietarioRepo;
    private final AutomovilRepository automovilRepo;

    public PolizaServicio(PropietarioRepository propietarioRepo, AutomovilRepository automovilRepo) {
        this.propietarioRepo = propietarioRepo;
        this.automovilRepo = automovilRepo;
    }

    //CREAR
    public PolizaDTO crearPoliza(Propietario p, Automovil a) {
        validarPropietario(p);

        propietarioRepo.save(p);

        double total = calculoCosto(p, a);
        return new PolizaDTO(p.getNombre(), total);
    }

    //LISTAR
    public List<Propietario> listarPropietarios(){
        return propietarioRepo.findAll();
    }

    //ACTUALIZAR
    public Propietario actualizarPropietario(Long id, Propietario nuevo) {
        return propietarioRepo.findById(id).map(p -> {
            //p.setNombre(nuevo.getNombre());
            p.setEdad(nuevo.getEdad());
            p.setAccidentes(nuevo.getAccidentes());
            p.getAutomovil().setValor(nuevo.getAutomovil().getValor());
            p.getAutomovil().setModelo(nuevo.getAutomovil().getModelo());

            return propietarioRepo.save(p);
        }).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Propietario no encontrado")
        );
    }

    //ELIMINAR
    public void eliminarPropietario(Long id){
        if(!propietarioRepo.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Propietario no existe");
        }
        propietarioRepo.deleteById(id);
    }

    //LOGICA
    public double calculoCosto(Propietario p, Automovil a){

        validarPropietario(p);

        double total = 0;

        //cargo por valor del automovil
        total += a.getValor() * 0.035;

        //cargo por modelo
        switch (a.getModelo()){
            case "A" -> total += a.getValor() *0.011;
            case "B" -> total += a.getValor() *0.012;
            case "C" -> total += a.getValor() *0.015;
        }

        //Cargo por edad
        if(p.getEdad() <= 24) total += 360;
        else if (p.getEdad() <= 53) total += 240;
        else total += 430;

        //Cargo por accidentes
        if(p.getAccidentes() <= 3){

            total += p.getAccidentes() * 17;
        }else{
            total += (3 * 17) + ((p.getAccidentes() - 3) * 21);
        }
        return total;
    }

    private void validarPropietario(Propietario p){
        //Validar edad del propietario
        if (p.getEdad() < 18 || p.getEdad() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "propietario no asegurado");
        }
    }
}