package androidx.core.app;

/** NotificationCompatBuilder.java */
class NotificationCompatBuilder$Api23Impl {
    private NotificationCompatBuilder$Api23Impl() {}

    public static android.app.Notification.Action.Builder createBuilder(android.graphics.drawable.Icon icon, CharSequence charSequence, android.app.PendingIntent pendingIntent) {
        return new android.app.Notification.Action.Builder(icon, charSequence, pendingIntent);
    }

    public static android.app.Notification.Builder setLargeIcon(android.app.Notification.Builder builder, android.graphics.drawable.Icon icon) {
        return builder.setLargeIcon(icon);
    }

    public static android.app.Notification.Builder setSmallIcon(android.app.Notification.Builder builder, Object object) {
        android.graphics.drawable.Icon icon = (android.graphics.drawable.Icon) object;
        return builder.setSmallIcon(icon);
    }
}
