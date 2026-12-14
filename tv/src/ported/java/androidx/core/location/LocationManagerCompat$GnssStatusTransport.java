package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$GnssStatusTransport extends android.location.GnssStatus.Callback {
    final androidx.core.location.GnssStatusCompat$Callback mCallback;

    public LocationManagerCompat$GnssStatusTransport(androidx.core.location.GnssStatusCompat$Callback callback) {
        super();
        if (callback == null) {
            androidx.core.util.Preconditions.checkArgument(false, (Object) "invalid null callback");
            this.mCallback = callback;
            return;
        }
        androidx.core.util.Preconditions.checkArgument(true, (Object) "invalid null callback");
        this.mCallback = callback;
    }

    public void onFirstFix(int value) {
        androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
        callback.onFirstFix(value);
    }

    public void onSatelliteStatusChanged(android.location.GnssStatus gnssStatus) {
        androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
        androidx.core.location.GnssStatusCompat gnssStatusCompat = androidx.core.location.GnssStatusCompat.wrap(gnssStatus);
        callback.onSatelliteStatusChanged(gnssStatusCompat);
    }

    public void onStarted() {
        androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
        callback.onStarted();
    }

    public void onStopped() {
        androidx.core.location.GnssStatusCompat$Callback callback = this.mCallback;
        callback.onStopped();
    }
}
