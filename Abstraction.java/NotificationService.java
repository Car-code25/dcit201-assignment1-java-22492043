import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    // 1. add()
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // 2. sendAll()
    public double sendAll() {

        double totalCost = 0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.IsValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // 3. scheduleAll()
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.IsValidRecipient() && notification instanceof Schedulable) {

                Schedulable schedulable = (Schedulable) notification;

                schedulable.schedule(dateTime);
            }
        }
    }

}