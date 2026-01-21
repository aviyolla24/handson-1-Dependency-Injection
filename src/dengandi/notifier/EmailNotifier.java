package dengandi.notifier;

class EmailNotifier implements Notifier {
    public void notify(String name) {
        System.out.println("Sending email to " + name);
    }
}
