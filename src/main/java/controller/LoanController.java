package controller;

import service.LoanServiceImpl;

public class LoanController {
    
    private final LoanServiceImpl loanService;

    // El Controller recibe el Service a través del constructor (Inyección de dependencias)
    public LoanController(LoanServiceImpl loanService) {
        this.loanService = loanService;
    }

    // Método que será llamado desde el JOptionPane en la Vista
    public void createLoan(int userId, int bookId) {
        // Solo delega la acción al Service, no hace lógica ni consultas SQL
        loanService.borrowBook(userId, bookId);
    }
}