package androidx.core.app;

/** RemoteInput.java */
class RemoteInput$Api26Impl {
    private RemoteInput$Api26Impl() {}

    public static void addDataResultToIntent(androidx.core.app.RemoteInput remoteInput, android.content.Intent intent, java.util.Map map) {
        android.app.RemoteInput remoteInput2 = androidx.core.app.RemoteInput.fromCompat(remoteInput);
        android.app.RemoteInput.addDataResultToIntent(remoteInput2, intent, map);
    }

    public static java.util.Set getAllowedDataTypes(Object object) {
        android.app.RemoteInput remoteInput = (android.app.RemoteInput) object;
        return remoteInput.getAllowedDataTypes();
    }

    public static java.util.Map getDataResultsFromIntent(android.content.Intent intent, String text) {
        return android.app.RemoteInput.getDataResultsFromIntent(intent, text);
    }

    public static android.app.RemoteInput.Builder setAllowDataType(android.app.RemoteInput.Builder builder, String text, boolean flag) {
        return builder.setAllowDataType(text, flag);
    }
}
