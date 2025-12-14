package repository;

import models.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class InMemoryUserRepository implements UserRepository {
    private final DataBase dataStore;

    public InMemoryUserRepository() {
        this.dataStore = DataBase.getInstance();
    }

    @Override
    public void save(User user) {
        if (!findByEmail(user.getEmail()).isPresent()) {
            dataStore.getUsers().add(user);
        }
    }

    @Override
    public Optional<User> findById(long id) {
        return dataStore.getUsers().stream()
                .filter(u -> u.getId() == id)
                .findFirst();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return dataStore.getUsers().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(dataStore.getUsers());
    }

    @Override
    public void update(User user) {
        // In memory reference, so update happens automatically if object state changes.
        // But for strictness/completeness:
        Optional<User> existing = findById(user.getId());
        if (existing.isPresent()) {
             // For in-memory, we are typically holding the reference, so we are good.
             // If we were using deep clones, we'd replace the object here.
        }
    }

    @Override
    public void delete(User user) {
        dataStore.getUsers().remove(user);
    }
}
