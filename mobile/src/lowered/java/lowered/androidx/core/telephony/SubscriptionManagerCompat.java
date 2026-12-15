package lowered.androidx.core.telephony;

/** SubscriptionManagerCompat.java (androidx.core.telephony.SubscriptionManagerCompat) */
public final class SubscriptionManagerCompat {
    /** Ljava/lang/reflect/Method; */
    public static Object sGetSlotIndexMethod;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getSlotIndex(I)I */
    public static int getSlotIndex(int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.telephony.SubscriptionManagerCompat$Api29Impl.getSlotIndex(arg1);
                    return arg1;
                case 4:
                    try {
                        o1 = api.androidx.core.telephony.SubscriptionManagerCompat.sGetSlotIndexMethod;
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = api.android.telephony.SubscriptionManager.class;
                        o2 = "getSlotIndex";
                        o3 = api.java.lang.Integer.TYPE;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                        api.androidx.core.telephony.SubscriptionManagerCompat.sGetSlotIndexMethod = o1;
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.core.telephony.SubscriptionManagerCompat.sGetSlotIndexMethod;
                        oA0 = api.java.lang.Integer.valueOf(arg1);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                        i2 = 0;
                        o2 = null;
                        oA0 = ((api.java.lang.reflect.Method) o1).invoke(o2, oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.Integer.class);
                        if (oA0 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.java.lang.Integer) oA0).intValue();
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    return i0;
            }
        }
    }
}
