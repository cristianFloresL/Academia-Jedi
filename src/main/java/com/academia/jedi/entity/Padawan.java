package com.academia.jedi.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Padawan {
    private Long id;

    @NotBlank
    private String nombre;

    private String rango;

    private Long idMaestro;
}