package androidx.core.app;

/** NotificationManagerCompat.java */
class NotificationManagerCompat$Api26Impl {
    private NotificationManagerCompat$Api26Impl() {}

    public static void createNotificationChannel(android.app.NotificationManager notificationManager, android.app.NotificationChannel notificationChannel) {
        notificationManager.createNotificationChannel(notificationChannel);
    }

    public static void createNotificationChannelGroup(android.app.NotificationManager notificationManager, android.app.NotificationChannelGroup notificationChannelGroup) {
        notificationManager.createNotificationChannelGroup(notificationChannelGroup);
    }

    public static void createNotificationChannelGroups(android.app.NotificationManager notificationManager, java.util.List list) {
        notificationManager.createNotificationChannelGroups(list);
    }

    public static void createNotificationChannels(android.app.NotificationManager notificationManager, java.util.List list) {
        notificationManager.createNotificationChannels(list);
    }

    public static void deleteNotificationChannel(android.app.NotificationManager notificationManager, String text) {
        notificationManager.deleteNotificationChannel(text);
    }

    public static void deleteNotificationChannelGroup(android.app.NotificationManager notificationManager, String text) {
        notificationManager.deleteNotificationChannelGroup(text);
    }

    public static String getId(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getId();
    }

    public static String getId(android.app.NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getId();
    }

    public static android.app.NotificationChannel getNotificationChannel(android.app.NotificationManager notificationManager, String text) {
        return notificationManager.getNotificationChannel(text);
    }

    public static java.util.List getNotificationChannelGroups(android.app.NotificationManager notificationManager) {
        return notificationManager.getNotificationChannelGroups();
    }

    public static java.util.List getNotificationChannels(android.app.NotificationManager notificationManager) {
        return notificationManager.getNotificationChannels();
    }
}
