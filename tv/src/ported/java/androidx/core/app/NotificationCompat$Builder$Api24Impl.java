package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$Builder$Api24Impl {
    private NotificationCompat$Builder$Api24Impl() {}

    public static android.widget.RemoteViews createBigContentView(android.app.Notification.Builder builder) {
        return builder.createHeadsUpContentView();
    }

    public static android.widget.RemoteViews createContentView(android.app.Notification.Builder builder) {
        return builder.createContentView();
    }

    public static android.widget.RemoteViews createHeadsUpContentView(android.app.Notification.Builder builder) {
        return builder.createHeadsUpContentView();
    }

    public static android.app.Notification.Builder recoverBuilder(android.content.Context context, android.app.Notification notification) {
        return android.app.Notification.Builder.recoverBuilder(context, notification);
    }
}
