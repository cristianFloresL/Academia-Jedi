package com.academia.jedi.service;

import com.academia.jedi.entity.Maestro;
import com.academia.jedi.entity.Padawan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ServicioJediTest {

    private ServicioJedi servicio;

    @BeforeEach
    void setUp() {
        servicio = new ServicioJedi();
    }

    @Test
    void crearYListarPadawan() {
        Padawan p = new Padawan();
        p.setNombre("Luke");
        p.setRango("Iniciado");

        Padawan creado = servicio.crearPadawan(p);

        assertNotNull(creado.getId());
        assertEquals("Luke", creado.getNombre());

        List<Padawan> lista = servicio.todosPadawans();
        assertFalse(lista.isEmpty());
    }

    @Test
    void actualizarPadawan() {
        Padawan p = new Padawan();
        p.setNombre("Anakin");
        p.setRango("Iniciado");

        Padawan creado = servicio.crearPadawan(p);

        Padawan cambios = new Padawan();
        cambios.setNombre("Anakin Skywalker");
        cambios.setRango("Caballero");

        Padawan actualizado = servicio.actualizarPadawan(creado.getId(), cambios);

        assertNotNull(actualizado);
        assertEquals("Anakin Skywalker", actualizado.getNombre());
        assertEquals("Caballero", actualizado.getRango());
    }

    @Test
    void crearYAsignarPadawanAMaestro() {
        Maestro m = new Maestro();
        m.setNombre("Yoda");
        m.setEspecialidad("Fuerza");
        Maestro maestro = servicio.crearMaestro(m);

        Padawan p = new Padawan();
        p.setNombre("Obi-Wan");
        p.setRango("Iniciado");
        Padawan padawan = servicio.crearPadawan(p);

        boolean asignado = servicio.asignarPadawan(maestro.getId(), padawan.getId());
        assertTrue(asignado);

        List<Padawan> padawansDeM = servicio.padawansDeMaestro(maestro.getId());
        assertEquals(1, padawansDeM.size());
        assertEquals("Obi-Wan", padawansDeM.get(0).getNombre());
    }

    @Test
    void resumenAcademia() {
        int maestrosIniciales = servicio.todosMaestros().size();
        int padawansIniciales = servicio.todosPadawans().size();

        Maestro m1 = servicio.crearMaestro(new Maestro(null, "Mace Windu", "Combate", null));
        Maestro m2 = servicio.crearMaestro(new Maestro(null, "Qui-Gon Jinn", "Diplomacia", null));

        Padawan p1 = servicio.crearPadawan(new Padawan(null, "Ezra", "Iniciado", null));
        Padawan p2 = servicio.crearPadawan(new Padawan(null, "Grogu", "Iniciado", null));

        servicio.asignarPadawan(m1.getId(), p1.getId());
        servicio.asignarPadawan(m2.getId(), p2.getId());

        Map<String, Object> resumen = servicio.resumen();

        assertEquals(maestrosIniciales + 2, resumen.get("totalMaestros"));
        assertEquals(padawansIniciales + 2, resumen.get("totalPadawans"));
        assertTrue((double) resumen.get("promedioPadawansPorMaestro") > 0);
    }
}
