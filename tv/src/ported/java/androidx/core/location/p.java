package androidx.core.location;

/** R8$$SyntheticClass */
public final class p implements Runnable {
    public final androidx.core.location.LocationManagerCompat$LocationListenerTransport e;
    public final int i;

    public p(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, int value) {
        this.e = locationListenerTransport;
        this.i = value;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport = this.e;
        int value = this.i;
        androidx.core.location.LocationManagerCompat$LocationListenerTransport.f(locationListenerTransport, value);
    }
}
