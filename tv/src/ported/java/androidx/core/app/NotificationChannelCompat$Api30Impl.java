package androidx.core.app;

/** NotificationChannelCompat.java */
class NotificationChannelCompat$Api30Impl {
    private NotificationChannelCompat$Api30Impl() {}

    public static String getConversationId(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getConversationId();
    }

    public static String getParentChannelId(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.getParentChannelId();
    }

    public static boolean isImportantConversation(android.app.NotificationChannel notificationChannel) {
        return notificationChannel.isImportantConversation();
    }

    public static void setConversationId(android.app.NotificationChannel notificationChannel, String text, String text2) {
        notificationChannel.setConversationId(text, text2);
    }
}
