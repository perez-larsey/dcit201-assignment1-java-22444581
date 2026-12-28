// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 4: Abstraction (Student Notification Service) - Notification class

import java.util.Locale;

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

    // Each channel must provide its own name, recipient rule and cost
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // The same steps for every channel, so it is final
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED | " + getChannel() + " | invalid recipient: " + recipient;
        }
        return getChannel() + " | " + recipient + " | " + preview() + " | GHS "
                + String.format(Locale.US, "%.2f", getCost());
    }

    // The first 30 characters, followed by ... if the message is longer
    private String preview() {
        if (message.length() > 30) {
            return message.substring(0, 30) + "...";
        }
        return message;
    }

    // Helper for subclasses that need to check that text contains only digits
    protected static boolean isDigits(String text) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}