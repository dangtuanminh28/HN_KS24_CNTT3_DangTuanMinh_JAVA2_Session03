import java.util.ArrayList;
import java.util.List;

record User1(String username, String email, String status) {}

public class Bai1 {
    public static void main(String[] args) {
        List<User1> users = List.of(
                        new User1("alice", "a@gmail.com", "ACTIVE"),
                        new User1("bob", "b@gmail.com", "INACTIVE"),
                        new User1("charlie ", "c@gmail.com", "ACTIVE")
        );
        System.out.println("Danh sách người dùng");
        users.forEach(user -> System.out.printf("Tên: %-10s | Email: %-10s | Status: %-10s\n",
                        user.username(),
                        user.email(),
                        user.status()));
    }
}
