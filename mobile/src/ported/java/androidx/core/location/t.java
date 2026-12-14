package androidx.core.location;

/** R8$$SyntheticClass */
public final class t implements Runnable {
    public final androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport e;
    public final java.util.concurrent.Executor i;

    public t(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor) {
        this.e = preRGnssStatusTransport;
        this.i = executor;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport.a(preRGnssStatusTransport, executor);
    }
}
