package dengandi.messagesender;

class TelegramMessenger implements Messenger {
    public void send(String message) {
        System.out.println("[Telegram] Sending: " + message);
    }
}
