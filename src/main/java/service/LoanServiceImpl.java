package service;

import model.Book;
import model.Loan;
import model.LoanStatus;
import model.User;
import repository.BookRepository;
import repository.LoanRepositoryImpl;
import java.time.LocalDate;
import java.util.Optional;

public class LoanServiceImpl {

    private final LoanRepositoryImpl loanRepository;
    private final BookRepository bookRepository;

    public LoanServiceImpl(LoanRepositoryImpl loanRepository, BookRepository bookRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
    }

    public void borrowBook(int userId, int bookId) {
        // 1. Buscamos el libro en la base de datos
        Optional<Book> bookOpt = bookRepository.findById(bookId);

        if (bookOpt.isEmpty()) {
            throw new IllegalArgumentException("Error: El libro con ID " + bookId + " no existe.");
        }

        Book book = bookOpt.get();

        // 2. REGLA DE NEGOCIO: Validamos que haya stock disponible
        if (book.getAvailableCopies() <= 0) {
            // Usamos IllegalStateException porque es un problema del estado actual (no hay stock)
            throw new IllegalStateException("Lo sentimos, no hay copias disponibles de '" + book.getTitle() + "'.");
        }

        // 3. Todo está en regla. Armamos el objeto Préstamo usando COMPOSICIÓN.
        User user = new User();
        user.setId(userId); // Solo necesitamos el ID para la relación

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBook(book);
        loan.setLoanDate(LocalDate.now());
        loan.setStatus(LoanStatus.ACTIVO);

        // 4. Mandamos el préstamo a la transacción segura
        loanRepository.saveLoanTransaction(loan); 
    }
}