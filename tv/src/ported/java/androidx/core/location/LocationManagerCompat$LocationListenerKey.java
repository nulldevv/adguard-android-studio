package androidx.core.location;

/** LocationManagerCompat.java */
class LocationManagerCompat$LocationListenerKey {
    final androidx.core.location.LocationListenerCompat mListener;
    final String mProvider;

    public LocationManagerCompat$LocationListenerKey(String text, androidx.core.location.LocationListenerCompat locationListenerCompat) {
        Object object = androidx.core.util.ObjectsCompat.requireNonNull((Object) text, "invalid null provider");
        String text2 = (String) object;
        this.mProvider = text2;
        Object object2 = androidx.core.util.ObjectsCompat.requireNonNull((Object) locationListenerCompat, "invalid null listener");
        androidx.core.location.LocationListenerCompat locationListenerCompat2 = (androidx.core.location.LocationListenerCompat) object2;
        this.mListener = locationListenerCompat2;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.core.location.LocationManagerCompat$LocationListenerKey;
        if (flag) {
            androidx.core.location.LocationManagerCompat$LocationListenerKey locationListenerKey = (androidx.core.location.LocationManagerCompat$LocationListenerKey) object;
            String text = this.mProvider;
            String text2 = locationListenerKey.mProvider;
            boolean flag2 = text.equals((Object) text2);
            if (!flag2) {
                return false;
            }
            androidx.core.location.LocationListenerCompat locationListenerCompat = this.mListener;
            androidx.core.location.LocationListenerCompat locationListenerCompat2 = locationListenerKey.mListener;
            boolean flag3 = locationListenerCompat.equals((Object) locationListenerCompat2);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        String text = this.mProvider;
        androidx.core.location.LocationListenerCompat locationListenerCompat = this.mListener;
        Object[] array = new Object[] {text, locationListenerCompat};
        return androidx.core.util.ObjectsCompat.hash(array);
    }
}
