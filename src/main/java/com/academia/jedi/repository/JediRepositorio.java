package com.academia.jedi.repository;

import com.academia.jedi.entity.Maestro;
import com.academia.jedi.entity.Padawan;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class JediRepositorio {

    private final Map<Long, Padawan> padawans = new HashMap<>();
    private final Map<Long, Maestro> maestros = new HashMap<>();
    private final AtomicLong generadorId = new AtomicLong(1);

    private static JediRepositorio instancia;

    private JediRepositorio() {}

    public static synchronized JediRepositorio getInstancia() {
        if (instancia == null) {
            instancia = new JediRepositorio();
        }
        return instancia;
    }

    @PostConstruct
    public void datosIniciales() {
        Maestro m1 = new Maestro();
        m1.setId(generadorId.getAndIncrement());
        m1.setNombre("Yoda");
        m1.setEspecialidad("Sabiduría");

        Maestro m2 = new Maestro();
        m2.setId(generadorId.getAndIncrement());
        m2.setNombre("Obi-Wan");
        m2.setEspecialidad("Defensa");

        Padawan p1 = new Padawan();
        p1.setId(generadorId.getAndIncrement());
        p1.setNombre("Luke Skywalker");
        p1.setRango("Iniciado");

        Padawan p2 = new Padawan();
        p2.setId(generadorId.getAndIncrement());
        p2.setNombre("Ahsoka Tano");
        p2.setRango("Avanzado");

        Padawan p3 = new Padawan();
        p3.setId(generadorId.getAndIncrement());
        p3.setNombre("Rey");
        p3.setRango("Iniciado");

        maestros.put(m1.getId(), m1);
        maestros.put(m2.getId(), m2);

        padawans.put(p1.getId(), p1);
        padawans.put(p2.getId(), p2);
        padawans.put(p3.getId(), p3);
    }

    public List<Padawan> listarPadawans() { return new ArrayList<>(padawans.values()); }
    public Optional<Padawan> buscarPadawan(Long id) { return Optional.ofNullable(padawans.get(id)); }
    public Padawan guardarPadawan(Padawan p) { padawans.put(p.getId(), p); return p; }
    public void eliminarPadawan(Long id) { padawans.remove(id); }

    public List<Maestro> listarMaestros() { return new ArrayList<>(maestros.values()); }
    public Optional<Maestro> buscarMaestro(Long id) { return Optional.ofNullable(maestros.get(id)); }
    public Maestro guardarMaestro(Maestro m) { maestros.put(m.getId(), m); return m; }
    public void eliminarMaestro(Long id) { maestros.remove(id); }

    public Long generarId() { return generadorId.getAndIncrement(); }
}