package app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void deleteAll() {
        users = new ArrayList<>();
    }

    public Optional<User> findUserById(Integer id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public List<User> findAllUsers() {
        if (users == null || users.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(users);
    }
}