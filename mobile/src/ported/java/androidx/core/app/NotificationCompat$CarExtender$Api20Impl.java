package androidx.core.app;

/** NotificationCompat.java */
class NotificationCompat$CarExtender$Api20Impl {
    private NotificationCompat$CarExtender$Api20Impl() {}

    public static android.app.RemoteInput.Builder addExtras(android.app.RemoteInput.Builder builder, android.os.Bundle bundle) {
        return builder.addExtras(bundle);
    }

    public static android.app.RemoteInput build(android.app.RemoteInput.Builder builder) {
        return builder.build();
    }

    public static android.os.Parcelable castToParcelable(android.app.RemoteInput remoteInput) {
        return remoteInput;
    }

    public static android.app.RemoteInput.Builder createBuilder(String text) {
        return new android.app.RemoteInput.Builder(text);
    }

    public static boolean getAllowFreeFormInput(android.app.RemoteInput remoteInput) {
        return remoteInput.getAllowFreeFormInput();
    }

    public static CharSequence[] getChoices(android.app.RemoteInput remoteInput) {
        return remoteInput.getChoices();
    }

    public static android.os.Bundle getExtras(android.app.RemoteInput remoteInput) {
        return remoteInput.getExtras();
    }

    public static CharSequence getLabel(android.app.RemoteInput remoteInput) {
        return remoteInput.getLabel();
    }

    public static String getResultKey(android.app.RemoteInput remoteInput) {
        return remoteInput.getResultKey();
    }

    public static android.app.RemoteInput.Builder setAllowFreeFormInput(android.app.RemoteInput.Builder builder, boolean flag) {
        return builder.setAllowFreeFormInput(flag);
    }

    public static android.app.RemoteInput.Builder setChoices(android.app.RemoteInput.Builder builder, CharSequence[] array) {
        return builder.setChoices(array);
    }

    public static android.app.RemoteInput.Builder setLabel(android.app.RemoteInput.Builder builder, CharSequence charSequence) {
        return builder.setLabel(charSequence);
    }
}
