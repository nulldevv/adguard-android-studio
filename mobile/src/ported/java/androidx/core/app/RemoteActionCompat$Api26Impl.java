package androidx.core.app;

/** RemoteActionCompat.java */
class RemoteActionCompat$Api26Impl {
    private RemoteActionCompat$Api26Impl() {}

    public static android.app.RemoteAction createRemoteAction(android.graphics.drawable.Icon icon, CharSequence charSequence, CharSequence charSequence2, android.app.PendingIntent pendingIntent) {
        return new android.app.RemoteAction(icon, charSequence, charSequence2, pendingIntent);
    }

    public static android.app.PendingIntent getActionIntent(android.app.RemoteAction remoteAction) {
        return remoteAction.getActionIntent();
    }

    public static CharSequence getContentDescription(android.app.RemoteAction remoteAction) {
        return remoteAction.getContentDescription();
    }

    public static android.graphics.drawable.Icon getIcon(android.app.RemoteAction remoteAction) {
        return remoteAction.getIcon();
    }

    public static CharSequence getTitle(android.app.RemoteAction remoteAction) {
        return remoteAction.getTitle();
    }

    public static boolean isEnabled(android.app.RemoteAction remoteAction) {
        return remoteAction.isEnabled();
    }

    public static void setEnabled(android.app.RemoteAction remoteAction, boolean flag) {
        remoteAction.setEnabled(flag);
    }
}
