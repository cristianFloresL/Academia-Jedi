package com.academia.jedi.controller;

import com.academia.jedi.entity.Padawan;
import com.academia.jedi.service.ServicioJedi;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/padawans")
@RequiredArgsConstructor
public class PadawanControlador {

    private final ServicioJedi servicio;

    @GetMapping
    @Operation(summary = "Listar todos los padawans")
    public ResponseEntity<List<Padawan>> listar() {
        return ResponseEntity.ok(servicio.todosPadawans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Padawan> buscar(@PathVariable Long id) {
        return servicio.unPadawan(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Padawan> crear(@Valid @RequestBody Padawan p) {
        return ResponseEntity.status(201).body(servicio.crearPadawan(p));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Padawan> actualizar(@PathVariable Long id, @RequestBody Padawan datos) {
        Padawan actualizado = servicio.actualizarPadawan(id, datos);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        servicio.eliminarPadawan(id);
        return ResponseEntity.noContent().build();
    }
}