package androidx.core.location;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final androidx.core.location.LocationManagerCompat$GpsStatusTransport e;
    public final java.util.concurrent.Executor i;
    public final int j;

    public j(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor, int value) {
        this.e = gpsStatusTransport;
        this.i = executor;
        this.j = value;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        int value = this.j;
        androidx.core.location.LocationManagerCompat$GpsStatusTransport.c(gpsStatusTransport, executor, value);
    }
}
