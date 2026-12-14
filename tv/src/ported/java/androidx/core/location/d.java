package androidx.core.location;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final androidx.core.location.LocationManagerCompat$CancellableLocationListener e;

    public d(androidx.core.location.LocationManagerCompat$CancellableLocationListener cancellableLocationListener) {
        this.e = cancellableLocationListener;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$CancellableLocationListener cancellableLocationListener = this.e;
        androidx.core.location.LocationManagerCompat$CancellableLocationListener.a(cancellableLocationListener);
    }
}
