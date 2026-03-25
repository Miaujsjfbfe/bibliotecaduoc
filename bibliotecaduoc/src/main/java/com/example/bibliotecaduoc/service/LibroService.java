package com.example.bibliotecaduoc.service;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.repository.LibroRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;


    //Mostrar libros
    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();
    }

    //Guardar Libros
    public Libro saveLibro(Libro libro){
        return libroRepository.guardar(libro);
    }

    //Buscar por ID
    public Libro getLibroId (int id){
        return libroRepository.buscarPorId(id);
    }


    //BUSCAR POR ISBN  //NUEVO metodo AGREGADO
    public Libro getLibroIsbn (String isbn){
        return libroRepository.buscarPorIsbn(isbn);
    }

    //Actualizar libro
    public Libro updateLibro (Libro libro){
        return libroRepository.actualizar(libro);
    }

    //Eliminar
    public String deleteLibro(int id){
        libroRepository.eliminar(id);
        return "Producto Eliminado";
    }

    public int totalLibrosV1(){
        return libroRepository.obtenerLibros().size();
    }

    public int totalLibrosV2(){
        return libroRepository.totalLibros();
    }

    //Buscar total de libros publicados por años
    public int totalFechaPubli(int fechapubli){
        return libroRepository.totalFechaPublicacion(fechapubli);
    }


    //Buscar libros por autor
    public List<Libro> librosAutor(String autorbuscar){
        return libroRepository.buscarLibrosAutor(autorbuscar);
    }

    //Libro mas antiguo
    public Libro getlibroMasAntiguo(){
        return libroRepository.libroMasAntiguo();
    }


    //Libro mas reciente
    public Libro getlibroMasReciente(){
        return libroRepository.libroMasReciente();
    }

    //ordenar
    public List<Libro> ordenarPorFecha(){
        return libroRepository.ordenarLibrosPorAnio();
    }

}
