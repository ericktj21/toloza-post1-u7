package com.example.tareas.service;

import com.example.tareas.domain.TareaNotFoundException;
import com.example.tareas.domain.model.EstadoTarea;
import com.example.tareas.domain.model.Tarea;
import com.example.tareas.repository.TareaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    public Tarea buscarPorId(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNotFoundException("Tarea " + id + " no encontrada"));
    }

    public Tarea crear(Tarea tarea) {
        tarea.setEstado(EstadoTarea.PENDIENTE);
        return tareaRepository.save(tarea);
    }

    public Tarea actualizar(Long id, Tarea tareaActualizada) {
        Tarea tarea = buscarPorId(id);
        if (tareaActualizada.getTitulo() != null && !tareaActualizada.getTitulo().isBlank()) {
            tarea.setTitulo(tareaActualizada.getTitulo());
        }
        if (tareaActualizada.getDescripcion() != null) {
            tarea.setDescripcion(tareaActualizada.getDescripcion());
        }
        return tareaRepository.save(tarea);
    }

    public Tarea cambiarEstado(Long id, EstadoTarea nuevoEstado) {
        Tarea tarea = buscarPorId(id);
        tarea.setEstado(nuevoEstado);
        return tareaRepository.save(tarea);
    }

    public void eliminar(Long id) {
        buscarPorId(id); // valida existencia
        tareaRepository.deleteById(id);
    }

    public List<Tarea> buscarPorEstado(EstadoTarea estado) {
        return tareaRepository.findByEstado(estado);
    }

    public List<Tarea> buscarPorTitulo(String titulo) {
        return tareaRepository.findByTituloContainingIgnoreCase(titulo);
    }
}
