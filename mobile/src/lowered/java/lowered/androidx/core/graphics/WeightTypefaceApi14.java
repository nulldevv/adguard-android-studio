package lowered.androidx.core.graphics;

/** WeightTypefaceApi14.java (androidx.core.graphics.WeightTypefaceApi14) */
public final class WeightTypefaceApi14 {
    public static final String NATIVE_INSTANCE_FIELD = "native_instance";
    public static final String TAG = "WeightTypeface";
    /** Ljava/lang/reflect/Field; */
    public static Object sNativeInstance;
    /** Ljava/lang/Object; */
    public static Object sWeightCacheLock;
    /** Landroidx/collection/LongSparseArray; */
    public static Object sWeightTypefaceCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.graphics.Typeface.class;
                        o1 = "native_instance";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = "WeightTypeface";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o1, o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.core.graphics.WeightTypefaceApi14.sNativeInstance = o0;
                    o0 = api.androidx.collection.LongSparseArray.$allocate();
                    i1 = 3;
                    ((api.androidx.collection.LongSparseArray) o0).$init(i1);
                    api.androidx.core.graphics.WeightTypefaceApi14.sWeightTypefaceCache = o0;
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    api.androidx.core.graphics.WeightTypefaceApi14.sWeightCacheLock = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createWeightStyle(Landroidx/core/graphics/TypefaceCompatBaseImpl;Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object createWeightStyle(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, iA0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.WeightTypefaceApi14.isPrivateApiAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = arg4 << 1;
                    i0 = i0 | arg5;
                    o1 = api.androidx.core.graphics.WeightTypefaceApi14.sWeightCacheLock;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        l2 = api.androidx.core.graphics.WeightTypefaceApi14.getNativeInstance(arg3);
                        o4 = api.androidx.core.graphics.WeightTypefaceApi14.sWeightTypefaceCache;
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
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.android.util.SparseArray) o5).get(i0);
                        o2 = bridge.Runtime.cast(o2, api.android.graphics.Typeface.class);
                        if (o2 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o1);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi14.getBestFontFromFamily(arg1, arg2, arg3, arg4, arg5);
                        if (arg1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi14.platformTypefaceCreate(arg3, arg4, arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        ((api.android.util.SparseArray) o5).put(i0, arg1);
                        bridge.Runtime.unlock(o1);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getBestFontFromFamily(Landroidx/core/graphics/TypefaceCompatBaseImpl;Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object getBestFontFromFamily(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) arg1).getFontFamily(arg3);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o3 = ((api.android.content.Context) arg2).getResources();
                    o0 = arg1;
                    o1 = arg2;
                    i4 = arg4;
                    i5 = arg5;
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o0).createFromFontFamilyFilesResourceEntry(o1, o2, o3, i4, i5);
                    return arg1;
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
                        o0 = api.androidx.core.graphics.WeightTypefaceApi14.sNativeInstance;
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                        l0 = ((api.java.lang.Number) arg1).longValue();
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
                    o0 = api.androidx.core.graphics.WeightTypefaceApi14.sNativeInstance;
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

    /** platformTypefaceCreate(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object platformTypefaceCreate(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 600;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    arg2 = i2;
                    block = 3; continue;
                case 2:
                    arg2 = i1;
                case 3:
                    if (arg2 != 0) { block = 6; continue; }
                case 4:
                    if (arg3 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    if (arg2 != 0) { block = 8; continue; }
                case 7:
                    i1 = 2;
                    block = 11; continue;
                case 8:
                    if (arg3 != 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                    block = 11; continue;
                case 10:
                    i1 = 3;
                case 11:
                    arg1 = api.android.graphics.Typeface.create(arg1, i1);
                    return arg1;
            }
        }
    }
}
