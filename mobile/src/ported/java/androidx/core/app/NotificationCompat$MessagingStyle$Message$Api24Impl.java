package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$MessagingStyle$Message$Api24Impl {
    private NotificationCompat$MessagingStyle$Message$Api24Impl() {}

    public static android.app.Notification.MessagingStyle.Message createMessage(CharSequence charSequence, long value, CharSequence charSequence2) {
        return new android.app.Notification.MessagingStyle.Message(charSequence, value, charSequence2);
    }

    public static android.app.Notification.MessagingStyle.Message setData(android.app.Notification.MessagingStyle.Message message, String text, android.net.Uri uri) {
        return message.setData(text, uri);
    }
}
