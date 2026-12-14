package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$Api26Impl {
    private NotificationCompat$Api26Impl() {}

    public static int getBadgeIconType(android.app.Notification notification) {
        return notification.getBadgeIconType();
    }

    public static String getChannelId(android.app.Notification notification) {
        return notification.getChannelId();
    }

    public static int getGroupAlertBehavior(android.app.Notification notification) {
        return notification.getGroupAlertBehavior();
    }

    public static CharSequence getSettingsText(android.app.Notification notification) {
        return notification.getSettingsText();
    }

    public static String getShortcutId(android.app.Notification notification) {
        return notification.getShortcutId();
    }

    public static long getTimeoutAfter(android.app.Notification notification) {
        return notification.getTimeoutAfter();
    }
}
