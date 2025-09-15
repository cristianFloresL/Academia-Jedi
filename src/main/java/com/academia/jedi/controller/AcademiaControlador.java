package com.academia.jedi.controller;

import com.academia.jedi.service.ServicioJedi;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/academia")
@RequiredArgsConstructor
public class AcademiaControlador {

    private final ServicioJedi servicio;

    @GetMapping("/resumen")
    public ResponseEntity<Map<String, Object>> resumen() {
        return ResponseEntity.ok(servicio.resumen());
    }
}