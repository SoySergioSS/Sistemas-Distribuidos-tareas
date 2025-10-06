package com.grupo8.tareas.repository;

import com.grupo8.tareas.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByEstadoOrderByFechaCreacionDesc(Tarea.EstadoTarea estado);
    List<Tarea> findAllByOrderByModuloAscFechaCreacionDesc();
    List<Tarea> findByModuloOrderByFechaCreacionDesc(Integer modulo);
}