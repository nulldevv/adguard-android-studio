package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$GnssListenersHolder {
    static final androidx.collection.SimpleArrayMap sGnssMeasurementListeners;
    static final androidx.collection.SimpleArrayMap sGnssStatusListeners;

    static {
        androidx.collection.SimpleArrayMap simpleArrayMap = new androidx.collection.SimpleArrayMap();
        sGnssStatusListeners = simpleArrayMap;
        androidx.collection.SimpleArrayMap simpleArrayMap2 = new androidx.collection.SimpleArrayMap();
        sGnssMeasurementListeners = simpleArrayMap2;
    }

    private LocationManagerCompat$GnssListenersHolder() {}
}
