package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$Api30Impl {
    private NotificationManagerCompat$Api30Impl() {}

    public static android.app.NotificationChannel getNotificationChannel(android.app.NotificationManager notificationManager, String text, String text2) {
        return notificationManager.getNotificationChannel(text, text2);
    }

    public static String getParentChannelId(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }
}
