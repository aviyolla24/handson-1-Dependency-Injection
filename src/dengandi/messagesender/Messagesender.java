package dengandi.messagesender;

class MessageSender {
    private Messenger messenger; // Tidak create sendiri!

    // Terima dari luar via constructor
    public MessageSender(Messenger messenger) {
        this.messenger = messenger;
    }

    public void sendMessage(String message) {
        messenger.send(message); // Pakai yang dikasih
    }
}
