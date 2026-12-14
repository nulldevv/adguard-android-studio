package androidx.core.location;

/** R8$$SyntheticClass */
public final class k implements Runnable {
    public final androidx.core.location.LocationManagerCompat$GpsStatusTransport e;
    public final java.util.concurrent.Executor i;
    public final androidx.core.location.GnssStatusCompat j;

    public k(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor, androidx.core.location.GnssStatusCompat gnssStatusCompat) {
        this.e = gpsStatusTransport;
        this.i = executor;
        this.j = gnssStatusCompat;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        androidx.core.location.GnssStatusCompat gnssStatusCompat = this.j;
        androidx.core.location.LocationManagerCompat$GpsStatusTransport.d(gpsStatusTransport, executor, gnssStatusCompat);
    }
}
