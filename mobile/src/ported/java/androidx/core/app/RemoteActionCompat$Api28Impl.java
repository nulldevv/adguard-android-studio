package androidx.core.app;

/** RemoteActionCompat.java */
class RemoteActionCompat$Api28Impl {
    private RemoteActionCompat$Api28Impl() {}

    public static void setShouldShowIcon(android.app.RemoteAction remoteAction, boolean flag) {
        remoteAction.setShouldShowIcon(flag);
    }

    public static boolean shouldShowIcon(android.app.RemoteAction remoteAction) {
        return remoteAction.shouldShowIcon();
    }
}
