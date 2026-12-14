package androidx.core.location;

/** R8$$SyntheticClass */
public final class b implements android.os.CancellationSignal.OnCancelListener {
    public final androidx.core.location.LocationManagerCompat$CancellableLocationListener a;

    public b(androidx.core.location.LocationManagerCompat$CancellableLocationListener cancellableLocationListener) {
        this.a = cancellableLocationListener;
    }

    public final void onCancel() {
        androidx.core.location.LocationManagerCompat$CancellableLocationListener cancellableLocationListener = this.a;
        cancellableLocationListener.cancel();
    }
}
