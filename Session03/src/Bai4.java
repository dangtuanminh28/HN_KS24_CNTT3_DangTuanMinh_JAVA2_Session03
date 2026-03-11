import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

record User4(String username, String email, String status) {}
// Bỏ trùng lặp
public class Bai4 {
    public static void main(String[] args) {
        List<User4> users = List.of(
                new User4("alice", "alice@gmail.com", "ACTIVE"),
                new User4("bob", "bob@yahoo.com", "INACTIVE"),
                new User4("alice", "alice.new@gmail.com", "ACTIVE"), // Trùng username
                new User4("charlie", "c@gmail.com", "ACTIVE"),
                new User4("bob", "bob.work@yahoo.com", "ACTIVE")    // Trùng username
        );

        System.out.println("Danh sách người dùng");
        Collection<User4> distinctUsersMap = users.stream()
                .collect(Collectors.toMap(
                        User4::username,
                        user -> user,
                        (existing, replacement) -> existing
                ))
                .values();

        distinctUsersMap.forEach(System.out::println);
    }
}
