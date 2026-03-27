package com.example.Peliculas.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Peliculas.service.PeliculaService;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {


    private final PeliculaService service;


    public PeliculaController (PeliculaService service){
        this.service = service;
      
    }

    @GetMapping("/Listar")
    public List <String> buscar(){
        return service.listar();
    }

    @GetMapping("/buscar/{nombre}")
        public String buscar(@PathVariable String nombre){
            return service.buscar(nombre);
        }
    

    @PostMapping("/agregar")
        public String agregar(@RequestBody java.util.Map<String,String>body){
            String nombre= body.get("nombre");
            return service.agregar(nombre);
        
    }


    @DeleteMapping("/eliminar/{nombre}")
    public String eliminar(@PathVariable String nombre){
        service.eliminar(nombre);
        return "pelicula eliminada";
    }


   @PutMapping("/modificar")
public String modificar(@RequestBody Map<String,String> body){
    String antiguo = body.get("antiguo");
    String nuevo = body.get("nuevo");
    return service.modificar(antiguo, nuevo);
}
}
