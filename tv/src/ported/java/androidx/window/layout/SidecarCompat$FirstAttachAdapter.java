package androidx.window.layout;

/** SidecarCompat.kt */
final class SidecarCompat$FirstAttachAdapter implements android.view.View.OnAttachStateChangeListener {
    private final java.lang.ref.WeakReference activityWeakReference;
    private final androidx.window.layout.SidecarCompat sidecarCompat;

    public SidecarCompat$FirstAttachAdapter(androidx.window.layout.SidecarCompat sidecarCompat, android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) sidecarCompat, "sidecarCompat");
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        this.sidecarCompat = sidecarCompat;
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) activity);
        this.activityWeakReference = weakReference;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        java.lang.ref.WeakReference weakReference = this.activityWeakReference;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.app.Activity activity = (android.app.Activity) object;
        androidx.window.layout.SidecarCompat$Companion companion = androidx.window.layout.SidecarCompat.Companion;
        android.os.IBinder iBinder = companion.getActivityWindowToken$window_release(activity);
        if (activity != null) {
            if (iBinder != null) {
                androidx.window.layout.SidecarCompat sidecarCompat2 = this.sidecarCompat;
                sidecarCompat2.register(iBinder, activity);
                return;
            }
            return;
        }
    }

    public void onViewDetachedFromWindow(android.view.View view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
    }
}
