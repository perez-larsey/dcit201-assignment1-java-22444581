// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 4: Abstraction (Student Notification Service) - EmailNotification class

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String address, String message) {
        super(address, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        // Must contain an @, and a . somewhere after the @
        int at = address.indexOf('@');
        return at >= 0 && address.indexOf('.', at) > at;
    }

    @Override
    public double getCost() {
        return 0.0;  // email is free
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}