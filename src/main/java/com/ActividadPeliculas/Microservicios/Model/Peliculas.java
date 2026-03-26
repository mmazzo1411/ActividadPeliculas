package com.ActividadPeliculas.Microservicios.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Peliculas {
    private int id;
    private String nombre;
}