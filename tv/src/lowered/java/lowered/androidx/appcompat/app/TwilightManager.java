package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.TwilightManager */
public final class TwilightManager {
    public static final int SUNRISE = 6;
    public static final int SUNSET = 22;
    public static final String TAG = "TwilightManager";
    /** Landroidx/appcompat/app/TwilightManager; */
    public static Object sInstance;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/location/LocationManager; */
    public Object mLocationManager;
    /** Landroidx/appcompat/app/TwilightManager$TwilightState; */
    public Object mTwilightState;

    /** <init>(Landroid/content/Context;Landroid/location/LocationManager;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.appcompat.app.TwilightManager$TwilightState.$allocate();
        ((api.androidx.appcompat.app.TwilightManager$TwilightState) o0).$init();
        ((api.androidx.appcompat.app.TwilightManager) self).mTwilightState = o0;
        ((api.androidx.appcompat.app.TwilightManager) self).mContext = arg1;
        ((api.androidx.appcompat.app.TwilightManager) self).mLocationManager = arg2;
        return;
    }

    /** getInstance(Landroid/content/Context;)Landroidx/appcompat/app/TwilightManager; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.TwilightManager.sInstance;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    o0 = api.androidx.appcompat.app.TwilightManager.$allocate();
                    o1 = "location";
                    o1 = ((api.android.content.Context) arg1).getSystemService(o1);
                    o1 = bridge.Runtime.cast(o1, api.android.location.LocationManager.class);
                    ((api.androidx.appcompat.app.TwilightManager) o0).$init(arg1, o1);
                    api.androidx.appcompat.app.TwilightManager.sInstance = o0;
                case 2:
                    arg1 = api.androidx.appcompat.app.TwilightManager.sInstance;
                    return arg1;
            }
        }
    }

    /** getLastKnownLocation()Landroid/location/Location; */
    public static Object getLastKnownLocation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.TwilightManager) self).mContext;
                    o1 = "android.permission.ACCESS_COARSE_LOCATION";
                    i0 = api.androidx.core.content.PermissionChecker.checkSelfPermission(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "network";
                    o0 = ((api.androidx.appcompat.app.TwilightManager) self).getLastKnownLocationForProvider(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.androidx.appcompat.app.TwilightManager) self).mContext;
                    o3 = "android.permission.ACCESS_FINE_LOCATION";
                    i2 = api.androidx.core.content.PermissionChecker.checkSelfPermission(o2, o3);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    o1 = "gps";
                    o1 = ((api.androidx.appcompat.app.TwilightManager) self).getLastKnownLocationForProvider(o1);
                case 5:
                    if (o1 == null) { block = 10; continue; }
                case 6:
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    l2 = ((api.android.location.Location) o1).getTime();
                    l4 = ((api.android.location.Location) o0).getTime();
                    i2 = Long.compare(l2, l4);
                    if (i2 <= 0) { block = 9; continue; }
                case 8:
                    o0 = o1;
                case 9:
                    return o0;
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o0 = o1;
                case 12:
                    return o0;
            }
        }
    }

    /** getLastKnownLocationForProvider(Ljava/lang/String;)Landroid/location/Location; */
    public static Object getLastKnownLocationForProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.appcompat.app.TwilightManager) self).mLocationManager;
                        i0 = ((api.android.location.LocationManager) o0).isProviderEnabled(arg1);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.app.TwilightManager) self).mLocationManager;
                        arg1 = ((api.android.location.LocationManager) o0).getLastKnownLocation(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    o0 = "TwilightManager";
                    o1 = "Failed to get last known location";
                    api.android.util.Log.d(o0, o1, arg1);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isStateValid()Z */
    public static int isStateValid(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.TwilightManager) self).mTwilightState;
                    l0 = ((api.androidx.appcompat.app.TwilightManager$TwilightState) o0).nextUpdate;
                    l2 = api.java.lang.System.currentTimeMillis();
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** setInstance(Landroidx/appcompat/app/TwilightManager;)V */
    public static void setInstance(Object arg1) throws Throwable {
        api.androidx.appcompat.app.TwilightManager.sInstance = arg1;
        return;
    }

    /** updateState(Landroid/location/Location;)V */
    public static void updateState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i14 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l12 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.appcompat.app.TwilightManager) o0).mTwilightState;
                    l9 = api.java.lang.System.currentTimeMillis();
                    o11 = api.androidx.appcompat.app.TwilightCalculator.getInstance();
                    l12 = 86400000L;
                    l3 = l9 - l12;
                    l5 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLatitude());
                    l7 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLongitude());
                    o2 = o11;
                    ((api.androidx.appcompat.app.TwilightCalculator) o2).calculateTwilight(l3, Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    l5 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLatitude());
                    l7 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLongitude());
                    l3 = l9;
                    ((api.androidx.appcompat.app.TwilightCalculator) o2).calculateTwilight(l3, Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    i2 = ((api.androidx.appcompat.app.TwilightCalculator) o11).state;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    i14 = i3;
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                    block = 1; continue;
                case 3:
                    l7 = ((api.androidx.appcompat.app.TwilightCalculator) o11).sunrise;
                    l5 = ((api.androidx.appcompat.app.TwilightCalculator) o11).sunset;
                    l3 = l9 + l12;
                    l12 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLatitude());
                    l15 = Double.doubleToRawLongBits(((api.android.location.Location) arg1).getLongitude());
                    o2 = o11;
                    l17 = l5;
                    l5 = l12;
                    l12 = l7;
                    l7 = l15;
                    ((api.androidx.appcompat.app.TwilightCalculator) o2).calculateTwilight(l3, Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    l7 = ((api.androidx.appcompat.app.TwilightCalculator) o11).sunrise;
                    l2 = -1L;
                    i4 = Long.compare(l12, l2);
                    if (i4 == 0) { block = 12; continue; }
                case 4:
                    i2 = Long.compare(l17, l2);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    i2 = Long.compare(l9, l17);
                    if (i2 <= 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i2 = Long.compare(l9, l12);
                    if (i2 <= 0) { block = 10; continue; }
                case 9:
                    l7 = l17;
                    block = 11; continue;
                case 10:
                    l7 = l12;
                case 11:
                    l2 = 60000L;
                    l7 = l7 + l2;
                    block = 13; continue;
                case 12:
                    l2 = 43200000L;
                    l7 = l9 + l2;
                case 13:
                    ((api.androidx.appcompat.app.TwilightManager$TwilightState) o1).isNight = i14;
                    ((api.androidx.appcompat.app.TwilightManager$TwilightState) o1).nextUpdate = l7;
                    return;
            }
        }
    }

    /** isNight()Z */
    public static int isNight(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.TwilightManager) self).mTwilightState;
                    i1 = ((api.androidx.appcompat.app.TwilightManager) self).isStateValid();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.TwilightManager$TwilightState) o0).isNight;
                    return i0;
                case 2:
                    o1 = ((api.androidx.appcompat.app.TwilightManager) self).getLastKnownLocation();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.TwilightManager) self).updateState(o1);
                    i0 = ((api.androidx.appcompat.app.TwilightManager$TwilightState) o0).isNight;
                    return i0;
                case 4:
                    o0 = "TwilightManager";
                    o1 = "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.";
                    api.android.util.Log.i(o0, o1);
                    o0 = api.java.util.Calendar.getInstance();
                    i1 = 11;
                    i0 = ((api.java.util.Calendar) o0).get(i1);
                    i1 = 6;
                    if (i0 < i1) { block = 8; continue; }
                case 5:
                    i1 = 22;
                    if (i0 < i1) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    i0 = 1;
                case 9:
                    return i0;
            }
        }
    }
}
