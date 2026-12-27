
public class NotificationTest {

    public static void main(String[] args) {

            NotificationService service = new NotificationService();

            Notification email = new EmailNotification(
                    "student@gmail.com",
                    "Your assignment has been successfully submitted."
            );

            Notification sms = new SmsNotification(
                    "0241234567",
                    "Your account has been credited. Thank you for banking with us."
            );

            Notification push = new PushNotification(
                    "tok_123456789",
                    "You have received a new notification."
            );

            Notification invalid = new SmsNotification(
                    "12345",
                    "This is an invalid recipient."
            );

            service.add(email);
            service.add(sms);
            service.add(push);
            service.add(invalid);

            double totalCost = service.sendAll();

            System.out.println("\nTotal notification cost: GHS " + totalCost);

            service.scheduleAll("2026-12-28 10:00");
        }

    }

