package uberEats;

import java.util.HashMap;
import java.util.Map;

public class NotificationFactory {

    private static final Map<String, Notification> notificationMap = new HashMap<>();

    static {
        notificationMap.put("SMS", new SMSNotification());
        notificationMap.put("EMAIL", new EmailNotification());
    }

    private static final Map<String, Notification> instances = new HashMap<>();


    public static Notification getNotificationType(String type) {
        if (type == null) return null;

        Notification notification = instances.get(type.toUpperCase());

        if (notification == null) {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }

        return notification;
    }
}
