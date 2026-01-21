package dengandi.messagesender;

class WhatsAppMessenger implements Messenger {
    public void send(String message) {
        System.out.println("[WhatsApp] Sending: " + message);
    }
}
