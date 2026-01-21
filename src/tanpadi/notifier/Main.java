package tanpadi.notifier;
public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.registerUser("John");
        userService.registerUser("Alice");
        userService.registerUser("Bob");
    }
}
