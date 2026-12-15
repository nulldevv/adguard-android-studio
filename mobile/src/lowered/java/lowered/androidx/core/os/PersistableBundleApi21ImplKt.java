package lowered.androidx.core.os;

/** PersistableBundle.kt (androidx.core.os.PersistableBundleApi21ImplKt) */
public final class PersistableBundleApi21ImplKt {
    /** Landroidx/core/os/PersistableBundleApi21ImplKt; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.os.PersistableBundleApi21ImplKt.$allocate();
        ((api.androidx.core.os.PersistableBundleApi21ImplKt) o0).$init();
        api.androidx.core.os.PersistableBundleApi21ImplKt.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createPersistableBundle(I)Landroid/os/PersistableBundle; */
    public static Object createPersistableBundle(int capacity) throws Throwable {
        Object o0 = null;
        o0 = api.android.os.PersistableBundle.$allocate();
        ((api.android.os.PersistableBundle) o0).$init(capacity);
        return o0;
    }

    /** putValue(Landroid/os/PersistableBundle;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void putValue(Object persistableBundle, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                    ((api.android.os.BaseBundle) persistableBundle).putString(arg2, arg3);
                    block = 23; continue;
                case 2:
                    i0 = (arg3 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg3).booleanValue();
                    api.androidx.core.os.PersistableBundleApi22ImplKt.putBoolean(persistableBundle, arg2, iA2);
                    block = 23; continue;
                case 4:
                    i0 = (arg3 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg3).doubleValue());
                    ((api.android.os.BaseBundle) persistableBundle).putDouble(arg2, Double.longBitsToDouble(l0));
                    block = 23; continue;
                case 6:
                    i0 = (arg3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    iA2 = ((api.java.lang.Number) arg3).intValue();
                    ((api.android.os.BaseBundle) persistableBundle).putInt(arg2, iA2);
                    block = 23; continue;
                case 8:
                    i0 = (arg3 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Number.class);
                    l0 = ((api.java.lang.Number) arg3).longValue();
                    ((api.android.os.BaseBundle) persistableBundle).putLong(arg2, l0);
                    block = 23; continue;
                case 10:
                    i0 = (arg3 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    ((api.android.os.BaseBundle) persistableBundle).putString(arg2, arg3);
                    block = 23; continue;
                case 12:
                    i0 = (arg3 instanceof boolean[] ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg3 = bridge.Runtime.cast(arg3, boolean[].class);
                    api.androidx.core.os.PersistableBundleApi22ImplKt.putBooleanArray(persistableBundle, arg2, arg3);
                    block = 23; continue;
                case 14:
                    i0 = (arg3 instanceof double[] ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg3 = bridge.Runtime.cast(arg3, double[].class);
                    ((api.android.os.BaseBundle) persistableBundle).putDoubleArray(arg2, arg3);
                    block = 23; continue;
                case 16:
                    i0 = (arg3 instanceof int[] ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg3 = bridge.Runtime.cast(arg3, int[].class);
                    ((api.android.os.BaseBundle) persistableBundle).putIntArray(arg2, arg3);
                    block = 23; continue;
                case 18:
                    i0 = (arg3 instanceof long[] ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg3 = bridge.Runtime.cast(arg3, long[].class);
                    ((api.android.os.BaseBundle) persistableBundle).putLongArray(arg2, arg3);
                    block = 23; continue;
                case 20:
                    i0 = (arg3 instanceof api.java.lang.Object[] ? 1 : 0);
                    i1 = 34;
                    o2 = " for key \"";
                    if (i0 == 0) { block = 25; continue; }
                case 21:
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    o0 = ((api.java.lang.Class) o0).getComponentType();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o3 = api.java.lang.String.class;
                    i3 = ((api.java.lang.Class) o3).isAssignableFrom(o0);
                    if (i3 == 0) { block = 24; continue; }
                case 22:
                    o0 = "null cannot be cast to non-null type kotlin.Array<kotlin.String>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, o0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String[].class);
                    ((api.android.os.BaseBundle) persistableBundle).putStringArray(arg2, arg3);
                case 23:
                    return;
                case 24:
                    persistableBundle = ((api.java.lang.Class) o0).getCanonicalName();
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "Illegal value array type ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(persistableBundle);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    persistableBundle = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg3).$init(persistableBundle);
                    throw (Throwable) arg3;
                case 25:
                    persistableBundle = ((api.java.lang.Object) arg3).$getClass();
                    persistableBundle = ((api.java.lang.Class) persistableBundle).getCanonicalName();
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "Illegal value type ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(persistableBundle);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    persistableBundle = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg3).$init(persistableBundle);
                    throw (Throwable) arg3;
            }
        }
    }
}
