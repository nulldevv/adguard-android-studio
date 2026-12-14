package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$Api24Impl {
    private NotificationManagerCompat$Api24Impl() {}

    public static boolean areNotificationsEnabled(android.app.NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static int getImportance(android.app.NotificationManager notificationManager) {
        return notificationManager.getImportance();
    }
}
