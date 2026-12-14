package androidx.core.app;

/** R8$$SyntheticClass */
public final class a implements androidx.core.app.SharedElementCallback$OnSharedElementsReadyListener {
    public final android.app.SharedElementCallback.OnSharedElementsReadyListener a;

    public a(android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        this.a = onSharedElementsReadyListener;
    }

    public final void onSharedElementsReady() {
        android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener = this.a;
        androidx.core.app.ActivityCompat$SharedElementCallback21Impl.a(onSharedElementsReadyListener);
    }
}
