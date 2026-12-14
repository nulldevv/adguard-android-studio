package androidx.core.location;

/** R8$$SyntheticClass */
public final class s implements Runnable {
    public final androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport e;
    public final java.util.concurrent.Executor i;
    public final android.location.GnssStatus j;

    public s(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor, android.location.GnssStatus gnssStatus) {
        this.e = preRGnssStatusTransport;
        this.i = executor;
        this.j = gnssStatus;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        android.location.GnssStatus gnssStatus = this.j;
        androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport.d(preRGnssStatusTransport, executor, gnssStatus);
    }
}
