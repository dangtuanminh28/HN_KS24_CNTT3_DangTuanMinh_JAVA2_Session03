package Btth;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

class Tier {
    protected String name;
    public Tier(String name) { this.name = name; }
    @Override public String toString() { return name; }
}
class Gold extends Tier { public Gold() { super("Gold"); } }
class Silver extends Tier { public Silver() { super("Silver"); } }
class Bronze extends Tier { public Bronze() { super("Bronze"); } }

class User {
    private String id;
    private String email;
    private String password;
    private boolean verified;
    private LocalDate createdAt;

    public User(String id, String email, String password, boolean verified, LocalDate createdAt) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.verified = verified;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public boolean isVerified() { return verified; }
    public LocalDate getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "User{id='" + id + "', email='" + email + "', verified=" + verified + "}";
    }
}

record PublicUser(String id, String email, Tier tier) {}


class UserService {
    public List<User> getVerifiedUsers(List<User> users) {
        return users.stream()
                .filter(User::isVerified) // Method Reference
                .collect(Collectors.toList());
    }

    public Tier classifyTier(long months) {
        if (months > 24) {
            return new Gold();
        } else if (months > 12) {
            return new Silver();
        } else {
            return new Bronze();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        LocalDate now = LocalDate.now();

        List<User> users = List.of(
                new User("001", "alice@gmail.com", "123", true, now.minusMonths(30)),
                new User("002", "bob@yahoo.com", "456", false, now.minusMonths(15)),
                new User("003", "charlie@gmail.com", "789", true, now.minusMonths(5)),
                new User("004", "dan@gmail.com", "abc", true, now.minusMonths(13)),
                new User("005", "eve@outlook.com", "xyz", false, now.minusMonths(2))
        );

        // Lọc người dùng đã xác thực
        List<User> verifiedUsers = service.getVerifiedUsers(users);

        // Chuyển đổi sang List<PublicUser>
        List<PublicUser> publicUsers = verifiedUsers.stream()
                .map(u -> {
                    long months = Period.between(u.getCreatedAt(), now).toTotalMonths();
                    Tier tier = service.classifyTier(months);
                    return new PublicUser(u.getId(), u.getEmail(), tier);
                })
                .collect(Collectors.toList());

        // In ra kết quả
        System.out.println("""
        =========================================
        |        BÁO CÁO NGƯỜI DÙNG CÔNG KHAI   |
        =========================================
        | ID   | Email                | Hạng    |
        -----------------------------------------""");

        publicUsers.forEach(pu ->
                System.out.printf("| %-4s | %-20s | %-7s |%n",
                        pu.id(), pu.email(), pu.tier())
        );

        System.out.println("=========================================");
    }
}
