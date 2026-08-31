/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;
import model.Book;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author leonardodicaprio
 */
public interface BookRepository {
    void save(Book book);
    List<Book> findAll();
    Optional<Book> findById(Integer id);
    void updateStock(Integer bookId, int newStock); //Lo usaremos al prestar/devolver
}
