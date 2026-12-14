package androidx.core.location;

/** R8$$SyntheticClass */
public final class l implements Runnable {
    public final androidx.core.location.LocationManagerCompat$LocationListenerTransport e;
    public final String i;

    public l(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, String text) {
        this.e = locationListenerTransport;
        this.i = text;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport = this.e;
        String text = this.i;
        androidx.core.location.LocationManagerCompat$LocationListenerTransport.a(locationListenerTransport, text);
    }
}
