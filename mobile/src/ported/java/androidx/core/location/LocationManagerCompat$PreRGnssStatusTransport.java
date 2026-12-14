package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$PreRGnssStatusTransport extends android.location.GnssStatus.Callback {
    final androidx.core.location.GnssStatusCompat$Callback mCallback;
    volatile java.util.concurrent.Executor mExecutor;

    public LocationManagerCompat$PreRGnssStatusTransport(androidx.core.location.GnssStatusCompat$Callback callback) {
        super();
        if (callback == null) {
            androidx.core.util.Preconditions.checkArgument(false, (Object) "invalid null callback");
            this.mCallback = callback;
            return;
        }
        androidx.core.util.Preconditions.checkArgument(true, (Object) "invalid null callback");
        this.mCallback = callback;
    }

    public static void a(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor) {
        preRGnssStatusTransport.lambda$onStopped$1(executor);
    }

    public static void b(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor, int value) {
        preRGnssStatusTransport.lambda$onFirstFix$2(executor, value);
    }

    public static void c(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor) {
        preRGnssStatusTransport.lambda$onStarted$0(executor);
    }

    public static void d(androidx.core.location.LocationManagerCompat$PreRGnssStatusTransport preRGnssStatusTransport, java.util.concurrent.Executor executor, android.location.GnssStatus gnssStatus) {
        preRGnssStatusTransport.lambda$onSatelliteStatusChanged$3(executor, gnssStatus);
    }

    private void lambda$onFirstFix$2(java.util.concurrent.Executor executor, int value) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onFirstFix(value);
            return;
        }
    }

    private void lambda$onSatelliteStatusChanged$3(java.util.concurrent.Executor executor, android.location.GnssStatus gnssStatus) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            androidx.core.location.GnssStatusCompat gnssStatusCompat = androidx.core.location.GnssStatusCompat.wrap(gnssStatus);
            callback.onSatelliteStatusChanged(gnssStatusCompat);
            return;
        }
    }

    private void lambda$onStarted$0(java.util.concurrent.Executor executor) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onStarted();
            return;
        }
    }

    private void lambda$onStopped$1(java.util.concurrent.Executor executor) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onStopped();
            return;
        }
    }

    public void onFirstFix(int value) {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            androidx.core.location.r item = new androidx.core.location.r(this, executor, value);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onSatelliteStatusChanged(android.location.GnssStatus gnssStatus) {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            androidx.core.location.s item = new androidx.core.location.s(this, executor, gnssStatus);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onStarted() {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            androidx.core.location.u item = new androidx.core.location.u(this, executor);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onStopped() {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            androidx.core.location.t item = new androidx.core.location.t(this, executor);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void register(java.util.concurrent.Executor executor) {
        if (executor == null) {
            androidx.core.util.Preconditions.checkArgument(false, (Object) "invalid null executor");
            java.util.concurrent.Executor executor2 = this.mExecutor;
            if (executor2 != null) {
                androidx.core.util.Preconditions.checkState(false);
                this.mExecutor = executor;
                return;
            }
            androidx.core.util.Preconditions.checkState(true);
            this.mExecutor = executor;
            return;
        }
        androidx.core.util.Preconditions.checkArgument(true, (Object) "invalid null executor");
        java.util.concurrent.Executor executor3 = this.mExecutor;
        if (executor3 != null) {
            androidx.core.util.Preconditions.checkState(false);
            this.mExecutor = executor;
            return;
        }
        androidx.core.util.Preconditions.checkState(true);
        this.mExecutor = executor;
    }

    public void unregister() {
        this.mExecutor = null;
    }
}
