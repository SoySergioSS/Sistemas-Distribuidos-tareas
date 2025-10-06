package com.grupo8.tareas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("curso", "Sistemas Distribuidos");
        model.addAttribute("universidad", "Universidad Nacional Mayor de San Marcos");

        String[] integrantes = {
                "Marcos Juarez, Sergio André - 22200176",
                "Marín - Código",
                "Ortega - Código",
                "Tarazona - Código"
        };
        model.addAttribute("integrantes", integrantes);

        return "index";
    }
}