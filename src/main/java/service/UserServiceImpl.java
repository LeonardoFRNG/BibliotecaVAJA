package service;

import exception.UnauthorizedException;
import model.User;
import repository.UserRepositoryImpl;
import java.util.Optional;

public class UserServiceImpl {

    private final UserRepositoryImpl userRepository;

    public UserServiceImpl(UserRepositoryImpl userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) {
        Optional<User> optUser = userRepository.findByUsername(username);

        // 1. Validar si existe
        if (optUser.isEmpty()) {
            throw new UnauthorizedException("Usuario no encontrado.");
        }

        User user = optUser.get();

        // 2. Validar contraseña
        if (!user.getPassword().equals(password)) {
            throw new UnauthorizedException("Contraseña incorrecta.");
        }

        // 3. Validar si está activo
        if (!user.isActive()) {
            throw new UnauthorizedException("El usuario está desactivado.");
        }

        return user; // Retorna el usuario completo con su rol
    }
}