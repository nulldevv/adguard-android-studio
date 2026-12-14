package androidx.core.app;

/** NotificationChannelGroupCompat.java */
class NotificationChannelGroupCompat$Api28Impl {
    private NotificationChannelGroupCompat$Api28Impl() {}

    public static String getDescription(android.app.NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getDescription();
    }

    public static boolean isBlocked(android.app.NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.isBlocked();
    }

    public static void setDescription(android.app.NotificationChannelGroup notificationChannelGroup, String text) {
        notificationChannelGroup.setDescription(text);
    }
}
