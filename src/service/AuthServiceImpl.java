package service;

import models.User;
import repository.UserRepository;
import repository.InMemoryUserRepository;

import java.util.Optional;

public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private User currentUser;

    public AuthServiceImpl() {
        this.userRepository = new InMemoryUserRepository();
    }

    @Override
    public Optional<User> login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(password)) {
                this.currentUser = user;
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    @Override
    public void logout() {
        this.currentUser = null;
    }

    public Optional<User> getCurrentUser() {
        return Optional.ofNullable(currentUser);
    }
}
