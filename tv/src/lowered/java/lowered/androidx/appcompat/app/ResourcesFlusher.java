package lowered.androidx.appcompat.app;

/** ResourcesFlusher.java (androidx.appcompat.app.ResourcesFlusher) */
public final class ResourcesFlusher {
    public static final String TAG = "ResourcesFlusher";
    /** Ljava/lang/reflect/Field; */
    public static Object sDrawableCacheField;
    public static boolean sDrawableCacheFieldFetched;
    /** Ljava/lang/reflect/Field; */
    public static Object sResourcesImplField;
    public static boolean sResourcesImplFieldFetched;
    /** Ljava/lang/Class; */
    public static Object sThemedResourceCacheClazz;
    public static boolean sThemedResourceCacheClazzFetched;
    /** Ljava/lang/reflect/Field; */
    public static Object sThemedResourceCache_mUnthemedEntriesField;
    public static boolean sThemedResourceCache_mUnthemedEntriesFieldFetched;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** flush(Landroid/content/res/Resources;)V */
    public static void flush(Object arg1) throws Throwable {
        return;
    }

    /** flushLollipops(Landroid/content/res/Resources;)V */
    public static void flushLollipops(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched;
                    o1 = "ResourcesFlusher";
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o2 = api.android.content.res.Resources.class;
                        o3 = "mDrawableCache";
                        o2 = ((api.java.lang.Class) o2).getDeclaredField(o3);
                        api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField = o2;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    o3 = "Could not retrieve Resources#mDrawableCache field";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o3, o2);
                case 5:
                    api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched = i0;
                case 6:
                    o0 = api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField;
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    o0 = "Could not retrieve value from Resources#mDrawableCache";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    ((api.java.util.Map) arg1).clear();
                case 12:
                    return;
            }
        }
    }

    /** flushMarshmallows(Landroid/content/res/Resources;)V */
    public static void flushMarshmallows(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched;
                    o1 = "ResourcesFlusher";
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o2 = api.android.content.res.Resources.class;
                        o3 = "mDrawableCache";
                        o2 = ((api.java.lang.Class) o2).getDeclaredField(o3);
                        api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField = o2;
                        ((api.java.lang.reflect.AccessibleObject) o2).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    o3 = "Could not retrieve Resources#mDrawableCache field";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o3, o2);
                case 5:
                    api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched = i0;
                case 6:
                    o0 = api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = caughtError;
                    o0 = "Could not retrieve value from Resources#mDrawableCache";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                case 10:
                    iA0 = 0;
                    arg1 = null;
                case 11:
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    api.androidx.appcompat.app.ResourcesFlusher.flushThemedResourcesCache(arg1);
                    return;
            }
        }
    }

    /** flushNougats(Landroid/content/res/Resources;)V */
    public static void flushNougats(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.app.ResourcesFlusher.sResourcesImplFieldFetched;
                    o1 = "ResourcesFlusher";
                    i2 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = api.android.content.res.Resources.class;
                        o3 = "mResourcesImpl";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o3);
                        api.androidx.appcompat.app.ResourcesFlusher.sResourcesImplField = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o3 = "Could not retrieve Resources#mResourcesImpl field";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o3, o0);
                case 4:
                    api.androidx.appcompat.app.ResourcesFlusher.sResourcesImplFieldFetched = i2;
                case 5:
                    o0 = api.androidx.appcompat.app.ResourcesFlusher.sResourcesImplField;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i3 = 0;
                    o3 = null;
                case 8:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = caughtError;
                    o0 = "Could not retrieve value from Resources#mResourcesImpl";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                    arg1 = o3;
                case 11:
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    i0 = api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched;
                    if (i0 != 0) { block = 18; continue; }
                case 14:
                    try {
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        o4 = "mDrawableCache";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o4);
                        api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = caughtError;
                    o4 = "Could not retrieve ResourcesImpl#mDrawableCache field";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o4, o0);
                case 17:
                    api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheFieldFetched = i2;
                case 18:
                    o0 = api.androidx.appcompat.app.ResourcesFlusher.sDrawableCacheField;
                    if (o0 == null) { block = 22; continue; }
                case 19:
                    try {
                        o3 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    arg1 = caughtError;
                    o0 = "Could not retrieve value from ResourcesImpl#mDrawableCache";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                case 22:
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    api.androidx.appcompat.app.ResourcesFlusher.flushThemedResourcesCache(o3);
                case 24:
                    return;
            }
        }
    }

    /** flushThemedResourcesCache(Ljava/lang/Object;)V */
    public static void flushThemedResourcesCache(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazzFetched;
                    i1 = 1;
                    o2 = "ResourcesFlusher";
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    try {
                        o0 = "android.content.res.ThemedResourceCache";
                        o0 = api.java.lang.Class.forName(o0);
                        api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazz = o0;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o3 = "Could not find ThemedResourceCache class";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o0);
                case 4:
                    api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazzFetched = i1;
                case 5:
                    o0 = api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCacheClazz;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i3 = api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesFieldFetched;
                    if (i3 != 0) { block = 12; continue; }
                case 8:
                    try {
                        o3 = "mUnthemedEntries";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o3);
                        api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesField = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                    o3 = "Could not retrieve ThemedResourceCache#mUnthemedEntries field";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o3, o0);
                case 11:
                    api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesFieldFetched = i1;
                case 12:
                    o0 = api.androidx.appcompat.app.ResourcesFlusher.sThemedResourceCache_mUnthemedEntriesField;
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    try {
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.util.LongSparseArray.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    arg1 = caughtError;
                    o0 = "Could not retrieve value from ThemedResourceCache#mUnthemedEntries";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 17:
                    if (arg1 == null) { block = 19; continue; }
                case 18:
                    ((api.android.util.LongSparseArray) arg1).clear();
                case 19:
                    return;
            }
        }
    }
}
