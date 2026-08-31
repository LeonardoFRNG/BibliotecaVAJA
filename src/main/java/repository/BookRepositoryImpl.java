/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;
import model.Book;
import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author leonardodicaprio
 */
public class BookRepositoryImpl implements BookRepository {
    
    @Override
    public void save(Book book) {
        String sql = "INSERT INTO Books (title, author, available_copies) " +
                "VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setInt(3, book.getAvailableCopies());
            
            //ejecutamos consulta
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Libro guardado exitosamente en la Base de Datos.");
            } 
        } catch (SQLException e) {
            System.err.println("Error al guardar al libro: " + e.getMessage());
        }
    }
    
    @Override
    public List<Book> findAll() {
        List<Book> books = new java.util.ArrayList<>();
        String sql = "SELECT * FROM Books";
        
        try (Connection conn = config.DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {
            
            // while recorre TODAS las filas que devuelva la base de datos
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setAvailableCopies(rs.getInt("available_copies"));
                books.add(book);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener libros: " + e.getMessage());
        }
        return books;
    }

    @Override
    public void updateStock(Integer bookId, int newStock) {
        String sql = "UPDATE Books SET available_copies = ? WHERE id = ?";
        
        try (Connection conn = config.DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, newStock);
            stmt.setInt(2, bookId);
            stmt.executeUpdate(); // Ejecuta la actualización en la BD
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar stock: " + e.getMessage());
        }
    }

   @Override
    public Optional<Book> findById(Integer id) {
        String sql = "SELECT * FROM Books WHERE id = ?";
        try (Connection conn = config.DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Book book = new Book();
                    book.setId(rs.getInt("id"));
                    book.setTitle(rs.getString("title"));
                    book.setAuthor(rs.getString("author"));
                    book.setAvailableCopies(rs.getInt("available_copies"));
                    return Optional.of(book);
                }
            }
        } catch (java.sql.SQLException e) {
            System.err.println("Error al buscar libro: " + e.getMessage());
        }
        return Optional.empty();
    }
}


