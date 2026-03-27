package com.example.Peliculas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Peliculas.repository.PeliculaRepository;



@Service
public class PeliculaService {

    private final PeliculaRepository repository;


    public PeliculaService(PeliculaRepository repository){
        this.repository =repository;
    }

    public List<String> listar(){
        return repository.obtenerPeliculas();
    }

    public String agregar(String nombre){
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre de la película no puede estar vacio";
        }

        if (repository.existe(nombre)) {
            return "La pelicula ya existe";
        }

        repository.agregarPelicula(nombre.trim());
        return "Película agregada";
    }


    public String eliminar(String nombre){
        if (!repository.existe(nombre)) {
            return "No se puede eliminar la película no existe";
        }

        repository.eliminarPelicula(nombre.trim());
        return "Pelicula eliminada";
    }

public String modificar(String antiguo, String nuevo){
  
    if (!repository.existe(antiguo)) {
        return "No se puede modificar la pelicula no existe";
    }

    if (repository.existe(nuevo)) {
        return "No se puede modificar, la nueva pelicula ya existe";
    }

    repository.modificarPelicula(antiguo.trim(), nuevo.trim());
    return "Pelicula modificada";
}   
    public String buscar(String nombre){
        return repository.buscarPelicula(nombre);
    }
}
