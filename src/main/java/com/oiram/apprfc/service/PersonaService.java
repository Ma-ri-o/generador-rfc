package com.oiram.apprfc.service;


import com.oiram.apprfc.model.Persona;
import com.oiram.apprfc.repository.PersonaRepository;
import com.oiram.apprfc.util.RfcGenera;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PersonaService {

    private final PersonaRepository repository;

    public PersonaService(PersonaRepository repository){
        this.repository = repository;
    }
    public Persona crear(String nombre, LocalDate fechaNacimiento){

        Persona persona = new Persona();
        persona.setNombre(nombre);
        persona.setFechaNacimiento(fechaNacimiento);
        persona.setRfc(RfcGenera.generar(nombre,fechaNacimiento));

        return repository.save(persona);


    }

    public List  <Persona>  obtenerPersonas(String nombre, LocalDate fechaNacimiento, String rfc){

        if (nombre != null){
            return repository.findByNombreContainingIgnoreCase(nombre);
        } else if (fechaNacimiento != null) {
            return repository.findByFechaNacimiento(fechaNacimiento);
        } else if (rfc != null) {
            return repository.findByRfcContainingIgnoreCase(rfc);
        }
            return  repository.findAll();
    }

}
