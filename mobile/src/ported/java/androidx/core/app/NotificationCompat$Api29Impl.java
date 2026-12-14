package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$Api29Impl {
    private NotificationCompat$Api29Impl() {}

    public static boolean getAllowSystemGeneratedContextualActions(android.app.Notification notification) {
        return notification.getAllowSystemGeneratedContextualActions();
    }

    public static android.app.Notification.BubbleMetadata getBubbleMetadata(android.app.Notification notification) {
        return notification.getBubbleMetadata();
    }

    public static int getEditChoicesBeforeSending(android.app.RemoteInput remoteInput) {
        return remoteInput.getEditChoicesBeforeSending();
    }

    public static android.content.LocusId getLocusId(android.app.Notification notification) {
        return notification.getLocusId();
    }

    public static boolean isContextual(android.app.Notification.Action action) {
        return action.isContextual();
    }
}
