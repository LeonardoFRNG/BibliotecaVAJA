/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import model.Book;
import repository.BookRepository;
/**
 *
 * @author leonardodicaprio
 */
public class BookServiceImpl {
    // 1. La herramienta: El Service necesita comunicarse con la base de datos
    // pero usamos la Interfaz, no la implementación directa.
    private final BookRepository bookRepository;
    
    // 2. Inyección de Dependencias (El Constructor):
    // Obligamos a que, para crear este Service, nos tengan que dar un repositorio listo.
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    // 3. La Regla de Negocio (El Portero)
    public void saveBook(Book book) {
        //validamos la regla antes de tocar la bd
        if (book.getAvailableCopies() < 0) {
            //Lanzamos el error y el metodo se detiene aca mismo, no avanza
            throw new IllegalArgumentException("Error: el stock inicial no puede ser negativo");
        }
        //Si el stock es 0 o mayo le damos permiso al repositorio, de guardarlo
        bookRepository.save(book);
    }
    
    
}
