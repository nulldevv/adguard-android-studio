package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$CallStyle$Api23Impl {
    private NotificationCompat$CallStyle$Api23Impl() {}

    public static android.os.Parcelable castToParcelable(android.graphics.drawable.Icon icon) {
        return icon;
    }

    public static android.app.Notification.Action.Builder createActionBuilder(android.graphics.drawable.Icon icon, CharSequence charSequence, android.app.PendingIntent pendingIntent) {
        return new android.app.Notification.Action.Builder(icon, charSequence, pendingIntent);
    }

    public static void setLargeIcon(android.app.Notification.Builder builder, android.graphics.drawable.Icon icon) {
        builder.setLargeIcon(icon);
    }
}
