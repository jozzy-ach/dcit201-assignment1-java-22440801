// Name: Acheampong Jozzy Akua | Student ID: 22440801 | Question: Q4 - Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: Invalid recipient for " + getChannel();
        }

        String preview = message.length() <= 30
                ? message
                : message.substring(0, 30) + "...";

        return getChannel() + " to " + recipient + ": " + preview
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}
