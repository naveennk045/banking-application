package service;

import models.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(String name, String password, String email, String phoneNumber, String address, models.enums.UserRole role);
    Optional<User> getUser(String email);
    List<User> getAllUsers();
    void updateUser(User user); // For general updates
    boolean deleteUser(String email);
}
