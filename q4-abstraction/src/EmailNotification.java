// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String addr = getRecipient();
        int atIndex = addr.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        return addr.indexOf('.', atIndex + 1) > atIndex + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("SCHEDULED [Email] to %s for %s", getRecipient(), dateTime);
    }
}
