package lowered.androidx.core.telephony;

/** TelephonyManagerCompat.java (androidx.core.telephony.TelephonyManagerCompat) */
public final class TelephonyManagerCompat {
    /** Ljava/lang/reflect/Method; */
    public static Object sGetDeviceIdMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object sGetSubIdMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getImei(Landroid/telephony/TelephonyManager;)Ljava/lang/String; */
    public static Object getImei(Object arg1) throws Throwable {
        arg1 = api.androidx.core.telephony.TelephonyManagerCompat$Api26Impl.getImei(arg1);
        return arg1;
    }

    /** getSubscriptionId(Landroid/telephony/TelephonyManager;)I */
    public static int getSubscriptionId(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.telephony.TelephonyManagerCompat$Api30Impl.getSubscriptionId(arg1);
                    return iA0;
                case 2:
                    try {
                        o0 = api.androidx.core.telephony.TelephonyManagerCompat.sGetSubIdMethod;
                        i1 = 0;
                        o1 = null;
                        if (o0 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o0 = api.android.telephony.TelephonyManager.class;
                        o2 = "getSubId";
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o1);
                        api.androidx.core.telephony.TelephonyManagerCompat.sGetSubIdMethod = o0;
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.core.telephony.TelephonyManagerCompat.sGetSubIdMethod;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.java.lang.Integer) arg1).intValue();
                        i1 = -1;
                        if (i0 == i1) { block = 8; continue; }
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        iA0 = ((api.java.lang.Integer) arg1).intValue();
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return iA0;
                case 8:
                    iA0 = 0x7fffffff;
                    return iA0;
            }
        }
    }
}
