    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.jorge.videojuego.service;

import com.jorge.videojuego.domain.videojuego;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class videojuegoService {

    public List<videojuego> buscarDestacados() {

        List<videojuego> lista = new ArrayList<>();

        lista.add(new videojuego("God of War", "Acción", 369000.0, "/img/godofwar.jpg"));
        lista.add(new videojuego("Minecraft", "Creatividad", 180000.0, "/img/minecraft.jpg"));
        lista.add(new videojuego("FC 26", "Deportes", 369000.0, "/img/fc26.jpg"));
        lista.add(new videojuego("Call of Duty", "Shooter", 176000.0, "/img/cod.jpg"));

        return lista;
    }
}

