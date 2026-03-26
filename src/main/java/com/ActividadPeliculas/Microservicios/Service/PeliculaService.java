package com.ActividadPeliculas.Microservicios.Service;


import com.ActividadPeliculas.Microservicios.Model.Peliculas;
import com.ActividadPeliculas.Microservicios.Repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    public List<Peliculas> listarPeliculas() {
        return peliculaRepository.obtenerPeliculas();
    }

    public String agregarPelicula(Peliculas pelicula) {

        if (pelicula.getNombre() == null || pelicula.getNombre().trim().isEmpty()) {
            return "El nombre de la película no puede ser vacío ni nulo";
        }
        

        if (peliculaRepository.buscarPorNombre(pelicula.getNombre()) != null) {
            return "La película ya existe";
        }
        
        peliculaRepository.guardar(pelicula);
        return "Película agregada correctamente";
    }

    public String eliminarPelicula(String nombre) {
        Peliculas p = peliculaRepository.buscarPorNombre(nombre);
        

        if (p == null) {
            return "Película no encontrada";
        }
        
        peliculaRepository.eliminar(p);
        return "Película eliminada correctamente";
    }

    public String modificarPelicula(Peliculas pelicula) {
        if (pelicula.getNombre() == null || pelicula.getNombre().trim().isEmpty()) {
            return "El nombre de la película no puede ser vacío ni nulo";
        }
        
        Peliculas pExistente = peliculaRepository.buscarPorId(pelicula.getId());
        
        if (pExistente == null) {
            return "Película no encontrada"; 
        }
        
        pExistente.setNombre(pelicula.getNombre());
        return "Película actualizada correctamente";
    }

    public String buscarPelicula(String nombre) {
        Peliculas p = peliculaRepository.buscarPorNombre(nombre);
        
        if (p != null) {
            return "La película '" + p.getNombre() + "' sí existe en el catálogo.";
        } else {
            return "Película no encontrada";
        }
    }
}