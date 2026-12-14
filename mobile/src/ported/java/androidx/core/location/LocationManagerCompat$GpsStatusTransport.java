package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$GpsStatusTransport implements android.location.GpsStatus.Listener {
    final androidx.core.location.GnssStatusCompat$Callback mCallback;
    volatile java.util.concurrent.Executor mExecutor;
    private final android.location.LocationManager mLocationManager;

    public LocationManagerCompat$GpsStatusTransport(android.location.LocationManager locationManager, androidx.core.location.GnssStatusCompat$Callback callback) {
        if (callback == null) {
            androidx.core.util.Preconditions.checkArgument(false, (Object) "invalid null callback");
            this.mLocationManager = locationManager;
            this.mCallback = callback;
            return;
        }
        androidx.core.util.Preconditions.checkArgument(true, (Object) "invalid null callback");
        this.mLocationManager = locationManager;
        this.mCallback = callback;
    }

    public static void a(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor) {
        gpsStatusTransport.lambda$onGpsStatusChanged$1(executor);
    }

    public static void b(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor) {
        gpsStatusTransport.lambda$onGpsStatusChanged$0(executor);
    }

    public static void c(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor, int value) {
        gpsStatusTransport.lambda$onGpsStatusChanged$2(executor, value);
    }

    public static void d(androidx.core.location.LocationManagerCompat$GpsStatusTransport gpsStatusTransport, java.util.concurrent.Executor executor, androidx.core.location.GnssStatusCompat gnssStatusCompat) {
        gpsStatusTransport.lambda$onGpsStatusChanged$3(executor, gnssStatusCompat);
    }

    private void lambda$onGpsStatusChanged$0(java.util.concurrent.Executor executor) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onStarted();
            return;
        }
    }

    private void lambda$onGpsStatusChanged$1(java.util.concurrent.Executor executor) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onStopped();
            return;
        }
    }

    private void lambda$onGpsStatusChanged$2(java.util.concurrent.Executor executor, int value) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onFirstFix(value);
            return;
        }
    }

    private void lambda$onGpsStatusChanged$3(java.util.concurrent.Executor executor, androidx.core.location.GnssStatusCompat gnssStatusCompat) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 == executor) {
            androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
            callback.onSatelliteStatusChanged(gnssStatusCompat);
            return;
        }
    }

    public void onGpsStatusChanged(int value) {
        java.util.concurrent.Executor executor = this.mExecutor;
        if (executor != null) {
            if (value == 1) {
                androidx.core.location.h item = new androidx.core.location.h(this, executor);
                executor.execute((Runnable) item);
                return;
            }
            if (value == 2) {
                androidx.core.location.i item2 = new androidx.core.location.i(this, executor);
                executor.execute((Runnable) item2);
                return;
            }
            if (value == 3) {
                android.location.LocationManager locationManager = this.mLocationManager;
                android.location.GpsStatus gpsStatus = locationManager.getGpsStatus((android.location.GpsStatus) null);
                if (gpsStatus == null) {
                    return;
                }
                int value2 = gpsStatus.getTimeToFirstFix();
                androidx.core.location.j item3 = new androidx.core.location.j(this, executor, value2);
                executor.execute((Runnable) item3);
                return;
            }
            if (value == 4) {
                android.location.LocationManager locationManager2 = this.mLocationManager;
                android.location.GpsStatus gpsStatus2 = locationManager2.getGpsStatus((android.location.GpsStatus) null);
                if (gpsStatus2 == null) {
                    return;
                }
                androidx.core.location.GnssStatusCompat gnssStatusCompat = androidx.core.location.GnssStatusCompat.wrap(gpsStatus2);
                androidx.core.location.k item4 = new androidx.core.location.k(this, executor, gnssStatusCompat);
                executor.execute((Runnable) item4);
                return;
            }
            return;
        }
    }

    public void register(java.util.concurrent.Executor executor) {
        java.util.concurrent.Executor executor2 = this.mExecutor;
        if (executor2 != null) {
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
