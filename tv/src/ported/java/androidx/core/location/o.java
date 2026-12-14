package androidx.core.location;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final androidx.core.location.LocationManagerCompat$LocationListenerTransport e;
    public final android.location.Location i;

    public o(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, android.location.Location location) {
        this.e = locationListenerTransport;
        this.i = location;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport = this.e;
        android.location.Location location = this.i;
        androidx.core.location.LocationManagerCompat$LocationListenerTransport.c(locationListenerTransport, location);
    }
}
