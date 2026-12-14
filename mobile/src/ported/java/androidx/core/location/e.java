package androidx.core.location;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final androidx.core.util.Consumer e;
    public final android.location.Location i;

    public e(androidx.core.util.Consumer consumer, android.location.Location location) {
        this.e = consumer;
        this.i = location;
    }

    public final void run() {
        androidx.core.util.Consumer consumer = this.e;
        android.location.Location location = this.i;
        androidx.core.location.LocationManagerCompat$CancellableLocationListener.b(consumer, location);
    }
}
