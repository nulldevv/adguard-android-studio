package androidx.core.location;

/** R8$$SyntheticClass */
public final class n implements Runnable {
    public final androidx.core.location.LocationManagerCompat$LocationListenerTransport e;
    public final java.util.List i;

    public n(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, java.util.List list) {
        this.e = locationListenerTransport;
        this.i = list;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport = this.e;
        java.util.List list = this.i;
        androidx.core.location.LocationManagerCompat$LocationListenerTransport.d(locationListenerTransport, list);
    }
}
