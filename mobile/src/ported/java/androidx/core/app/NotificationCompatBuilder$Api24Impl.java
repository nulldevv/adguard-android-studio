package androidx.core.app;

/** NotificationCompatBuilder.java */
class NotificationCompatBuilder$Api24Impl {
    private NotificationCompatBuilder$Api24Impl() {}

    public static android.app.Notification.Action.Builder setAllowGeneratedReplies(android.app.Notification.Action.Builder builder, boolean flag) {
        return builder.setAllowGeneratedReplies(flag);
    }

    public static android.app.Notification.Builder setCustomBigContentView(android.app.Notification.Builder builder, android.widget.RemoteViews remoteViews) {
        return builder.setCustomBigContentView(remoteViews);
    }

    public static android.app.Notification.Builder setCustomContentView(android.app.Notification.Builder builder, android.widget.RemoteViews remoteViews) {
        return builder.setCustomContentView(remoteViews);
    }

    public static android.app.Notification.Builder setCustomHeadsUpContentView(android.app.Notification.Builder builder, android.widget.RemoteViews remoteViews) {
        return builder.setCustomHeadsUpContentView(remoteViews);
    }

    public static android.app.Notification.Builder setRemoteInputHistory(android.app.Notification.Builder builder, CharSequence[] array) {
        return builder.setRemoteInputHistory(array);
    }
}
