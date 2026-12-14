package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$MessagingStyle$Api28Impl {
    private NotificationCompat$MessagingStyle$Api28Impl() {}

    public static android.app.Notification.MessagingStyle createMessagingStyle(android.app.Person person) {
        return new android.app.Notification.MessagingStyle(person);
    }

    public static android.app.Notification.MessagingStyle setGroupConversation(android.app.Notification.MessagingStyle messagingStyle, boolean flag) {
        return messagingStyle.setGroupConversation(flag);
    }
}
