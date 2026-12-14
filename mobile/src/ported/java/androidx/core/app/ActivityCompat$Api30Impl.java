package androidx.core.app;

/** ActivityCompat.java */
class ActivityCompat$Api30Impl {
    private ActivityCompat$Api30Impl() {}

    public static android.view.Display getDisplay(android.content.ContextWrapper contextWrapper) {
        return contextWrapper.getDisplay();
    }

    public static void setLocusContext(android.app.Activity activity, androidx.core.content.LocusIdCompat locusIdCompat, android.os.Bundle bundle) {
        if (locusIdCompat != null) {
            android.content.LocusId locusId = locusIdCompat.toLocusId();
            activity.setLocusContext(locusId, bundle);
            return;
        }
        activity.setLocusContext((android.content.LocusId) null, bundle);
    }
}
