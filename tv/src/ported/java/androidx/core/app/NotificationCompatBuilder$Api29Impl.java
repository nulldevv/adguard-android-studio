package androidx.core.app;

/** NotificationCompatBuilder.java */
class NotificationCompatBuilder$Api29Impl {
    private NotificationCompatBuilder$Api29Impl() {}

    public static android.app.Notification.Builder setAllowSystemGeneratedContextualActions(android.app.Notification.Builder builder, boolean flag) {
        return builder.setAllowSystemGeneratedContextualActions(flag);
    }

    public static android.app.Notification.Builder setBubbleMetadata(android.app.Notification.Builder builder, android.app.Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    public static android.app.Notification.Action.Builder setContextual(android.app.Notification.Action.Builder builder, boolean flag) {
        return builder.setContextual(flag);
    }

    public static android.app.Notification.Builder setLocusId(android.app.Notification.Builder builder, Object object) {
        android.content.LocusId locusId = (android.content.LocusId) object;
        return builder.setLocusId(locusId);
    }
}
