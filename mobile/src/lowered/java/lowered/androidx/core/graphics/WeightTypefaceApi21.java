package lowered.androidx.core.graphics;

/** WeightTypefaceApi21.java (androidx.core.graphics.WeightTypefaceApi21) */
public final class WeightTypefaceApi21 {
    public static final String NATIVE_CREATE_FROM_TYPEFACE_METHOD = "nativeCreateFromTypeface";
    public static final String NATIVE_CREATE_WEIGHT_ALIAS_METHOD = "nativeCreateWeightAlias";
    public static final String NATIVE_INSTANCE_FIELD = "native_instance";
    public static final String TAG = "WeightTypeface";
    /** Ljava/lang/reflect/Constructor; */
    public static Object sConstructor;
    /** Ljava/lang/reflect/Method; */
    public static Object sNativeCreateFromTypeface;
    /** Ljava/lang/reflect/Method; */
    public static Object sNativeCreateWeightAlias;
    /** Ljava/lang/reflect/Field; */
    public static Object sNativeInstance;
    /** Ljava/lang/Object; */
    public static Object sWeightCacheLock;
    /** Landroidx/collection/LongSparseArray; */
    public static Object sWeightTypefaceCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Typeface.class;
                case 1:
                    try {
                        o1 = "native_instance";
                        o1 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        o2 = "nativeCreateFromTypeface";
                        o3 = api.java.lang.Long.TYPE;
                        o4 = api.java.lang.Integer.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        o2 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o5);
                        i5 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i5);
                        o6 = "nativeCreateWeightAlias";
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        o4 = ((api.java.lang.Class) o0).getDeclaredMethod(o6, o4);
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i5);
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getDeclaredConstructor(o3);
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i5);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                case 5:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = "WeightTypeface";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o1, o0);
                    i1 = 0;
                    o1 = null;
                    o0 = o1;
                    o2 = o0;
                    o4 = o2;
                case 6:
                    api.androidx.core.graphics.WeightTypefaceApi21.sNativeInstance = o1;
                    api.androidx.core.graphics.WeightTypefaceApi21.sNativeCreateFromTypeface = o2;
                    api.androidx.core.graphics.WeightTypefaceApi21.sNativeCreateWeightAlias = o4;
                    api.androidx.core.graphics.WeightTypefaceApi21.sConstructor = o0;
                    o0 = api.androidx.collection.LongSparseArray.$allocate();
                    i1 = 3;
                    ((api.androidx.collection.LongSparseArray) o0).$init(i1);
                    api.androidx.core.graphics.WeightTypefaceApi21.sWeightTypefaceCache = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    api.androidx.core.graphics.WeightTypefaceApi21.sWeightCacheLock = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** create(J)Landroid/graphics/Typeface; */
    public static Object create(long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.core.graphics.WeightTypefaceApi21.sConstructor;
                        oA0 = api.java.lang.Long.valueOf(arg1);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                        oA0 = ((api.java.lang.reflect.Constructor) o1).newInstance(oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.android.graphics.Typeface.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return oA0;
                case 3:
                    return o0;
            }
        }
    }

    /** createWeightStyle(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object createWeightStyle(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, iA0 = 0;
        long l2 = 0L, lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.WeightTypefaceApi21.isPrivateApiAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = arg2 << 1;
                    i0 = i0 | arg3;
                    o1 = api.androidx.core.graphics.WeightTypefaceApi21.sWeightCacheLock;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        l2 = api.androidx.core.graphics.WeightTypefaceApi21.getNativeInstance(arg1);
                        o4 = api.androidx.core.graphics.WeightTypefaceApi21.sWeightTypefaceCache;
                        o5 = ((api.androidx.collection.LongSparseArray) o4).get(l2);
                        o5 = bridge.Runtime.cast(o5, api.android.util.SparseArray.class);
                        if (o5 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o5 = api.android.util.SparseArray.$allocate();
                        i6 = 4;
                        ((api.android.util.SparseArray) o5).$init(i6);
                        ((api.androidx.collection.LongSparseArray) o4).put(l2, o5);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.android.util.SparseArray) o5).get(i0);
                        o4 = bridge.Runtime.cast(o4, api.android.graphics.Typeface.class);
                        if (o4 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o1);
                        return o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        iA0 = ((api.android.graphics.Typeface) arg1).isItalic();
                        if (arg3 != iA0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        lA0 = api.androidx.core.graphics.WeightTypefaceApi21.nativeCreateWeightAlias(l2, arg2);
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi21.create(lA0);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        lA0 = api.androidx.core.graphics.WeightTypefaceApi21.nativeCreateFromTypefaceWithExactStyle(l2, arg2, arg3);
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi21.create(lA0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        ((api.android.util.SparseArray) o5).put(i0, arg1);
                        bridge.Runtime.unlock(o1);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getNativeInstance(Landroid/graphics/Typeface;)J */
    public static long getNativeInstance(Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.graphics.WeightTypefaceApi21.sNativeInstance;
                        l0 = ((api.java.lang.reflect.Field) o0).getLong(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return l0;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isPrivateApiAvailable()Z */
    public static int isPrivateApiAvailable() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.WeightTypefaceApi21.sNativeInstance;
                    if (o0 == null) { block = 2; continue; }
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

    /** nativeCreateFromTypefaceWithExactStyle(JIZ)J */
    public static long nativeCreateFromTypefaceWithExactStyle(long arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 2;
                    block = 3; continue;
                case 2:
                    arg3 = 0;
                    oA3 = null;
                case 3:
                    try {
                        o0 = api.androidx.core.graphics.WeightTypefaceApi21.sNativeCreateFromTypeface;
                        oA0 = api.java.lang.Long.valueOf(arg1);
                        oA1 = api.java.lang.Integer.valueOf(arg3);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) oA1};
                        iA1 = 0;
                        oA1 = null;
                        oA0 = ((api.java.lang.reflect.Method) o0).invoke(oA1, oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.Long.class);
                        ((api.java.lang.Long) oA0).longValue();
                        oA3 = api.androidx.core.graphics.WeightTypefaceApi21.sNativeCreateWeightAlias;
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) oA2};
                        oA0 = ((api.java.lang.reflect.Method) oA3).invoke(oA1, oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.Long.class);
                        arg1 = ((api.java.lang.Long) oA0).longValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    oA0 = caughtError;
                    block = 7; continue;
                case 6:
                    oA0 = caughtError;
                    block = 8; continue;
                case 7:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA1).$init$2(oA0);
                    throw (Throwable) oA1;
                case 8:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA1).$init$2(oA0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** nativeCreateWeightAlias(JI)J */
    public static long nativeCreateWeightAlias(long arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.graphics.WeightTypefaceApi21.sNativeCreateWeightAlias;
                        oA0 = api.java.lang.Long.valueOf(arg1);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) oA1};
                        iA1 = 0;
                        oA1 = null;
                        oA0 = ((api.java.lang.reflect.Method) o0).invoke(oA1, oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.java.lang.Long.class);
                        arg1 = ((api.java.lang.Long) oA0).longValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    oA0 = caughtError;
                    block = 4; continue;
                case 3:
                    oA0 = caughtError;
                    block = 5; continue;
                case 4:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA1).$init$2(oA0);
                    throw (Throwable) oA1;
                case 5:
                    oA1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) oA1).$init$2(oA0);
                    throw (Throwable) oA1;
            }
        }
    }
}
