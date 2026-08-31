package view;

import controller.BookController;
import controller.LoanController;
import exception.UnauthorizedException;
import model.Book;
import model.User;
import repository.BookRepositoryImpl;
import repository.LoanRepositoryImpl;
import repository.UserRepositoryImpl;
import service.BookServiceImpl;
import service.LoanServiceImpl;
import service.UserServiceImpl;
import java.util.List;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        
        // --- 1. INYECCIÓN DE DEPENDENCIAS GLOBAL ---
        BookRepositoryImpl bookRepo = new BookRepositoryImpl();
        BookServiceImpl bookService = new BookServiceImpl(bookRepo);
        BookController bookController = new BookController(bookService);
        
        LoanRepositoryImpl loanRepo = new LoanRepositoryImpl();
        LoanServiceImpl loanService = new LoanServiceImpl(loanRepo, bookRepo);
        LoanController loanController = new LoanController(loanService);

        UserRepositoryImpl userRepo = new UserRepositoryImpl();
        UserServiceImpl userService = new UserServiceImpl(userRepo);

        // --- 2. SISTEMA DE LOGIN ---
        User usuarioLogueado = null;
        
        while (usuarioLogueado == null) {
            try {
                String user = JOptionPane.showInputDialog("=== SISTEMA BIBLIOTECA ===\nIngrese su usuario:");
                if (user == null) System.exit(0); // Cierra si presiona Cancelar
                
                String pass = JOptionPane.showInputDialog("Ingrese su contraseña:");
                if (pass == null) System.exit(0);

                // Llamamos al Service para validar
                usuarioLogueado = userService.login(user, pass);
                JOptionPane.showMessageDialog(null, "¡Bienvenido " + usuarioLogueado.getUsername() + "!\nRol: " + usuarioLogueado.getRole());
                
            } catch (UnauthorizedException e) {
                // Atrapamos nuestra excepción personalizada
                JOptionPane.showMessageDialog(null, e.getMessage(), "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
            }
        }

        // --- 3. MENÚ BASADO EN ROLES ---
        boolean salir = false;

        while (!salir) {
            String menu = "";
            
            // Si es ADMIN, le mostramos el menú de gestión
            if (usuarioLogueado.getRole().equals("ADMIN")) {
                menu = "=== MENÚ ADMINISTRADOR ===\n"
                     + "1. Registrar nuevo libro\n"
                     + "2. Prestar un libro\n"
                     + "3. Ver catálogo de libros\n"
                     + "4. Salir\n\n"
                     + "Elija una opción:";
            } 
            // Si es LECTOR, le mostramos un menú limitado
            else if (usuarioLogueado.getRole().equals("LECTOR")) {
                menu = "=== MENÚ LECTOR ===\n"
                     + "3. Ver catálogo de libros\n"
                     + "4. Salir\n\n"
                     + "Elija una opción:";
            }

            String opcion = JOptionPane.showInputDialog(null, menu, "Menú Principal", JOptionPane.QUESTION_MESSAGE);

            if (opcion == null || opcion.equals("4")) {
                salir = true;
                continue;
            }

            // Validaciones de seguridad para que el Lector no intente inyectar un "1" en la caja de texto
            if ((opcion.equals("1") || opcion.equals("2")) && !usuarioLogueado.getRole().equals("ADMIN")) {
                JOptionPane.showMessageDialog(null, "No tienes permisos para esta acción.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (opcion) {
                case "1":
                    registrarLibro(bookController);
                    break;
                case "2":
                    prestarLibro(loanController);
                    break;
                case "3":
                    verCatalogo(bookRepo);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        }
    }

    // Métodos delegados
    private static void registrarLibro(BookController controller) {
        String titulo = JOptionPane.showInputDialog("Título del libro:");
        String autor = JOptionPane.showInputDialog("Autor:");
        int copias = Integer.parseInt(JOptionPane.showInputDialog("Copias:"));
        controller.createBook(titulo, autor, copias);
        JOptionPane.showMessageDialog(null, "Libro guardado.");
    }

    private static void prestarLibro(LoanController controller) {
        int userId = Integer.parseInt(JOptionPane.showInputDialog("ID Usuario (Ej: 1):"));
        int bookId = Integer.parseInt(JOptionPane.showInputDialog("ID Libro:"));
        controller.createLoan(userId, bookId);
        JOptionPane.showMessageDialog(null, "Préstamo exitoso.");
    }

    private static void verCatalogo(BookRepositoryImpl repo) {
        List<Book> libros = repo.findAll();
        StringBuilder listado = new StringBuilder("=== CATÁLOGO ===\n");
        for (Book b : libros) {
            listado.append("ID: ").append(b.getId())
                   .append(" | ").append(b.getTitle())
                   .append(" (").append(b.getAvailableCopies()).append(" disponibles)\n");
        }
        JOptionPane.showMessageDialog(null, listado.toString());
    }
}