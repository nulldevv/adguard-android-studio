package androidx.core.app;

/** NotificationCompatBuilder.java */
class NotificationCompatBuilder$Api20Impl {
    private NotificationCompatBuilder$Api20Impl() {}

    public static android.app.Notification.Builder addAction(android.app.Notification.Builder builder, android.app.Notification.Action action) {
        return builder.addAction(action);
    }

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

    public static String getGroup(android.app.Notification notification) {
        return notification.getGroup();
    }

    public static android.app.Notification.Builder setGroup(android.app.Notification.Builder builder, String text) {
        return builder.setGroup(text);
    }

    public static android.app.Notification.Builder setGroupSummary(android.app.Notification.Builder builder, boolean flag) {
        return builder.setGroupSummary(flag);
    }

    public static android.app.Notification.Builder setLocalOnly(android.app.Notification.Builder builder, boolean flag) {
        return builder.setLocalOnly(flag);
    }

    public static android.app.Notification.Builder setSortKey(android.app.Notification.Builder builder, String text) {
        return builder.setSortKey(text);
    }
}
