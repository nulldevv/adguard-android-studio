package androidx.core.app;

/** NotificationManagerCompat.java */
public class NotificationManagerCompat$NotificationWithIdAndTag {
    final int mId;
    android.app.Notification mNotification;
    final String mTag;

    public NotificationManagerCompat$NotificationWithIdAndTag(int value, android.app.Notification notification) {
        this((String) null, value, notification);
    }

    public NotificationManagerCompat$NotificationWithIdAndTag(String text, int value, android.app.Notification notification) {
        this.mTag = text;
        this.mId = value;
        this.mNotification = notification;
    }
}
