    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.jorge.videojuego.service;

import com.jorge.videojuego.domain.videojuego;
import com.jorge.videojuego.repository.videojuegoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class videojuegoService {

    private final videojuegoRepository videojuegoRepository;

    public videojuegoService(videojuegoRepository videojuegoRepository) {
        this.videojuegoRepository = videojuegoRepository;
    }

    public List<videojuego> listar() {
        return videojuegoRepository.findAll();
    }
}

