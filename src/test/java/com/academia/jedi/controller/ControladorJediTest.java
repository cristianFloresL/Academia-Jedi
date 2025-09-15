package com.academia.jedi.controller;

import com.academia.jedi.entity.Padawan;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ControladorJediTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void listarPadawans_retorna200() throws Exception {
        mockMvc.perform(get("/padawans"))
                .andExpect(status().isOk());
    }

    @Test
    void crearPadawan_retorna201() throws Exception {
        Padawan nuevo = new Padawan();
        nuevo.setNombre("Anakin");
        nuevo.setRango("Iniciado");

        mockMvc.perform(post("/padawans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(nuevo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value("Anakin"))
                .andExpect(jsonPath("$.rango").value("Iniciado"));
    }

    @Test
    void obtenerPadawan_noExiste_retorna404() throws Exception {
        mockMvc.perform(get("/padawans/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarPadawan_retorna200() throws Exception {
        Padawan nuevo = new Padawan();
        nuevo.setNombre("Luke");
        nuevo.setRango("Iniciado");

        String json = mapper.writeValueAsString(nuevo);

        String respuesta = mockMvc.perform(post("/padawans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Padawan creado = mapper.readValue(respuesta, Padawan.class);

        Padawan cambios = new Padawan();
        cambios.setNombre("Luke Skywalker");
        cambios.setRango("Avanzado");

        mockMvc.perform(put("/padawans/" + creado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(cambios)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Luke Skywalker"))
                .andExpect(jsonPath("$.rango").value("Avanzado"));
    }

    @Test
    void eliminarPadawan_retorna204() throws Exception {
        Padawan p = new Padawan();
        p.setNombre("Rey");
        p.setRango("Iniciado");

        String json = mapper.writeValueAsString(p);

        String respuesta = mockMvc.perform(post("/padawans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Padawan creado = mapper.readValue(respuesta, Padawan.class);

        mockMvc.perform(delete("/padawans/" + creado.getId()))
                .andExpect(status().isNoContent());
    }
}
