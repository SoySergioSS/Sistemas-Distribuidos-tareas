package com.grupo8.tareas.service;

import com.grupo8.tareas.model.Enlace;
import com.grupo8.tareas.model.LogActividad;
import com.grupo8.tareas.model.Tarea;
import com.grupo8.tareas.repository.EnlaceRepository;
import com.grupo8.tareas.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TareaService {

    private final TareaRepository tareaRepository;
    private final EnlaceRepository enlaceRepository;
    private final LogActividadService logActividadService;

    public List<Tarea> obtenerTodas() {
        return tareaRepository.findAllByOrderByModuloAscFechaCreacionDesc();
    }

    public Optional<Tarea> obtenerPorId(Long id) {
        return tareaRepository.findById(id);
    }

    public List<Tarea> obtenerPorEstado(Tarea.EstadoTarea estado) {
        return tareaRepository.findByEstadoOrderByFechaCreacionDesc(estado);
    }

    public List<Tarea> obtenerPorModulo(Integer modulo) {
        return tareaRepository.findByModuloOrderByFechaCreacionDesc(modulo);
    }

    @Transactional
    public Tarea crear(Tarea tarea) {
        Tarea nuevaTarea = tareaRepository.save(tarea);

        logActividadService.registrar(
                LogActividad.crear(
                        nuevaTarea.getId(),
                        "CREAR",
                        String.format("Tarea creada - Módulo %d: %s", nuevaTarea.getModulo(), nuevaTarea.getTitulo())
                )
        );

        return nuevaTarea;
    }

    @Transactional
    public Tarea actualizar(Long id, Tarea tareaActualizada) {
        return tareaRepository.findById(id)
                .map(tarea -> {
                    tarea.setModulo(tareaActualizada.getModulo());
                    tarea.setTitulo(tareaActualizada.getTitulo());
                    tarea.setDescripcion(tareaActualizada.getDescripcion());
                    tarea.setEstado(tareaActualizada.getEstado());
                    tarea.setPrioridad(tareaActualizada.getPrioridad());
                    tarea.setFechaEntrega(tareaActualizada.getFechaEntrega());

                    Tarea guardada = tareaRepository.save(tarea);

                    logActividadService.registrar(
                            LogActividad.crear(
                                    guardada.getId(),
                                    "ACTUALIZAR",
                                    String.format("Tarea actualizada - Módulo %d: %s", guardada.getModulo(), guardada.getTitulo())
                            )
                    );

                    return guardada;
                })
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id: " + id));
    }

    @Transactional
    public void eliminar(Long id) {
        tareaRepository.findById(id).ifPresent(tarea -> {
            tareaRepository.deleteById(id);

            logActividadService.registrar(
                    LogActividad.crear(
                            tarea.getId(),
                            "ELIMINAR",
                            String.format("Tarea eliminada - Módulo %d: %s", tarea.getModulo(), tarea.getTitulo())
                    )
            );
        });
    }

    @Transactional
    public Enlace agregarEnlace(Long tareaId, Enlace enlace) {
        Tarea tarea = tareaRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        enlace.setTarea(tarea);
        Enlace nuevoEnlace = enlaceRepository.save(enlace);

        logActividadService.registrar(
                LogActividad.crear(
                        tarea.getId(),
                        "AGREGAR_ENLACE",
                        String.format("Se agregó un enlace a la tarea '%s': %s", tarea.getTitulo(), enlace.getUrl())
                )
        );

        return nuevoEnlace;
    }

    @Transactional
    public void eliminarEnlace(Long enlaceId) {
        enlaceRepository.findById(enlaceId).ifPresent(enlace -> {
            enlaceRepository.deleteById(enlaceId);

            logActividadService.registrar(
                    LogActividad.crear(
                            enlace.getTarea().getId(),
                            "ELIMINAR_ENLACE",
                            String.format("Se eliminó un enlace de la tarea '%s': %s",
                                    enlace.getTarea().getTitulo(),
                                    enlace.getUrl())
                    )
            );

        });
    }
}