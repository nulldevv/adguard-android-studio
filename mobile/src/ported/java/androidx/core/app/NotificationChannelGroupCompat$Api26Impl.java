package androidx.core.app;

/** NotificationChannelGroupCompat.java */
class NotificationChannelGroupCompat$Api26Impl {
    private NotificationChannelGroupCompat$Api26Impl() {}

    public static android.app.NotificationChannelGroup createNotificationChannelGroup(String text, CharSequence charSequence) {
        return new android.app.NotificationChannelGroup(text, charSequence);
    }

    public static java.util.List getChannels(android.app.NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getChannels();
    }

    public static String getGroup(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getGroup();
    }

    public static String getId(android.app.NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getId();
    }

    public static CharSequence getName(android.app.NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getName();
    }
}
