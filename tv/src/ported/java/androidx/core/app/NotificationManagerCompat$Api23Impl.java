package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$Api23Impl {
    private NotificationManagerCompat$Api23Impl() {}

    public static java.util.List getActiveNotifications(android.app.NotificationManager notificationManager) {
        android.service.notification.StatusBarNotification[] array = notificationManager.getActiveNotifications();
        if (array != null) {
            return java.util.Arrays.asList((Object[]) array);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        return arrayList;
    }

    public static int getCurrentInterruptionFilter(android.app.NotificationManager notificationManager) {
        return notificationManager.getCurrentInterruptionFilter();
    }
}
