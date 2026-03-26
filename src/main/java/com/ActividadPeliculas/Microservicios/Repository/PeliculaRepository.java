package com.ActividadPeliculas.Microservicios.Repository;


import com.ActividadPeliculas.Microservicios.Model.Peliculas;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PeliculaRepository {

    private List<Peliculas> listaPeliculas = new ArrayList<>();

    public List<Peliculas> obtenerPeliculas() {
        return listaPeliculas;
    }

    public void guardar(Peliculas pelicula) {
        listaPeliculas.add(pelicula);
    }

    public Peliculas buscarPorNombre(String nombre) {
        for (Peliculas p : listaPeliculas) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public Peliculas buscarPorId(int id) {
        for (Peliculas p : listaPeliculas) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void eliminar(Peliculas pelicula) {
        listaPeliculas.remove(pelicula);
    }
}