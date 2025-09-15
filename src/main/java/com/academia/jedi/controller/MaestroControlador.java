package com.academia.jedi.controller;

import com.academia.jedi.entity.Maestro;
import com.academia.jedi.entity.Padawan;
import com.academia.jedi.service.ServicioJedi;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/maestros")
@RequiredArgsConstructor
public class MaestroControlador {

    private final ServicioJedi servicio;

    @GetMapping
    public ResponseEntity<List<Maestro>> listar() {
        return ResponseEntity.ok(servicio.todosMaestros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maestro> buscar(@PathVariable Long id) {
        return servicio.unMaestro(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Maestro> crear(@RequestBody Maestro m) {
        return ResponseEntity.status(201).body(servicio.crearMaestro(m));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Maestro> actualizar(@PathVariable Long id, @RequestBody Maestro datos) {
        Maestro actualizado = servicio.actualizarMaestro(id, datos);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        servicio.eliminarMaestro(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/padawans/{idPadawan}")
    public ResponseEntity<String> asignar(@PathVariable Long id, @PathVariable Long idPadawan) {
        boolean ok = servicio.asignarPadawan(id, idPadawan);
        return ok ? ResponseEntity.status(201).body("Asignado") : ResponseEntity.badRequest().body("No se pudo asignar");
    }

    @GetMapping("/{id}/padawans")
    public ResponseEntity<List<Padawan>> padawans(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.padawansDeMaestro(id));
    }
}