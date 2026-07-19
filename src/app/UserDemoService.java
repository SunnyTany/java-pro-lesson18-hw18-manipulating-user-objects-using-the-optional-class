package app;

import java.util.List;
import java.util.Optional;

public class UserDemoService {
    private final UserRepository repository;

    public UserDemoService(UserRepository repository) {
        this.repository = repository;
    }

    // Демонстрація пошуку за ID
    public void demonstrateFindById(Integer id) {
        Optional<User> userOpt = repository.findUserById(id);
        userOpt.ifPresentOrElse(
                user -> System.out.printf("User found: %s%n", user),
                () -> System.out.printf("User with ID %d not found!%n", id)
        );
    }

    // Демонстрація пошуку за Email
    public void demonstrateFindByEmail(String email) {
        Optional<User> userOpt = repository.findUserByEmail(email);
        userOpt.ifPresentOrElse(
                user -> System.out.printf("User found: %s%n", user),
                () -> System.out.printf("User with email '%s' not found!%n", email)
        );
    }

    // Демонстрація отримання всіх користувачів
    public void demonstrateFindAll() {
        List<User> users = repository.findAllUsers();
        if (!users.isEmpty()) {
            System.out.printf("List is present. Total users in list: %d%n", users.size());
        } else {
            System.out.printf("User list is empty!%n");
        }
    }
}