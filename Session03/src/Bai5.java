import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

record User5(String username, String email, String status) {}

public class Bai5 {
    public static void main(String[] args) {
        List<User5> users = List.of(
                new User5("alexander", "alex@gmail.com", "ACTIVE"),
                new User5("bob", "bob@gmail.com", "INACTIVE"),
                new User5("charlotte", "char@gmail.com", "ACTIVE"),
                new User5("benjamin", "ben@gmail.com", "ACTIVE"),
                new User5("alice", "alice@gmail.com", "INACTIVE"),
                new User5("maximilian", "max@gmail.com", "INACTIVE")
        );

        System.out.println("Danh sách người dùng có username dài nhất.");

        users.stream()
                .sorted(Comparator.comparingInt((User5 u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(u -> System.out.println(u.username()));
    }
}