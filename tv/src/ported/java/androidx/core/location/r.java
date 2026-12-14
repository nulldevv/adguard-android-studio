package androidx.core.location;

/** R8$$SyntheticClass */
public final class r implements Runnable {
    public final androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport e;
    public final java.util.concurrent.Executor i;
    public final int j;

    public r(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor, int value) {
        this.e = preRGnssStatusTransport;
        this.i = executor;
        this.j = value;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        int value = this.j;
        androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport.b(preRGnssStatusTransport, executor, value);
    }
}
