import java.util.ArrayList;
import java.util.List;

record User2(String username, String email, String status) {}

public class Bai2 {
    public static void main(String[] args) {
        List<User2> users = List.of(
                        new User2("alice", "a@gmail.com", "ACTIVE"),
                        new User2("bob", "bob@yahoo.com", "INACTIVE"),
                        new User2("charlie ", "c@gmail.com", "ACTIVE")
        );

        users.stream().
                filter(user -> user.email().endsWith("@gmail.com"))
                .map(User2::username)
                .forEach(System.out::println);
    }
}