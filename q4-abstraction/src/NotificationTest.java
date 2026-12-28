// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsMessage = "Exam timetable update: " + "A".repeat(165);

        service.add(new SmsNotification("0244123456", "Registration closes Friday."));
        service.add(new SmsNotification("0559876543", longSmsMessage));
        service.add(new SmsNotification("12345", "Invalid SMS recipient test."));
        service.add(new EmailNotification("student@ug.edu.gh", "Welcome to Semester 2 orientation."));
        service.add(new EmailNotification("broken-email", "Invalid email test."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New grade posted in portal."));
        service.add(new PushNotification("tok_short", "Invalid push token."));

        System.out.println("=== Sending Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (Valid Notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-30 08:30");

        // Uncomment to verify compiler error for README:
        // Notification raw = new Notification("test", "hello");
    }
}
