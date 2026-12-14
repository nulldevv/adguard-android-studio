package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$WearableExtender$Api20Impl {
    private NotificationCompat$WearableExtender$Api20Impl() {}

    public static android.app.Notification.Action.Builder addExtras(android.app.Notification.Action.Builder builder, android.os.Bundle bundle) {
        return builder.addExtras(bundle);
    }

    public static android.app.Notification.Action.Builder addRemoteInput(android.app.Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
        return builder.addRemoteInput(remoteInput);
    }

    public static android.app.Notification.Action build(android.app.Notification.Action.Builder builder) {
        return builder.build();
    }

    public static android.app.Notification.Action.Builder createBuilder(int value, CharSequence charSequence, android.app.PendingIntent pendingIntent) {
        return new android.app.Notification.Action.Builder(value, charSequence, pendingIntent);
    }

    public static androidx.core.app.NotificationCompat$Action getActionCompatFromAction(java.util.ArrayList arrayList, int value) {
        Object object = arrayList.get(value);
        android.app.Notification.Action action = (android.app.Notification.Action) object;
        return androidx.core.app.NotificationCompat.getActionCompatFromAction(action);
    }
}
