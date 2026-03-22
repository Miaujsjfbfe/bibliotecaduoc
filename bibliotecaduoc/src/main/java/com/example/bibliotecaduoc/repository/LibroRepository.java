package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class LibroRepository {

    //crear arreglo
    private List<Libro> listaLibros = new ArrayList<>();


    //crear metodo q muestra la lista
    public List<Libro> obtenerLibros(){
        return listaLibros;
    }

    //buscar libro por id
    public Libro buscarPorId(int id){

        for(Libro libro : listaLibros){
            if(libro.getId() == id){
                return libro;
            }
        }
        return null;
    }


    //buscar por isbn
    public Libro buscarPorIsbn(String isbn){
        for(Libro libro : listaLibros){
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }

    //guardar
    public Libro guardar(Libro libro){
        listaLibros.add(libro);
        return libro;
    }


    //actualizar
    public Libro actualizar(Libro libro){
        int id = 0;
        int idPosicion = 0;

        for (int i=0; i<listaLibros.size(); i++){
            if (listaLibros.get(i).getId() == libro.getId()){
                id = libro.getId();
                idPosicion = i;
            }
        }

        Libro libro1 = new Libro();
        libro1.setId(id);
        libro1.setTitulo(libro.getTitulo());
        libro1.setAutor(libro.getAutor());
        libro1.setFechaPublicacion(libro.getFechaPublicacion());
        libro1.setEditorial(libro.getEditorial());
        libro1.setIsbn(libro.getIsbn());

        listaLibros.set(idPosicion, libro1);
        return libro1;
    }

    //eliminar
    public void eliminar(int id){
        Libro libro = buscarPorId(id);

        //op1
        if(libro != null){
            listaLibros.remove(libro);
        }

        //op2
        int idPosicion = 0;
        for(int i=0; i<listaLibros.size(); i++){
            if(listaLibros.get(i).getId() == id){
                idPosicion = i;
                break;
            }

        }
        if(idPosicion>0){
            listaLibros.remove(idPosicion);

        }

        //op3
        listaLibros.removeIf(x -> x.getId() == id);

    }










}
