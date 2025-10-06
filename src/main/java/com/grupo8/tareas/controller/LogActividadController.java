package com.grupo8.tareas.controller;

import com.grupo8.tareas.service.LogActividadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class LogActividadController {

    private final LogActividadService logActividadService;

    @GetMapping("/logs")
    public String verLogs(Model model) {
        model.addAttribute("logs", logActividadService.obtenerTodos());
        return "logs";
    }
}