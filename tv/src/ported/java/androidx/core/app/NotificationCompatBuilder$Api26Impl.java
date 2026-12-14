package androidx.core.app;

/** NotificationCompatBuilder.java */
class NotificationCompatBuilder$Api26Impl {
    private NotificationCompatBuilder$Api26Impl() {}

    public static android.app.Notification.Builder createBuilder(android.content.Context context, String text) {
        return new android.app.Notification.Builder(context, text);
    }

    public static android.app.Notification.Builder setBadgeIconType(android.app.Notification.Builder builder, int value) {
        return builder.setBadgeIconType(value);
    }

    public static android.app.Notification.Builder setColorized(android.app.Notification.Builder builder, boolean flag) {
        return builder.setColorized(flag);
    }

    public static android.app.Notification.Builder setGroupAlertBehavior(android.app.Notification.Builder builder, int value) {
        return builder.setGroupAlertBehavior(value);
    }

    public static android.app.Notification.Builder setSettingsText(android.app.Notification.Builder builder, CharSequence charSequence) {
        return builder.setSettingsText(charSequence);
    }

    public static android.app.Notification.Builder setShortcutId(android.app.Notification.Builder builder, String text) {
        return builder.setShortcutId(text);
    }

    public static android.app.Notification.Builder setTimeoutAfter(android.app.Notification.Builder builder, long value) {
        return builder.setTimeoutAfter(value);
    }
}
