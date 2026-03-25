package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


@Slf4j
@Repository
public class LibroRepository {

    //crear arreglo para guardar libros
    private List<Libro> listaLibros = new ArrayList<>();

    public LibroRepository(){
        //Agregar libros por defecto
        listaLibros.add(new Libro(1, "9789569646638", "Fuego y Sangre", "Penguin Random House Grupo Editorial", 2018, "George R. R. Martin"));
        listaLibros.add(new Libro(2, "9789563494150", "Quique Hache: El Mall Embrujado y Otras Historias", "Sm Ediciones", 2014, "Sergio Gomez"));
        listaLibros.add(new Libro(3, "9781484256251", "Spring Boot Persistence Best Practices", "Apress", 2020, "Anghel Leonard"));
        listaLibros.add(new Libro(4, "9789566075752", "Harry Potter y la piedra filosofal", "Salamandra", 2024, "J. K. Rowling"));
        listaLibros.add(new Libro(5, "9780439139601", "Harry Potter y el prisionero de Azkaban", "Scholastic", 1999, "J. K. Rowling"));
        listaLibros.add(new Libro(6, "9780439136365", "Harry Potter y el cáliz de fuego", "Scholastic", 2000, "J. K. Rowling"));
        listaLibros.add(new Libro(7, "9780321127426", "Effective Java", "AddisonWesley", 2008, "Joshua Bloch"));
        listaLibros.add(new Libro(8, "9780134685991", "Clean Architecture", "Prentice Hall", 2017, "Robert C. Martin"));
        listaLibros.add(new Libro(9, "9780201633610", "Design Patterns", "AddisonWesley", 1994, "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"));
        listaLibros.add(new Libro(10, "9780132350884", "Clean Code", "Prentice Hall", 2008, "Robert C. Martin"));

    }


    //crear metodo q muestra la lista
    public List<Libro> obtenerLibros(){
        return listaLibros;
    }

    //buscar libro por id
    public Libro buscarPorId(int id){

        for(Libro libro : listaLibros) {
            if (libro.getId() == id) {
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

    //Mostrar total
    public int totalLibros(){
        return listaLibros.size();
    }


    //Libros publicados por año
    public int totalFechaPublicacion(int fechapubli) {
        int cant = 0;

        for (Libro libro : listaLibros) {
            if (libro.getFechaPublicacion() == fechapubli) {
                cant++;
            }
        }

        return cant;
    }



    //Buscar por autor
    public List<Libro> buscarLibrosAutor(String autorbuscar){

        List<Libro> librosAutor = new ArrayList<>();

        for(Libro libro : listaLibros){
            if(libro.getAutor().equals(autorbuscar)){
                librosAutor.add(libro);
            }
        }

        return librosAutor;
    }

    //Libro mas antiguo
    public Libro libroMasAntiguo(){

        Libro masAntiguo = listaLibros.get(0);

        for(Libro libro : listaLibros){
            if(libro.getFechaPublicacion()< masAntiguo.getFechaPublicacion()){
                masAntiguo = libro;
            }
        }
        return masAntiguo;
    }

    //Libro mas nuevo
    public Libro libroMasReciente(){

        Libro masReciente = listaLibros.get(0);

        for(Libro libro : listaLibros){
            if(libro.getFechaPublicacion()> masReciente.getFechaPublicacion()){
                masReciente = libro;
            }
        }
        return masReciente;
    }

    //libros ordenados del mas antiguo al mas reciente
    public List<Libro> ordenarLibrosPorAnio(){

        List<Libro> lista = new ArrayList<>(listaLibros); // copia para no modificar original

        for(int i = 0; i < lista.size() - 1; i++){
            for(int j = 0; j < lista.size() - 1 - i; j++){

                if(lista.get(j).getFechaPublicacion() > lista.get(j+1).getFechaPublicacion()){

                    // intercambio
                    Libro aux = lista.get(j);
                    lista.set(j, lista.get(j+1));
                    lista.set(j+1, aux);
                }
            }
        }

        return lista;
    }

}
