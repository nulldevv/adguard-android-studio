package androidx.core.location;

/** R8$$SyntheticClass */
public final class h implements Runnable {
    public final androidx.core.location.LocationManagerCompat$GpsStatusTransport e;
    public final java.util.concurrent.Executor i;

    public h(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor) {
        this.e = gpsStatusTransport;
        this.i = executor;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        androidx.core.location.LocationManagerCompat$GpsStatusTransport.b(gpsStatusTransport, executor);
    }
}
