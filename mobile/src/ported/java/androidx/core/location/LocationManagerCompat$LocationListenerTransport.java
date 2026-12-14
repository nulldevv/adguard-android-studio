package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$LocationListenerTransport implements android.location.LocationListener {
    final java.util.concurrent.Executor mExecutor;
    volatile androidx.core.location.LocationManagerCompat$LocationListenerKey mKey;

    public LocationManagerCompat$LocationListenerTransport(androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey, java.util.concurrent.Executor executor) {
        this.mKey = locationListenerKey;
        this.mExecutor = executor;
    }

    public static void a(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, String text) {
        locationListenerTransport.lambda$onProviderEnabled$4(text);
    }

    public static void b(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, String text, int value, android.os.Bundle bundle) {
        locationListenerTransport.lambda$onStatusChanged$3(text, value, bundle);
    }

    public static void c(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, android.location.Location location) {
        locationListenerTransport.lambda$onLocationChanged$0(location);
    }

    public static void d(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, java.util.List list) {
        locationListenerTransport.lambda$onLocationChanged$1(list);
    }

    public static void e(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, String text) {
        locationListenerTransport.lambda$onProviderDisabled$5(text);
    }

    public static void f(androidx.core.location.LocationManagerCompat$LocationListenerTransport locationListenerTransport, int value) {
        locationListenerTransport.lambda$onFlushComplete$2(value);
    }

    private void lambda$onFlushComplete$2(int value) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            androidx.core.location.LocationListenerCompat locationListenerCompat = locationListenerKey.mListener;
            locationListenerCompat.onFlushComplete(value);
            return;
        }
    }

    private void lambda$onLocationChanged$0(android.location.Location location) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            androidx.core.location.LocationListenerCompat locationListenerCompat = locationListenerKey.mListener;
            ((android.location.LocationListener) locationListenerCompat).onLocationChanged(location);
            return;
        }
    }

    private void lambda$onLocationChanged$1(java.util.List list) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            androidx.core.location.LocationListenerCompat locationListenerCompat = locationListenerKey.mListener;
            locationListenerCompat.onLocationChanged(list);
            return;
        }
    }

    private void lambda$onProviderDisabled$5(String text) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            androidx.core.location.LocationListenerCompat locationListenerCompat = locationListenerKey.mListener;
            locationListenerCompat.onProviderDisabled(text);
            return;
        }
    }

    private void lambda$onProviderEnabled$4(String text) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            androidx.core.location.LocationListenerCompat locationListenerCompat = locationListenerKey.mListener;
            locationListenerCompat.onProviderEnabled(text);
            return;
        }
    }

    private void lambda$onStatusChanged$3(String text, int value, android.os.Bundle bundle) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            androidx.core.location.LocationListenerCompat locationListenerCompat = locationListenerKey.mListener;
            locationListenerCompat.onStatusChanged(text, value, bundle);
            return;
        }
    }

    public androidx.core.location.LocationManagerCompat$LocationListenerKey getKey() {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        Object object = androidx.core.util.ObjectsCompat.requireNonNull((Object) locationListenerKey);
        return (androidx.core.location.LocationManagerCompat$LocationListenerKey) object;
    }

    public void onFlushComplete(int value) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            java.util.concurrent.Executor executor = this.mExecutor;
            androidx.core.location.p item = new androidx.core.location.p(this, value);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onLocationChanged(android.location.Location location) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            java.util.concurrent.Executor executor = this.mExecutor;
            androidx.core.location.o item = new androidx.core.location.o(this, location);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onLocationChanged(java.util.List list) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            java.util.concurrent.Executor executor = this.mExecutor;
            androidx.core.location.n item = new androidx.core.location.n(this, list);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onProviderDisabled(String text) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            java.util.concurrent.Executor executor = this.mExecutor;
            androidx.core.location.m item = new androidx.core.location.m(this, text);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onProviderEnabled(String text) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            java.util.concurrent.Executor executor = this.mExecutor;
            androidx.core.location.l item = new androidx.core.location.l(this, text);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void onStatusChanged(String text, int value, android.os.Bundle bundle) {
        androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = this.mKey;
        if (locationListenerKey != null) {
            java.util.concurrent.Executor executor = this.mExecutor;
            androidx.core.location.q item = new androidx.core.location.q(this, text, value, bundle);
            executor.execute((Runnable) item);
            return;
        }
    }

    public void unregister() {
        this.mKey = null;
    }
}
