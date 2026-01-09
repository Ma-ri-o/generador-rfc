package com.oiram.apprfc.repository;

import com.oiram.apprfc.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PersonaRepository  extends JpaRepository <Persona, Long> {

    List <Persona> findByNombreContainingIgnoreCase(String nombre);
    List <Persona> findByFechaNacimiento(LocalDate fechaNacimiento);
    List <Persona> findByRfcContainingIgnoreCase(String rfc);






}
