package androidx.core.location;

/** R8$$SyntheticClass */
public final class q implements Runnable {
    public final androidx.core.location.LocationManagerCompat$LocationListenerTransport e;
    public final String i;
    public final int j;
    public final android.os.Bundle k;

    public q(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, String text, int value, android.os.Bundle bundle) {
        this.e = locationListenerTransport;
        this.i = text;
        this.j = value;
        this.k = bundle;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport = this.e;
        String text = this.i;
        int value = this.j;
        android.os.Bundle bundle = this.k;
        androidx.core.location.LocationManagerCompat$LocationListenerTransport.b(locationListenerTransport, text, value, bundle);
    }
}
