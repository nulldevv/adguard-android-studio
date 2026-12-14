package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$CallStyle$Api20Impl {
    private NotificationCompat$CallStyle$Api20Impl() {}

    public static android.app.Notification.Action.Builder addExtras(android.app.Notification.Action.Builder builder, android.os.Bundle bundle) {
        return builder.addExtras(bundle);
    }

    public static android.app.Notification.Action.Builder addRemoteInput(android.app.Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
        return builder.addRemoteInput(remoteInput);
    }

    public static android.app.Notification.Action build(android.app.Notification.Action.Builder builder) {
        return builder.build();
    }

    public static android.app.Notification.Action.Builder createActionBuilder(int value, CharSequence charSequence, android.app.PendingIntent pendingIntent) {
        return new android.app.Notification.Action.Builder(value, charSequence, pendingIntent);
    }
}
