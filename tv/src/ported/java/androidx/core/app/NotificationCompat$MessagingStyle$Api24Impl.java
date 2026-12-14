package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$MessagingStyle$Api24Impl {
    private NotificationCompat$MessagingStyle$Api24Impl() {}

    public static android.app.Notification.MessagingStyle addMessage(android.app.Notification.MessagingStyle messagingStyle, android.app.Notification.MessagingStyle.Message message) {
        return messagingStyle.addMessage(message);
    }

    public static android.app.Notification.MessagingStyle createMessagingStyle(CharSequence charSequence) {
        return new android.app.Notification.MessagingStyle(charSequence);
    }

    public static android.app.Notification.MessagingStyle setConversationTitle(android.app.Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
        return messagingStyle.setConversationTitle(charSequence);
    }
}
