package androidx.core.app;

/** ActivityCompat.java */
class ActivityCompat$SharedElementCallback21Impl extends android.app.SharedElementCallback {
    private final androidx.core.app.SharedElementCallback mCallback;

    public ActivityCompat$SharedElementCallback21Impl(androidx.core.app.SharedElementCallback sharedElementCallback) {
        super();
        this.mCallback = sharedElementCallback;
    }

    public static void a(android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        androidx.core.app.ActivityCompat$SharedElementCallback21Impl.lambda$onSharedElementsArrived$0(onSharedElementsReadyListener);
    }

    private static void lambda$onSharedElementsArrived$0(android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        androidx.core.app.ActivityCompat$Api23Impl.onSharedElementsReady((Object) onSharedElementsReadyListener);
    }

    public android.os.Parcelable onCaptureSharedElementSnapshot(android.view.View view, android.graphics.Matrix matrix, android.graphics.RectF rectF) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        return sharedElementCallback.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    public android.view.View onCreateSnapshotView(android.content.Context context, android.os.Parcelable parcelable) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        return sharedElementCallback.onCreateSnapshotView(context, parcelable);
    }

    public void onMapSharedElements(java.util.List list, java.util.Map map) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        sharedElementCallback.onMapSharedElements(list, map);
    }

    public void onRejectSharedElements(java.util.List list) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        sharedElementCallback.onRejectSharedElements(list);
    }

    public void onSharedElementEnd(java.util.List list, java.util.List list2, java.util.List list3) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        sharedElementCallback.onSharedElementEnd(list, list2, list3);
    }

    public void onSharedElementStart(java.util.List list, java.util.List list2, java.util.List list3) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        sharedElementCallback.onSharedElementStart(list, list2, list3);
    }

    public void onSharedElementsArrived(java.util.List list, java.util.List list2, android.app.SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
        androidx.core.app.SharedElementCallback sharedElementCallback = this.mCallback;
        androidx.core.app.a item = new androidx.core.app.a(onSharedElementsReadyListener);
        sharedElementCallback.onSharedElementsArrived(list, list2, (androidx.core.app.SharedElementCallback$OnSharedElementsReadyListener) item);
    }
}
