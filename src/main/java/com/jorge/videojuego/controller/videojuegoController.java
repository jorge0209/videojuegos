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

    private final videojuegoService videojuegoService;

    public videojuegoController(videojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    
    @GetMapping("/")
public String homeRedirect() {
    return "redirect:/videojuegos";
}


    @GetMapping("/videojuegos")
    public String listarVideojuegos(Model model) {
        model.addAttribute("videojuegos", videojuegoService.listar());
        return "listado"; 
    }
}



