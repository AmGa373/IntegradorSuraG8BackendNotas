package com.example.PruebaConexionFrontBack.repositorios;

import com.example.PruebaConexionFrontBack.modelos.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IRepositorioNota extends JpaRepository<Nota,Integer> {
    List<Nota> findByEmailEstudiante(String emailEstudiante);
}
