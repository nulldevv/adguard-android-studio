package androidx.core.app;

/** ActivityCompat.java */
class ActivityCompat$Api23Impl {
    private ActivityCompat$Api23Impl() {}

    public static void onSharedElementsReady(Object object) {
        android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener = (android.app.SharedElementCallback.OnSharedElementsReadyListener) object;
        onSharedElementsReadyListener.onSharedElementsReady();
    }

    public static void requestPermissions(android.app.Activity activity, String[] array, int value) {
        activity.requestPermissions(array, value);
    }

    public static boolean shouldShowRequestPermissionRationale(android.app.Activity activity, String text) {
        return activity.shouldShowRequestPermissionRationale(text);
    }
}
