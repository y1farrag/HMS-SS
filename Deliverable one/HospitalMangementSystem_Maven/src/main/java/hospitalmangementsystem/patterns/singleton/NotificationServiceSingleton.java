package hospitalmangementsystem.patterns.singleton;

import hospitalmangementsystem.external.NotificationService;
import hospitalmangementsystem.external.SimpleNotificationService;

import java.util.List;

public final class NotificationServiceSingleton implements NotificationService {
    private static volatile NotificationServiceSingleton instance;

    private final NotificationService delegate;

    private NotificationServiceSingleton() {
        this.delegate = new SimpleNotificationService();
    }

    public static NotificationServiceSingleton getInstance() {
        if (instance == null) {
            synchronized (NotificationServiceSingleton.class) {
                if (instance == null) {
                    instance = new NotificationServiceSingleton();
                }
            }
        }
        return instance;
    }

    @Override
    public void sendConfirmation(String appointmentDetails) {
        delegate.sendConfirmation(appointmentDetails);
    }

    @Override
    public void sendReminderMessages(List<String> appointments) {
        delegate.sendReminderMessages(appointments);
    }

    @Override
    public void sendCancellation(String details) {
        delegate.sendCancellation(details);
    }
}
