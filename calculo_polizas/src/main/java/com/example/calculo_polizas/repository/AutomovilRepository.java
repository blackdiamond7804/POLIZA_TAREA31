package com.example.calculo_polizas.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.calculo_polizas.model.Automovil;

public interface AutomovilRepository extends JpaRepository<Automovil, Long> {
}