// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 4: Abstraction (Student Notification Service) - SmsNotification class

public class SmsNotification extends Notification implements Schedulable {

    private static final double COST_PER_PART = 0.05;
    private static final int PART_LENGTH = 160;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phone = getRecipient();
        return phone != null && phone.length() == 10 && phone.charAt(0) == '0' && isDigits(phone);
    }

    @Override
    public double getCost() {
        // Every 160 characters, or part of 160, costs GHS 0.05.
        // An empty message still counts as one part.
        int length = getMessage().length();
        int parts = Math.max(1, (length + PART_LENGTH - 1) / PART_LENGTH);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}