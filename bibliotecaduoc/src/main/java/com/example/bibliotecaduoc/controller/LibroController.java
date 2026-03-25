package com.example.bibliotecaduoc.controller;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.service.LibroService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")

public class LibroController {
    @Autowired
    private LibroService libroService;


    //Mostrar libros
    @GetMapping
    public List<Libro> listarLibros() {
        return libroService.getLibros();
    }

    //Agregar Libro
    @PostMapping
    public Libro agregarLibro(@RequestBody Libro libro){
        return libroService.saveLibro(libro);
    }

    //Buscar Libro ID
    @GetMapping("{id}")
    public Libro buscarLibro(@PathVariable int id){
        return libroService.getLibroId(id);
    }

    //BUSCAR POR ISBN
    @GetMapping("/isbn/{isbn}")
    public Libro buscarLibroIsbn(@PathVariable String isbn){
        return libroService.getLibroIsbn(isbn);
    }

    //Actualizar Libro
    @PutMapping("{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro){
        return libroService.updateLibro(libro);
    }

    //Eliminar Libro
    @DeleteMapping("{id}")
    public String eliminarLibro(@PathVariable int id){
        return libroService.deleteLibro(id);
    }

    //Total Libro
    @GetMapping("/total")
    public int totallibrosV2(){
        return libroService.totalLibrosV2();
    }


    @GetMapping("/fp/{fechapubli}")
    public int totalFechaPublicacion(@PathVariable int fechapubli){
        return libroService.totalFechaPubli(fechapubli);
    }

    @GetMapping("/librosAutor/{autorbuscar}")
    public List<Libro> librosAutor(@PathVariable String autorbuscar){
        return libroService.librosAutor(autorbuscar);
    }

    @GetMapping("/libroAntiguo")
    public Libro libroMasAntiguo(){
        return libroService.getlibroMasAntiguo();
    }

    @GetMapping("/libroReciente")
    public Libro libroMasReciente(){
        return libroService.getlibroMasReciente();
    }

    @GetMapping("/librosOrdenados")
    public List<Libro> OrdenadosPorFecha(){
        return libroService.ordenarPorFecha();
    }

}