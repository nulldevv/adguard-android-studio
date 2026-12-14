package lowered.androidx.core.location;

/** androidx.core.location.LocationListenerCompat */
public final class LocationListenerCompat {

    /** onFlushComplete(I)V */
    public static void onFlushComplete(Object self, int arg1) throws Throwable {
        return;
    }

    /** onLocationChanged(Ljava/util/List;)V */
    public static void onLocationChanged(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.location.Location.class);
                    ((api.android.location.LocationListener) self).onLocationChanged(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onProviderDisabled(Ljava/lang/String;)V */
    public static void onProviderDisabled(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onProviderEnabled(Ljava/lang/String;)V */
    public static void onProviderEnabled(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V */
    public static void onStatusChanged(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }
}
