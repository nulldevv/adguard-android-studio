package androidx.core.app;

/** NotificationCompatBuilder.java */
class NotificationCompatBuilder$Api21Impl {
    private NotificationCompatBuilder$Api21Impl() {}

    public static android.app.Notification.Builder addPerson(android.app.Notification.Builder builder, String text) {
        return builder.addPerson(text);
    }

    public static android.app.Notification.Builder setCategory(android.app.Notification.Builder builder, String text) {
        return builder.setCategory(text);
    }

    public static android.app.Notification.Builder setColor(android.app.Notification.Builder builder, int value) {
        return builder.setColor(value);
    }

    public static android.app.Notification.Builder setPublicVersion(android.app.Notification.Builder builder, android.app.Notification notification) {
        return builder.setPublicVersion(notification);
    }

    public static android.app.Notification.Builder setSound(android.app.Notification.Builder builder, android.net.Uri uri, Object object) {
        android.media.AudioAttributes audioAttributes = (android.media.AudioAttributes) object;
        return builder.setSound(uri, audioAttributes);
    }

    public static android.app.Notification.Builder setVisibility(android.app.Notification.Builder builder, int value) {
        return builder.setVisibility(value);
    }
}
