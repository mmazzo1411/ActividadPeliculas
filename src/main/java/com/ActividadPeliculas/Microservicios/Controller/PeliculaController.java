package com.ActividadPeliculas.Microservicios.Controller;

import com.ActividadPeliculas.Microservicios.Model.Peliculas;
import com.ActividadPeliculas.Microservicios.Service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;


    @GetMapping
    public List<Peliculas> listar() {
        return peliculaService.listarPeliculas();
    }

  
    @PostMapping
    public String agregar(@RequestBody Peliculas pelicula) {
        return peliculaService.agregarPelicula(pelicula);
    }

 
    @DeleteMapping("/{nombre}")
    public String eliminar(@PathVariable String nombre) {
        return peliculaService.eliminarPelicula(nombre);
    }

    @PutMapping
    public String modificar(@RequestBody Peliculas pelicula) {
        return peliculaService.modificarPelicula(pelicula);
    }


    @GetMapping("/{nombre}")
    public String buscar(@PathVariable String nombre) {
        return peliculaService.buscarPelicula(nombre);
    }
}