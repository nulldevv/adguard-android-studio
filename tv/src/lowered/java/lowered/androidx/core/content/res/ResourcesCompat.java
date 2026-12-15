package lowered.androidx.core.content.res;

/** ResourcesCompat.java (androidx.core.content.res.ResourcesCompat) */
public final class ResourcesCompat {
    public static final int ID_NULL = 0;
    public static final String TAG = "ResourcesCompat";
    /** Ljava/lang/Object; */
    public static Object sColorStateCacheLock;
    /** Ljava/util/WeakHashMap; */
    public static Object sColorStateCaches;
    /** Ljava/lang/ThreadLocal; */
    public static Object sTempTypedValue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.core.content.res.ResourcesCompat.sTempTypedValue = o0;
        o0 = api.java.util.WeakHashMap.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.WeakHashMap) o0).$init(i1);
        api.androidx.core.content.res.ResourcesCompat.sColorStateCaches = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.content.res.ResourcesCompat.sColorStateCacheLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addColorStateListToCache(Landroidx/core/content/res/ResourcesCompat$ColorStateListCacheKey;ILandroid/content/res/ColorStateList;Landroid/content/res/Resources$Theme;)V */
    public static void addColorStateListToCache(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat.sColorStateCacheLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.core.content.res.ResourcesCompat.sColorStateCaches;
                        o2 = ((api.java.util.WeakHashMap) o1).get(arg1);
                        o2 = bridge.Runtime.cast(o2, api.android.util.SparseArray.class);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.util.SparseArray.$allocate();
                        ((api.android.util.SparseArray) o2).$init();
                        ((api.java.util.WeakHashMap) o1).put(arg1, o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry.$allocate();
                        arg1 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey) arg1).mResources;
                        arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                        ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry) o1).$init(arg3, arg1, arg4);
                        ((api.android.util.SparseArray) o2).append(arg2, o1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** clearCachesForTheme(Landroid/content/res/Resources$Theme;)V */
    public static void clearCachesForTheme(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat.sColorStateCacheLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.core.content.res.ResourcesCompat.sColorStateCaches;
                        o1 = ((api.java.util.WeakHashMap) o1).keySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey.class);
                        if (o2 == null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey) o2).mTheme;
                        i2 = ((api.android.content.res.Resources$Theme) arg1).$equals(o2);
                        if (i2 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Iterator) o1).remove();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getCachedColorStateList(Landroidx/core/content/res/ResourcesCompat$ColorStateListCacheKey;I)Landroid/content/res/ColorStateList; */
    public static Object getCachedColorStateList(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat.sColorStateCacheLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.core.content.res.ResourcesCompat.sColorStateCaches;
                        o1 = ((api.java.util.WeakHashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.android.util.SparseArray.class);
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.android.util.SparseArray) o1).size();
                        if (i2 <= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.android.util.SparseArray) o1).get(arg2);
                        o2 = bridge.Runtime.cast(o2, api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry.class);
                        if (o2 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry) o2).mConfiguration;
                        o4 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey) arg1).mResources;
                        o4 = ((api.android.content.res.Resources) o4).getConfiguration();
                        i3 = ((api.android.content.res.Configuration) o3).$equals(o4);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey) arg1).mTheme;
                        if (arg1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i3 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry) o2).mThemeHash;
                        if (i3 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        if (arg1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i3 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry) o2).mThemeHash;
                        iA0 = ((api.android.content.res.Resources$Theme) arg1).$hashCode();
                        if (i3 != iA0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheEntry) o2).mValue;
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        ((api.android.util.SparseArray) o1).remove(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(o0);
                        iA0 = 0;
                        arg1 = null;
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getCachedFont(Landroid/content/Context;I)Landroid/graphics/Typeface; */
    public static Object getCachedFont(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.Context) arg1).isRestricted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o2 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o2).$init();
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    i1 = arg2;
                    arg1 = api.androidx.core.content.res.ResourcesCompat.loadFont(o0, i1, o2, i3, o4, o5, i6, i7);
                    return arg1;
            }
        }
    }

    /** getColor(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)I */
    public static int getColor(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.content.res.ResourcesCompat$Api23Impl.getColor(arg1, arg2, arg3);
        return iA0;
    }

    /** getColorStateList(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList; */
    public static Object getColorStateList(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey.$allocate();
                    ((api.androidx.core.content.res.ResourcesCompat$ColorStateListCacheKey) o0).$init(arg1, arg3);
                    o1 = api.androidx.core.content.res.ResourcesCompat.getCachedColorStateList(o0, arg2);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o1 = api.androidx.core.content.res.ResourcesCompat.inflateColorStateList(arg1, arg2, arg3);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    api.androidx.core.content.res.ResourcesCompat.addColorStateListToCache(o0, arg2, o1, arg3);
                    return o1;
                case 4:
                    arg1 = api.androidx.core.content.res.ResourcesCompat$Api23Impl.getColorStateList(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** getDrawable(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = api.androidx.core.content.res.ResourcesCompat$Api21Impl.getDrawable(arg1, arg2, arg3);
        return arg1;
    }

    /** getDrawableForDensity(Landroid/content/res/Resources;IILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawableForDensity(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        arg1 = api.androidx.core.content.res.ResourcesCompat$Api21Impl.getDrawableForDensity(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getFloat(Landroid/content/res/Resources;I)F */
    public static float getFloat(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = Float.floatToRawIntBits(api.androidx.core.content.res.ResourcesCompat$Api29Impl.getFloat(arg1, arg2));
                    return Float.intBitsToFloat(iA0);
                case 2:
                    o0 = api.androidx.core.content.res.ResourcesCompat.getTypedValue();
                    i1 = 1;
                    ((api.android.content.res.Resources) arg1).getValue(arg2, o0, i1);
                    iA0 = ((api.android.util.TypedValue) o0).type;
                    i1 = 4;
                    if (iA0 != i1) { block = 4; continue; }
                case 3:
                    iA0 = Float.floatToRawIntBits(((api.android.util.TypedValue) o0).getFloat());
                    return Float.intBitsToFloat(iA0);
                case 4:
                    arg1 = api.android.content.res.Resources$NotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Resource ID #0x";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    oA1 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = " type #0x";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    arg2 = ((api.android.util.TypedValue) o0).type;
                    oA1 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = " is not valid";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.content.res.Resources$NotFoundException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getFont(Landroid/content/Context;I)Landroid/graphics/Typeface; */
    public static Object getFont(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.Context) arg1).isRestricted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o2 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o2).$init();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    i1 = arg2;
                    arg1 = api.androidx.core.content.res.ResourcesCompat.loadFont(o0, i1, o2, i3, o4, o5, i6, i7);
                    return arg1;
            }
        }
    }

    /** getFont(Landroid/content/Context;ILandroid/util/TypedValue;ILandroidx/core/content/res/ResourcesCompat$FontCallback;)Landroid/graphics/Typeface; */
    public static Object getFont$2(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.Context) arg1).isRestricted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    i1 = arg2;
                    o2 = arg3;
                    i3 = arg4;
                    o4 = arg5;
                    arg1 = api.androidx.core.content.res.ResourcesCompat.loadFont(o0, i1, o2, i3, o4, o5, i6, i7);
                    return arg1;
            }
        }
    }

    /** getFont(Landroid/content/Context;ILandroidx/core/content/res/ResourcesCompat$FontCallback;Landroid/os/Handler;)V */
    public static void getFont$3(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg3);
                    i0 = ((api.android.content.Context) arg1).isRestricted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = -4;
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) arg3).callbackFailAsync(iA0, arg4);
                    return;
                case 2:
                    o2 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o2).$init();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    i1 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    api.androidx.core.content.res.ResourcesCompat.loadFont(o0, i1, o2, i3, o4, o5, i6, i7);
                    return;
            }
        }
    }

    /** getTypedValue()Landroid/util/TypedValue; */
    public static Object getTypedValue() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat.sTempTypedValue;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.android.util.TypedValue.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o1).$init();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    return o1;
            }
        }
    }

    /** inflateColorStateList(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList; */
    public static Object inflateColorStateList(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.content.res.ResourcesCompat.isColorInt(arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    oA1 = ((api.android.content.res.Resources) arg1).getXml(arg2);
                case 3:
                    try {
                        arg1 = api.androidx.core.content.res.ColorStateListInflaterCompat.createFromXml(arg1, oA1, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    oA1 = "ResourcesCompat";
                    arg3 = "Failed to inflate ColorStateList, leaving it to the framework";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(oA1, arg3, arg1);
                    return o1;
            }
        }
    }

    /** isColorInt(Landroid/content/res/Resources;I)Z */
    public static int isColorInt(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.res.ResourcesCompat.getTypedValue();
                    i1 = 1;
                    ((api.android.content.res.Resources) arg1).getValue(arg2, o0, i1);
                    iA0 = ((api.android.util.TypedValue) o0).type;
                    arg2 = 28;
                    if (iA0 < arg2) { block = 3; continue; }
                case 1:
                    arg2 = 31;
                    if (iA0 > arg2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** loadFont(Landroid/content/Context;ILandroid/util/TypedValue;ILandroidx/core/content/res/ResourcesCompat$FontCallback;Landroid/os/Handler;ZZ)Landroid/graphics/Typeface; */
    public static Object loadFont(Object arg1, int arg2, Object arg3, int arg4, Object arg5, Object arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.android.content.Context) arg1).getResources();
                    i0 = 1;
                    i9 = arg2;
                    o2 = arg3;
                    ((api.android.content.res.Resources) o1).getValue(arg2, arg3, i0);
                    o0 = arg1;
                    i3 = arg2;
                    i4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    i7 = arg7;
                    i8 = arg8;
                    o0 = api.androidx.core.content.res.ResourcesCompat.loadFont(o0, o1, o2, i3, i4, o5, o6, i7, i8);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (arg5 != null) { block = 5; continue; }
                case 2:
                    if (arg8 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.android.content.res.Resources$NotFoundException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Font resource ID #0x";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " could not be retrieved.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.android.content.res.Resources$NotFoundException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    return o0;
            }
        }
    }

    /** loadFont(Landroid/content/Context;Landroid/content/res/Resources;Landroid/util/TypedValue;IILandroidx/core/content/res/ResourcesCompat$FontCallback;Landroid/os/Handler;ZZ)Landroid/graphics/Typeface; */
    public static Object loadFont$2(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i15 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg3;
                    i4 = arg4;
                    o11 = arg6;
                    o12 = arg7;
                    o13 = "ResourcesCompat";
                    o2 = ((api.android.util.TypedValue) o1).string;
                    if (o2 == null) { block = 33; continue; }
                case 1:
                    o14 = ((api.java.lang.CharSequence) o2).$toString();
                    o2 = "res/";
                    i2 = ((api.java.lang.String) o14).startsWith(o2);
                    i15 = 0;
                    o15 = null;
                    i10 = -3;
                    if (i2 != 0) { block = 5; continue; }
                case 2:
                    if (o11 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o11).callbackFailAsync(i10, o12);
                case 4:
                    return o15;
                case 5:
                    i2 = ((api.android.util.TypedValue) o1).assetCookie;
                    i7 = arg5;
                    o2 = api.androidx.core.graphics.TypefaceCompat.findFromCache(o0, i4, o14, i2, i7);
                    if (o2 == null) { block = 9; continue; }
                case 6:
                    if (o11 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o11).callbackSuccessAsync(o2, o12);
                case 8:
                    return o2;
                case 9:
                    if (arg9 == 0) { block = 11; continue; }
                case 10:
                    return o15;
                case 11:
                    try {
                        o2 = ((api.java.lang.String) o14).toLowerCase();
                        o3 = ".xml";
                        i2 = ((api.java.lang.String) o2).endsWith(o3);
                        if (i2 == 0) { block = 23; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        o2 = ((api.android.content.res.Resources) o0).getXml(i4);
                        o2 = api.androidx.core.content.res.FontResourcesParserCompat.parse(o2, o0);
                        if (o2 != null) { block = 18; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        o0 = "Failed to find font-family tag";
                        api.io.sentry.android.core.SentryLogcatAdapter.d(o13, o0);
                        if (o11 == null) { block = 17; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o11).callbackFailAsync(i10, o12);
                        block = 17; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = caughtError;
                        i15 = i10;
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        o0 = caughtError;
                        i15 = i10;
                        block = 29; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        return o15;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    try {
                        i6 = ((api.android.util.TypedValue) o1).assetCookie;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 19:
                    o1 = arg1;
                    o3 = arg2;
                    i4 = arg4;
                    o5 = o14;
                    i7 = arg5;
                    o8 = arg6;
                    o9 = arg7;
                    i15 = i10;
                    i10 = arg8;
                case 20:
                    try {
                        o0 = api.androidx.core.graphics.TypefaceCompat.createFromResourcesFamilyXml(o1, o2, o3, i4, o5, i6, i7, o8, o9, i10);
                        return o0;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o0 = caughtError;
                        block = 28; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 22:
                    try {
                        o0 = caughtError;
                        block = 29; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    try {
                        i15 = i10;
                        i5 = ((api.android.util.TypedValue) o1).assetCookie;
                        o1 = arg1;
                        o2 = arg2;
                        i3 = arg4;
                        o4 = o14;
                        i6 = arg5;
                        o0 = api.androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(o1, o2, i3, o4, i5, i6);
                        if (o11 == null) { block = 27; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 24:
                    try {
                        if (o0 == null) { block = 26; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 25:
                    try {
                        ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o11).callbackSuccessAsync(o0, o12);
                        block = 27; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 26:
                    try {
                        ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o11).callbackFailAsync(i15, o12);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 27:
                    return o0;
                case 28:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to read xml resource ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o14);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o13, o1, o0);
                    block = 30; continue;
                case 29:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to parse xml resource ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o14);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o13, o1, o0);
                case 30:
                    if (o11 == null) { block = 32; continue; }
                case 31:
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o11).callbackFailAsync(i15, o12);
                case 32:
                    i1 = 0;
                    o1 = null;
                    return o1;
                case 33:
                    o2 = api.android.content.res.Resources$NotFoundException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "Resource \"";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o0 = ((api.android.content.res.Resources) o0).getResourceName(i4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\" (";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = api.java.lang.Integer.toHexString(arg4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ") is not a Font: ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.android.content.res.Resources$NotFoundException) o2).$init(o0);
                    throw (Throwable) o2;
            }
        }
    }
}
