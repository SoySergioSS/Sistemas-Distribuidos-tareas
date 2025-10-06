package com.grupo8.tareas.repository;

import com.grupo8.tareas.model.Enlace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnlaceRepository extends JpaRepository<Enlace, Long> {
    List<Enlace> findByTareaId(Long tareaId);
}