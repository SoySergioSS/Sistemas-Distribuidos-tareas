package com.grupo8.tareas.controller;

import com.grupo8.tareas.model.Enlace;
import com.grupo8.tareas.model.LogActividad;
import com.grupo8.tareas.model.Tarea;
import com.grupo8.tareas.service.LogActividadService;
import com.grupo8.tareas.service.TareaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService tareaService;
    private final LogActividadService logActividadService;

    @GetMapping
    public String listar(Model model) {
        List<Tarea> tareas = tareaService.obtenerTodas();
        model.addAttribute("tareas", tareas);
        model.addAttribute("nuevaTarea", new Tarea());

        try {
            List<LogActividad> logs = logActividadService.obtenerTodos();
            model.addAttribute("logs", logs);
        } catch (Exception e) {
            model.addAttribute("logs", List.of());
        }

        return "tareas";
    }

    @PostMapping("/crear")
    public String crear(@Valid @ModelAttribute("nuevaTarea") Tarea tarea,
                        BindingResult result,
                        RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Error al crear la tarea");
            return "redirect:/tareas";
        }

        try {
            tareaService.crear(tarea);
            redirectAttributes.addFlashAttribute("mensaje", "Tarea creada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al crear la tarea: " + e.getMessage());
        }

        return "redirect:/tareas";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @RequestParam Integer modulo,
                             @RequestParam String titulo,
                             @RequestParam(required = false) String descripcion,
                             @RequestParam Tarea.EstadoTarea estado,
                             @RequestParam Tarea.PrioridadTarea prioridad,
                             RedirectAttributes redirectAttributes) {
        try {
            Tarea tarea = new Tarea();
            tarea.setModulo(modulo);
            tarea.setTitulo(titulo);
            tarea.setDescripcion(descripcion);
            tarea.setEstado(estado);
            tarea.setPrioridad(prioridad);

            tareaService.actualizar(id, tarea);
            redirectAttributes.addFlashAttribute("mensaje", "Tarea actualizada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar la tarea: " + e.getMessage());
        }

        return "redirect:/tareas";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            tareaService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensaje", "Tarea eliminada exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar la tarea: " + e.getMessage());
        }

        return "redirect:/tareas";
    }

    @PostMapping("/cambiar-estado/{id}")
    public String cambiarEstado(@PathVariable Long id,
                                @RequestParam Tarea.EstadoTarea estado,
                                RedirectAttributes redirectAttributes) {
        try {
            Tarea tarea = tareaService.obtenerPorId(id)
                    .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

            tarea.setEstado(estado);
            tareaService.actualizar(id, tarea);

            redirectAttributes.addFlashAttribute("mensaje", "Estado actualizado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al cambiar estado: " + e.getMessage());
        }

        return "redirect:/tareas";
    }

    @PostMapping("/agregar-enlace/{id}")
    public String agregarEnlace(@PathVariable Long id,
                                @RequestParam String url,
                                @RequestParam Enlace.TipoEnlace tipo,
                                @RequestParam(required = false) String descripcion,
                                RedirectAttributes redirectAttributes) {
        try {
            Enlace enlace = new Enlace();
            enlace.setUrl(url);
            enlace.setTipo(tipo);
            enlace.setDescripcion(descripcion);

            tareaService.agregarEnlace(id, enlace);
            redirectAttributes.addFlashAttribute("mensaje", "Enlace agregado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al agregar enlace: " + e.getMessage());
        }

        return "redirect:/tareas";
    }

    @PostMapping("/eliminar-enlace/{id}")
    public String eliminarEnlace(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            tareaService.eliminarEnlace(id);
            redirectAttributes.addFlashAttribute("mensaje", "Enlace eliminado exitosamente");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar enlace: " + e.getMessage());
        }

        return "redirect:/tareas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Tarea tarea = tareaService.obtenerPorId(id)
                    .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
            model.addAttribute("tarea", tarea);
            return "editar-tarea";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo cargar la tarea: " + e.getMessage());
            return "redirect:/tareas";
        }
    }

    @GetMapping("/publico")
    public String listarPublico(Model model) {
        List<Tarea> tareas = tareaService.obtenerTodas();
        model.addAttribute("tareas", tareas);
        return "tareas-publico";
    }
}