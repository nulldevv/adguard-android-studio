package androidx.core.location;

/** R8$$SyntheticClass */
public final class g implements Runnable {
    public final androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport e;
    public final java.util.concurrent.Executor i;
    public final int j;

    public g(androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport gnssMeasurementsTransport, java.util.concurrent.Executor executor, int value) {
        this.e = gnssMeasurementsTransport;
        this.i = executor;
        this.j = value;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport gnssMeasurementsTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        int value = this.j;
        androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport.b(gnssMeasurementsTransport, executor, value);
    }
}
