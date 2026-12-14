package androidx.core.app;

/** RemoteInput.java */
class RemoteInput$Api29Impl {
    private RemoteInput$Api29Impl() {}

    public static int getEditChoicesBeforeSending(Object object) {
        android.app.RemoteInput remoteInput = (android.app.RemoteInput) object;
        return remoteInput.getEditChoicesBeforeSending();
    }

    public static android.app.RemoteInput.Builder setEditChoicesBeforeSending(android.app.RemoteInput.Builder builder, int value) {
        return builder.setEditChoicesBeforeSending(value);
    }
}
