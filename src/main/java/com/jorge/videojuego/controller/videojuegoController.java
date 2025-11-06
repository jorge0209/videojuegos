/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jorge.videojuego.controller;

import com.jorge.videojuego.service.videojuegoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class videojuegoController {

    private final videojuegoService servicio;

    public videojuegoController(videojuegoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("listaVideojuegos", servicio.buscarDestacados());

        return "listado";
    }
}

