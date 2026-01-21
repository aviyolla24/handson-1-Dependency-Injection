package dengandi.notifier;

public class Main {
    public static void main(String[] args) {
        UserService service1 = new UserService(new EmailNotifier());
        service1.registerUser("John");

        UserService service2 = new UserService(new SmsNotifier());
        service2.registerUser("Jane");

        UserService service3 = new UserService(new MultiNotifier());
        service3.registerUser("Bob");
    }
}
