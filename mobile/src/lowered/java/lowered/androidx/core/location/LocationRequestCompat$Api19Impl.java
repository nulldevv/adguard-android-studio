package lowered.androidx.core.location;

/** LocationRequestCompat.java (androidx.core.location.LocationRequestCompat$Api19Impl) */
public final class LocationRequestCompat$Api19Impl {
    /** Ljava/lang/reflect/Method; */
    public static Object sCreateFromDeprecatedProviderMethod;
    /** Ljava/lang/Class; */
    public static Object sLocationRequestClass;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetExpireInMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetFastestIntervalMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetNumUpdatesMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sSetQualityMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** toLocationRequest(Landroidx/core/location/LocationRequestCompat;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object toLocationRequest(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass;
                        if (o1 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 2:
                    try {
                        o1 = "android.location.LocationRequest";
                        o1 = api.java.lang.Class.forName(o1);
                        api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass = o1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sCreateFromDeprecatedProviderMethod;
                        i2 = 1;
                        if (o1 != null) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass;
                        o3 = "createFromDeprecatedProvider";
                        o4 = api.java.lang.String.class;
                        o5 = api.java.lang.Long.TYPE;
                        o6 = api.java.lang.Float.TYPE;
                        o7 = api.java.lang.Boolean.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o4);
                        api.androidx.core.location.LocationRequestCompat$Api19Impl.sCreateFromDeprecatedProviderMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 5:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sCreateFromDeprecatedProviderMethod;
                        l3 = ((api.androidx.core.location.LocationRequestCompat) arg1).getIntervalMillis();
                        o3 = api.java.lang.Long.valueOf(l3);
                        i4 = Float.floatToRawIntBits(((api.androidx.core.location.LocationRequestCompat) arg1).getMinUpdateDistanceMeters());
                        o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                        o5 = api.java.lang.Boolean.FALSE;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5};
                        arg2 = ((api.java.lang.reflect.Method) o1).invoke(o0, arg2);
                        if (arg2 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 6:
                    try {
                        return o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 7:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetQualityMethod;
                        if (o1 != null) { block = 9; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 8:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass;
                        o3 = "setQuality";
                        o4 = api.java.lang.Integer.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o4);
                        api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetQualityMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 9:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetQualityMethod;
                        i3 = ((api.androidx.core.location.LocationRequestCompat) arg1).getQuality();
                        o3 = api.java.lang.Integer.valueOf(i3);
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.java.lang.reflect.Method) o1).invoke(arg2, o3);
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetFastestIntervalMethod;
                        if (o1 != null) { block = 11; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 10:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass;
                        o3 = "setFastestInterval";
                        o4 = api.java.lang.Long.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o4);
                        api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetFastestIntervalMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 11:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetFastestIntervalMethod;
                        l3 = ((api.androidx.core.location.LocationRequestCompat) arg1).getMinUpdateIntervalMillis();
                        o3 = api.java.lang.Long.valueOf(l3);
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.java.lang.reflect.Method) o1).invoke(arg2, o3);
                        i1 = ((api.androidx.core.location.LocationRequestCompat) arg1).getMaxUpdates();
                        i3 = 0x7fffffff;
                        if (i1 >= i3) { block = 15; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 12:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetNumUpdatesMethod;
                        if (o1 != null) { block = 14; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 13:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass;
                        o3 = "setNumUpdates";
                        o4 = api.java.lang.Integer.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o4);
                        api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetNumUpdatesMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 14:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetNumUpdatesMethod;
                        i3 = ((api.androidx.core.location.LocationRequestCompat) arg1).getMaxUpdates();
                        o3 = api.java.lang.Integer.valueOf(i3);
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.java.lang.reflect.Method) o1).invoke(arg2, o3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 15:
                    try {
                        l3 = ((api.androidx.core.location.LocationRequestCompat) arg1).getDurationMillis();
                        l5 = 9223372036854775807L;
                        i1 = Long.compare(l3, l5);
                        if (i1 >= 0) { block = 19; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 16:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetExpireInMethod;
                        if (o1 != null) { block = 18; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 17:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sLocationRequestClass;
                        o3 = "setExpireIn";
                        o4 = api.java.lang.Long.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o4);
                        api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetExpireInMethod = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 18:
                    try {
                        o1 = api.androidx.core.location.LocationRequestCompat$Api19Impl.sSetExpireInMethod;
                        l2 = ((api.androidx.core.location.LocationRequestCompat) arg1).getDurationMillis();
                        arg1 = api.java.lang.Long.valueOf(l2);
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.java.lang.reflect.Method) o1).invoke(arg2, arg1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    return arg2;
                case 20:
                    return o0;
            }
        }
    }
}
