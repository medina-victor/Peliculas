package com.example.Peliculas.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class PeliculaRepository {


    private List<String> Peliculas = new ArrayList<>();

    public PeliculaRepository(){
        Peliculas.add("AVATAR 4");
        Peliculas.add("REY LEON");
        Peliculas.add("AVENGERS ENDGAME");
        Peliculas.add("TELEFONO NEGRO 2");
    }


    public List<String>obtenerPeliculas(){
        return Peliculas;
    }

    public void agregarPelicula(String nombre){
        Peliculas.add(nombre);
    }

   
     public boolean existe(String nombre){
        return Peliculas.stream()
        .anyMatch(p -> p.trim().equalsIgnoreCase(nombre.trim()));
    }

    public void eliminarPelicula(String nombre){
        Peliculas.remove(nombre);

    }

    public void modificarPelicula(String antiguo, String nuevo){
        int index = Peliculas.indexOf(antiguo);
        if(index !=-1){
            Peliculas.set(index, nuevo);
        }

    }

    public String buscarPelicula(String nombre){
        if (Peliculas.contains(nombre)){
            return nombre;
        }
        return "no encontrado";
    }
}



