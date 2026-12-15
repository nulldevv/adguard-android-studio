package lowered.androidx.core.graphics;

/** WeightTypefaceApi26.java (androidx.core.graphics.WeightTypefaceApi26) */
public final class WeightTypefaceApi26 {
    public static final String NATIVE_CREATE_FROM_TYPEFACE_WITH_EXACT_STYLE_METHOD = "nativeCreateFromTypefaceWithExactStyle";
    public static final String NATIVE_INSTANCE_FIELD = "native_instance";
    public static final String TAG = "WeightTypeface";
    /** Ljava/lang/reflect/Constructor; */
    public static Object sConstructor;
    /** Ljava/lang/reflect/Method; */
    public static Object sNativeCreateFromTypefaceWithExactStyle;
    /** Ljava/lang/reflect/Field; */
    public static Object sNativeInstance;
    /** Ljava/lang/Object; */
    public static Object sWeightCacheLock;
    /** Landroidx/collection/LongSparseArray; */
    public static Object sWeightTypefaceCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0;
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
                        o2 = "nativeCreateFromTypefaceWithExactStyle";
                        o3 = api.java.lang.Long.TYPE;
                        o4 = api.java.lang.Integer.TYPE;
                        o5 = api.java.lang.Boolean.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        o2 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o4);
                        i4 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i4);
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getDeclaredConstructor(o3);
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i4);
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
                case 6:
                    api.androidx.core.graphics.WeightTypefaceApi26.sNativeInstance = o1;
                    api.androidx.core.graphics.WeightTypefaceApi26.sNativeCreateFromTypefaceWithExactStyle = o2;
                    api.androidx.core.graphics.WeightTypefaceApi26.sConstructor = o0;
                    o0 = api.androidx.collection.LongSparseArray.$allocate();
                    i1 = 3;
                    ((api.androidx.collection.LongSparseArray) o0).$init(i1);
                    api.androidx.core.graphics.WeightTypefaceApi26.sWeightTypefaceCache = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    api.androidx.core.graphics.WeightTypefaceApi26.sWeightCacheLock = o0;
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
                        o1 = api.androidx.core.graphics.WeightTypefaceApi26.sConstructor;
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
        Object o1 = null, o4 = null;
        int i0 = 0, i5 = 0, iA0 = 0;
        long l2 = 0L, lA0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.WeightTypefaceApi26.isPrivateApiAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = arg2 << 1;
                    i0 = i0 | arg3;
                    o1 = api.androidx.core.graphics.WeightTypefaceApi26.sWeightCacheLock;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        l2 = api.androidx.core.graphics.WeightTypefaceApi26.getNativeInstance(arg1);
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi26.sWeightTypefaceCache;
                        o4 = ((api.androidx.collection.LongSparseArray) arg1).get(l2);
                        o4 = bridge.Runtime.cast(o4, api.android.util.SparseArray.class);
                        if (o4 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o4 = api.android.util.SparseArray.$allocate();
                        i5 = 4;
                        ((api.android.util.SparseArray) o4).$init(i5);
                        ((api.androidx.collection.LongSparseArray) arg1).put(l2, o4);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.android.util.SparseArray) o4).get(i0);
                        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Typeface.class);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o1);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        lA0 = api.androidx.core.graphics.WeightTypefaceApi26.nativeCreateFromTypefaceWithExactStyle(l2, arg2, arg3);
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi26.create(lA0);
                        ((api.android.util.SparseArray) o4).put(i0, arg1);
                        bridge.Runtime.unlock(o1);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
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
                        o0 = api.androidx.core.graphics.WeightTypefaceApi26.sNativeInstance;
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
                    o0 = api.androidx.core.graphics.WeightTypefaceApi26.sNativeInstance;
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
        Object o0 = null, oA0 = null, oA1 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.graphics.WeightTypefaceApi26.sNativeCreateFromTypefaceWithExactStyle;
                        oA0 = api.java.lang.Long.valueOf(arg1);
                        oA1 = api.java.lang.Integer.valueOf(arg2);
                        oA2 = api.java.lang.Boolean.valueOf(arg3);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0, (api.java.lang.Object) oA1, (api.java.lang.Object) oA2};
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
