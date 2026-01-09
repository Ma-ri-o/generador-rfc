package com.oiram.apprfc.controller;

import com.oiram.apprfc.model.Persona;
import com.oiram.apprfc.service.PersonaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/personas")
public class PersonaController {

    private final PersonaService service;

    public PersonaController(PersonaService service){
        this.service = service;
    }

    @PostMapping
    public Persona crear(
            @RequestParam String nombre,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaNacimiento
    ){
        return service.crear(nombre,  fechaNacimiento);
    }

    @GetMapping
    public List  <Persona> obtenerPersonas(
            @RequestParam (required = false) String nombre,
            @RequestParam (required = false) String rfc,
            @RequestParam (required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaNacimiento


    ){
        return service.obtenerPersonas(nombre,  fechaNacimiento, rfc);
    }
}
