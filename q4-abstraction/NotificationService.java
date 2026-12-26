// Samuel Opoku Acheampong | 22472219 | Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notices = new ArrayList<>();

    public void add(Notification notice) {
        notices.add(notice);
    }

    public double sendAll() {
        double total = 0;
        for (Notification notice : notices) {
            System.out.println(notice.send());
            if (notice.isValidRecipient()) {
                total += notice.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notice : notices) {
            if (notice.isValidRecipient() && notice instanceof Schedulable item) {
                System.out.println(item.schedule(dateTime));
            }
        }
    }
}
