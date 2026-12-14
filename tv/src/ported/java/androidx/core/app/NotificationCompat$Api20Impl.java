package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$Api20Impl {
    private NotificationCompat$Api20Impl() {}

    public static boolean getAllowFreeFormInput(android.app.RemoteInput remoteInput) {
        return remoteInput.getAllowFreeFormInput();
    }

    public static CharSequence[] getChoices(android.app.RemoteInput remoteInput) {
        return remoteInput.getChoices();
    }

    public static android.os.Bundle getExtras(android.app.Notification.Action action) {
        return action.getExtras();
    }

    public static android.os.Bundle getExtras(android.app.RemoteInput remoteInput) {
        return remoteInput.getExtras();
    }

    public static String getGroup(android.app.Notification notification) {
        return notification.getGroup();
    }

    public static CharSequence getLabel(android.app.RemoteInput remoteInput) {
        return remoteInput.getLabel();
    }

    public static android.app.RemoteInput[] getRemoteInputs(android.app.Notification.Action action) {
        return action.getRemoteInputs();
    }

    public static String getResultKey(android.app.RemoteInput remoteInput) {
        return remoteInput.getResultKey();
    }

    public static String getSortKey(android.app.Notification notification) {
        return notification.getSortKey();
    }
}
