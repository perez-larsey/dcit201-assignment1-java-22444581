// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 4: Abstraction (Student Notification Service) - NotificationService class

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    // Holds any kind of Notification, so the service doesn't care which channel it is
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Prints the result for every notification and returns the cost of the valid ones
    public double sendAll() {
        double total = 0.0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    // Schedules only the valid notifications that can be scheduled
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n instanceof Schedulable s && n.isValidRecipient()) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}