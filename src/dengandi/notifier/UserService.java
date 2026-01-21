package dengandi.notifier;

class UserService {
    private Notifier notifier;

    public UserService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void registerUser(String name) {
        System.out.println("User registered: " + name);
        notifier.notify(name);
    }
}
