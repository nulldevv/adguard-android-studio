package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$GnssMeasurementsTransport extends android.location.GnssMeasurementsEvent.Callback {
    final android.location.GnssMeasurementsEvent.Callback mCallback;
    volatile java.util.concurrent.Executor mExecutor;

    public LocationManagerCompat$GnssMeasurementsTransport(android.location.GnssMeasurementsEvent.Callback callback, java.util.concurrent.Executor executor) {
        super();
        this.mCallback = callback;
        this.mExecutor = executor;
    }

    public static void a(androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport gnssMeasurementsTransport, java.util.concurrent.Executor executor, android.location.GnssMeasurementsEvent gnssMeasurementsEvent) {
        gnssMeasurementsTransport.lambda$onGnssMeasurementsReceived$0(executor, gnssMeasurementsEvent);
    }

    public static void b(androidx.core.location.LocationManagerCompat$GnssMeasurementsTransport gnssMeasurementsTransport, java.util.concurrent.Executor executor, int value) {
        gnssMeasurementsTransport.lambda$onStatusChanged$1(executor, value);
    }

    private void lambda$onGnssMeasurementsReceived$0(java.util.concurrent.Executor executor, android.location.GnssMeasurementsEvent gnssMeasurementsEvent) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            android.location.GnssMeasurementsEvent.Callback callback = this.mCallback;
            callback.onGnssMeasurementsReceived(gnssMeasurementsEvent);
            return;
        }
    }

    private void lambda$onStatusChanged$1(java.util.concurrent.Executor executor, int value) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            android.location.GnssMeasurementsEvent.Callback callback = this.mCallback;
            callback.onStatusChanged(value);
            return;
        }
    }

    public void onGnssMeasurementsReceived(android.location.GnssMeasurementsEvent gnssMeasurementsEvent) {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            androidx.core.location.f item = new androidx.core.location.f(this, executor, gnssMeasurementsEvent);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onStatusChanged(int value) {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            androidx.core.location.g item = new androidx.core.location.g(this, executor, value);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void unregister() {
        this.mExecutor = null;
    }
}
