package androidx.core.app;

/** ActivityCompat.java */
class ActivityCompat$Api21Impl {
    private ActivityCompat$Api21Impl() {}

    public static void finishAfterTransition(android.app.Activity activity) {
        activity.finishAfterTransition();
    }

    public static void postponeEnterTransition(android.app.Activity activity) {
        activity.postponeEnterTransition();
    }

    public static void setEnterSharedElementCallback(android.app.Activity activity, android.app.SharedElementCallback sharedElementCallback) {
        activity.setEnterSharedElementCallback(sharedElementCallback);
    }

    public static void setExitSharedElementCallback(android.app.Activity activity, android.app.SharedElementCallback sharedElementCallback) {
        activity.setExitSharedElementCallback(sharedElementCallback);
    }

    public static void startPostponedEnterTransition(android.app.Activity activity) {
        activity.startPostponedEnterTransition();
    }
}
