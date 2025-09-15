package com.academia.jedi.entity;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Maestro {
    private Long id;

    @NotBlank
    private String nombre;

    private String especialidad;

    private List<Long> padawans = new ArrayList<>();
}