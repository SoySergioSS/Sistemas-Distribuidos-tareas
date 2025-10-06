package com.grupo8.tareas.service;

import com.grupo8.tareas.model.LogActividad;
import com.grupo8.tareas.repository.LogActividadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LogActividadService {

    private final LogActividadRepository logActividadRepository;

    public void registrar(LogActividad log) {
        logActividadRepository.guardar(log);
    }

    public List<LogActividad> obtenerTodos() {
        return logActividadRepository.obtenerTodos();
    }
}