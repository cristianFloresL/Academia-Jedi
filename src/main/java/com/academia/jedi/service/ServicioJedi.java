package com.academia.jedi.service;

import com.academia.jedi.entity.Maestro;
import com.academia.jedi.entity.Padawan;
import com.academia.jedi.repository.JediRepositorio;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ServicioJedi {

    private final JediRepositorio repo = JediRepositorio.getInstancia();

    public List<Padawan> todosPadawans() { return repo.listarPadawans(); }
    public Optional<Padawan> unPadawan(Long id) { return repo.buscarPadawan(id); }
    public Padawan crearPadawan(Padawan p) {
        p.setId(repo.generarId());
        return repo.guardarPadawan(p);
    }
    public Padawan actualizarPadawan(Long id, Padawan datos) {
        return repo.buscarPadawan(id).map(p -> {
            p.setNombre(datos.getNombre());
            p.setRango(datos.getRango());
            return repo.guardarPadawan(p);
        }).orElse(null);
    }
    public void eliminarPadawan(Long id) { repo.eliminarPadawan(id); }

    public List<Maestro> todosMaestros() { return repo.listarMaestros(); }
    public Optional<Maestro> unMaestro(Long id) { return repo.buscarMaestro(id); }
    public Maestro crearMaestro(Maestro m) {
        m.setId(repo.generarId());
        return repo.guardarMaestro(m);
    }
    public Maestro actualizarMaestro(Long id, Maestro datos) {
        return repo.buscarMaestro(id).map(m -> {
            m.setNombre(datos.getNombre());
            m.setEspecialidad(datos.getEspecialidad());
            return repo.guardarMaestro(m);
        }).orElse(null);
    }
    public void eliminarMaestro(Long id) { repo.eliminarMaestro(id); }

    // Asignaciones
    public boolean asignarPadawan(Long idMaestro, Long idPadawan) {
        Optional<Maestro> maestroOpt = repo.buscarMaestro(idMaestro);
        Optional<Padawan> padawanOpt = repo.buscarPadawan(idPadawan);

        if (maestroOpt.isPresent() && padawanOpt.isPresent()) {
            Maestro m = maestroOpt.get();
            Padawan p = padawanOpt.get();
            if (p.getIdMaestro() != null) {
                return false; // ya tiene maestro
            }

            if (m.getPadawans() == null) {
                m.setPadawans(new ArrayList<>());
            }

            p.setIdMaestro(m.getId());
            m.getPadawans().add(p.getId());
            return true;
        }
        return false;
    }

    public List<Padawan> padawansDeMaestro(Long idMaestro) {
        return repo.buscarMaestro(idMaestro)
                .map(m -> {
                    List<Padawan> lista = new ArrayList<>();
                    for (Long idP : m.getPadawans()) {
                        repo.buscarPadawan(idP).ifPresent(lista::add);
                    }
                    return lista;
                }).orElse(Collections.emptyList());
    }

    public Map<String, Object> resumen() {
        int totalMaestros = repo.listarMaestros().size();
        int totalPadawans = repo.listarPadawans().size();

        double promedio = repo.listarMaestros().stream()
                .mapToInt(m -> m.getPadawans().size())
                .average()
                .orElse(0.0);

        Map<String, Object> r = new HashMap<>();
        r.put("totalMaestros", totalMaestros);
        r.put("totalPadawans", totalPadawans);
        r.put("promedioPadawansPorMaestro", promedio);
        return r;
    }

}