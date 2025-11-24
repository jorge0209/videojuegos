/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jorge.videojuego.repository;

/**
 *
 * @author Usuario
 */
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jorge.videojuego.domain.videojuego;

@Repository
public interface videojuegoRepository extends JpaRepository<videojuego, Integer> {
}
