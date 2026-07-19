package app;

public class Main {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository();
        repository.addUser(new User(1, "Alex", "alex@mail.com"));
        repository.addUser(new User(2, "Maria", "maria@mail.com"));
        repository.addUser(new User(3, "Ivan", "ivan@mail.com"));

        UserDemoService demoService = new UserDemoService(repository);

        System.out.println("--- OPTIONAL SCENARIOS DEMONSTRATION ---");

        System.out.printf("%n[Scenario A: Find by ID]%n");
        demoService.demonstrateFindById(2);
        demoService.demonstrateFindById(99);

        System.out.printf("%n[Scenario B: Find by Email]%n");
        demoService.demonstrateFindByEmail("alex@mail.com");
        demoService.demonstrateFindByEmail("unknown@mail.com");

        System.out.printf("%n[Scenario C: Get all users]%n");
        demoService.demonstrateFindAll();

        System.out.printf("%n[Testing an empty repository]%n");
        repository.deleteAll();
        demoService.demonstrateFindAll();
    }
}