import java.util.Arrays;
import java.util.List;
import java.util.Optional;

record User(String username, String email, String status) {}

class UserRepository {
    private final List<User> users = Arrays.asList(
            new User("alice", "a@gmail.com", "ACTIVE"),
            new User("bob", "b@yahoo.com", "INACTIVE"),
            new User("charlie", "c@gmail.com", "ACTIVE")
    );

    public Optional<User> findUserByUsername(String username) {
        return users.stream()
                .filter(u -> u.username().equalsIgnoreCase(username))
                .findFirst();
    }
}

public class Bai3 {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        String searchName = "alice";
        Optional<User> userOpt = repo.findUserByUsername(searchName);

        userOpt.ifPresentOrElse(
                user -> System.out.println("Welcome " + user.username()), // Nếu có
                () -> System.out.println("Guest login")                  // Nếu không
        );
    }
}
