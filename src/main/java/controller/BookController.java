/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Book;
import service.BookServiceImpl;

/**
 *
 * @author leonardodicaprio
 */
public class BookController {
    private final BookServiceImpl bookService;

    public BookController(BookServiceImpl bookService) {
        this.bookService = bookService;
    }
    
    //el controlador recibe los datos sueltos de la vista, arma el objeto, y se lo pasa a service
    public void createBook(String title, String author, int availableCopies) {
        Book newBook = new Book();
        
        newBook.setTitle(title);
        newBook.setAuthor(author);
        newBook.setAvailable_copies(availableCopies);
        bookService.saveBook(newBook);
    }
}
