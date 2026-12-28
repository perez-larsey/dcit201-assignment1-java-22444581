// Name: Tsakele-Larsey Perez Nii Nai
// Student ID: 22444581
// Question 4: Abstraction (Student Notification Service) - test program

import java.util.Locale;

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        SmsNotification sms = new SmsNotification("0551234567",
                "Your exam timetable is ready. Check the student portal for details.");

        // 200 characters, so it costs two parts (GHS 0.10)
        String longText = "Reminder: fee payment closes on Friday. ".repeat(5);
        SmsNotification longSms = new SmsNotification("0548904499", longText);

        // Invalid: does not start with 0
        SmsNotification badSms = new SmsNotification("029888902", "This number is not valid.");

        EmailNotification email = new EmailNotification("student@ug.edu.gh", "Your results are now out.");
        PushNotification push = new PushNotification("tok_abc123456789", "Library books are due tomorrow.");

        service.add(sms);
        service.add(longSms);
        service.add(badSms);
        service.add(email);
        service.add(push);

        System.out.println("=== Send all ===");
        double total = service.sendAll();
        System.out.printf(Locale.US, "Total cost of valid notifications: GHS %.2f%n", total);

        System.out.println();
        System.out.println("=== Schedule all ===");
        service.scheduleAll("2027-01-05 09:00");
    }
}