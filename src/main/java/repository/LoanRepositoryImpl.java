package repository;

import config.DatabaseConnection;
import model.Loan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LoanRepositoryImpl {

    public void saveLoanTransaction(Loan loan) {
        
        // 1. Preparamos las DOS consultas SQL
        String insertLoan = "INSERT INTO Loans (user_id, book_id, loan_date, status) VALUES (?, ?, ?, ?)";
        String updateBook = "UPDATE Books SET available_copies = available_copies - 1 WHERE id = ?";

        Connection conn = null;

        try {
            conn = DatabaseConnection.getConnection();
            
            // LA CLAVE MÁGICA: Apagamos el guardado automático
            conn.setAutoCommit(false); 

            // PASO A: Insertar el préstamo
            try (PreparedStatement stmtLoan = conn.prepareStatement(insertLoan)) {
                stmtLoan.setInt(1, loan.getUser().getId());
                stmtLoan.setInt(2, loan.getBook().getId());
                stmtLoan.setDate(3, java.sql.Date.valueOf(loan.getLoanDate()));
                stmtLoan.setString(4, loan.getStatus().name());
                
                stmtLoan.executeUpdate(); // Se ejecuta, pero NO se guarda definitivo aún
            }

            // PASO B: Actualizar el inventario del libro
            try (PreparedStatement stmtBook = conn.prepareStatement(updateBook)) {
                stmtBook.setInt(1, loan.getBook().getId());
                
                stmtBook.executeUpdate(); // Se ejecuta, pero NO se guarda definitivo aún
            }

            // SI LLEGAMOS AQUÍ, TODO SALIÓ BIEN. CONFIRMAMOS EL GUARDADO (COMMIT)
            conn.commit();
            System.out.println("Préstamo y actualización de inventario completados con éxito.");

        } catch (SQLException e) {
            // SI ALGO FALLÓ EN EL PASO A O B, DESHACEMOS TODO (ROLLBACK)
            if (conn != null) {
                try {
                    conn.rollback(); 
                    System.err.println("Error crítico. Se deshicieron los cambios de la base de datos: " + e.getMessage());
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            // Por último, siempre devolvemos la conexión a su estado normal y la cerramos
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}