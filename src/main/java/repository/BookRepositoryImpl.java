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
    
    // --- MÉTODOS REQUERIDOS (Con cuerpo vacío y public) ---
    @Override
    public List<Book> findAll() {
        return null;
    }

    @Override
    public Optional<Book> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public void updateStock(Integer bookId, int newStock) {
        // Lo implementaremos más adelante
    }
    
}
