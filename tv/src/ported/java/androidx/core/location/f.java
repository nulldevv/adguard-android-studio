package androidx.core.location;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport e;
    public final java.util.concurrent.Executor i;
    public final android.location.GnssMeasurementsEvent j;

    public f(androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport gnssMeasurementsTransport, java.util.concurrent.Executor executor, android.location.GnssMeasurementsEvent gnssMeasurementsEvent) {
        this.e = gnssMeasurementsTransport;
        this.i = executor;
        this.j = gnssMeasurementsEvent;
    }

    public final void run() {
        androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport gnssMeasurementsTransport = this.e;
        java.util.concurrent.Executor executor = this.i;
        android.location.GnssMeasurementsEvent gnssMeasurementsEvent = this.j;
        androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport.a(gnssMeasurementsTransport, executor, gnssMeasurementsEvent);
    }
}
