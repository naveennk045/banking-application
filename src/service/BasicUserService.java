package service;

import models.User;
import models.enums.UserRole;
import repository.UserRepository;
import repository.InMemoryUserRepository;

import java.util.List;
import java.util.Optional;

public class BasicUserService implements UserService {

    private final UserRepository userRepository;

    public BasicUserService() {
        this.userRepository = new InMemoryUserRepository();
    }

    @Override
    public User createUser(String name, String password, String email, String phoneNumber, String address, UserRole role) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("User with email " + email + " already exists.");
        }
        User newUser = new User(name, password, role, email, phoneNumber, address);
        userRepository.save(newUser);
        return newUser;
    }

    @Override
    public Optional<User> getUser(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void updateUser(User user) {
        userRepository.update(user);
    }

    @Override
    public boolean deleteUser(String email) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent()) {
            userRepository.delete(user.get());
            return true;
        }
        return false;
    }
}
