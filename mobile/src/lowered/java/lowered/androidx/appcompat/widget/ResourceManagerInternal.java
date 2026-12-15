package lowered.androidx.appcompat.widget;

/** ResourceManagerInternal.java (androidx.appcompat.widget.ResourceManagerInternal) */
public final class ResourceManagerInternal {
    /** Landroidx/appcompat/widget/ResourceManagerInternal$ColorFilterLruCache; */
    public static Object COLOR_FILTER_CACHE;
    public static final boolean DEBUG = false;
    /** Landroid/graphics/PorterDuff$Mode; */
    public static Object DEFAULT_MODE;
    /** Landroidx/appcompat/widget/ResourceManagerInternal; */
    public static Object INSTANCE;
    public static final String PLATFORM_VD_CLAZZ = "android.graphics.drawable.VectorDrawable";
    public static final String SKIP_DRAWABLE_TAG = "appcompat_skip_skip";
    public static final String TAG = "ResourceManagerInternal";
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mDelegates;
    /** Ljava/util/WeakHashMap; */
    public Object mDrawableCaches;
    public boolean mHasCheckedVectorDrawableSetup;
    /** Landroidx/appcompat/widget/ResourceManagerInternal$ResourceManagerHooks; */
    public Object mHooks;
    /** Landroidx/collection/SparseArrayCompat; */
    public Object mKnownDrawableIdTags;
    /** Ljava/util/WeakHashMap; */
    public Object mTintLists;
    /** Landroid/util/TypedValue; */
    public Object mTypedValue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        api.androidx.appcompat.widget.ResourceManagerInternal.DEFAULT_MODE = o0;
        o0 = api.androidx.appcompat.widget.ResourceManagerInternal$ColorFilterLruCache.$allocate();
        i1 = 6;
        ((api.androidx.appcompat.widget.ResourceManagerInternal$ColorFilterLruCache) o0).$init(i1);
        api.androidx.appcompat.widget.ResourceManagerInternal.COLOR_FILTER_CACHE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.WeakHashMap.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.WeakHashMap) o0).$init(i1);
        ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDrawableCaches = o0;
        return;
    }

    /** addDelegate(Ljava/lang/String;Landroidx/appcompat/widget/ResourceManagerInternal$InflateDelegate;)V */
    public static void addDelegate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDelegates;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) o0).$init();
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDelegates = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDelegates;
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** addDrawableToCache(Landroid/content/Context;JLandroid/graphics/drawable/Drawable;)Z */
    public static int addDrawableToCache(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg3 = ((api.android.graphics.drawable.Drawable) arg3).getConstantState();
                        if (arg3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDrawableCaches;
                        o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.androidx.collection.LongSparseArray.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.collection.LongSparseArray.$allocate();
                        ((api.androidx.collection.LongSparseArray) o0).$init();
                        o1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDrawableCaches;
                        ((api.java.util.WeakHashMap) o1).put(arg1, o0);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) arg1).$init(arg3);
                        ((api.androidx.collection.LongSparseArray) o0).put(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    iA1 = 1;
                    return iA1;
                case 7:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addTintListToCache(Landroid/content/Context;ILandroid/content/res/ColorStateList;)V */
    public static void addTintListToCache(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTintLists;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o0).$init();
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTintLists = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTintLists;
                    o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.collection.SparseArrayCompat.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.collection.SparseArrayCompat.$allocate();
                    ((api.androidx.collection.SparseArrayCompat) o0).$init();
                    o1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTintLists;
                    ((api.java.util.WeakHashMap) o1).put(arg1, o0);
                case 4:
                    ((api.androidx.collection.SparseArrayCompat) o0).append(arg2, arg3);
                    return;
            }
        }
    }

    /** checkVectorDrawableSetup(Landroid/content/Context;)V */
    public static void checkVectorDrawableSetup(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHasCheckedVectorDrawableSetup;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHasCheckedVectorDrawableSetup = i0;
                    i0 = api.androidx.appcompat.resources.R$drawable.abc_vector_test;
                    arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getDrawable(arg1, i0);
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    iA1 = api.androidx.appcompat.widget.ResourceManagerInternal.isVectorDrawable(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHasCheckedVectorDrawableSetup = iA1;
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createCacheKey(Landroid/util/TypedValue;)J */
    public static long createCacheKey(Object arg1) throws Throwable {
        int i0 = 0, i2 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = ((api.android.util.TypedValue) arg1).assetCookie;
        l0 = (long) i0;
        i2 = 32;
        l0 = l0 << i2;
        iA0 = ((api.android.util.TypedValue) arg1).data;
        l2 = (long) iA0;
        l0 = l0 | l2;
        return l0;
    }

    /** createDrawableIfNeeded(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object createDrawableIfNeeded(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTypedValue;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTypedValue = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTypedValue;
                    o1 = ((api.android.content.Context) arg1).getResources();
                    i2 = 1;
                    ((api.android.content.res.Resources) o1).getValue(arg2, o0, i2);
                    l1 = api.androidx.appcompat.widget.ResourceManagerInternal.createCacheKey(o0);
                    o3 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getCachedDrawable(arg1, l1);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    o3 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHooks;
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    arg2 = 0;
                    oA2 = null;
                    block = 7; continue;
                case 6:
                    oA2 = ((api.androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks) o3).createDrawableFor(self, arg1, arg2);
                case 7:
                    if (oA2 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.android.util.TypedValue) o0).changingConfigurations;
                    ((api.android.graphics.drawable.Drawable) oA2).setChangingConfigurations(i0);
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).addDrawableToCache(arg1, l1, oA2);
                case 9:
                    return oA2;
            }
        }
    }

    /** createTintFilter(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;[I)Landroid/graphics/PorterDuffColorFilter; */
    public static Object createTintFilter(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.android.content.res.ColorStateList) arg1).getColorForState(arg3, i0);
                    arg1 = api.androidx.appcompat.widget.ResourceManagerInternal.getPorterDuffColorFilter(iA0, arg2);
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** get()Landroidx/appcompat/widget/ResourceManagerInternal; */
    public static Object get() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ResourceManagerInternal.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.widget.ResourceManagerInternal.INSTANCE;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.appcompat.widget.ResourceManagerInternal.$allocate();
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) o1).$init();
                        api.androidx.appcompat.widget.ResourceManagerInternal.INSTANCE = o1;
                        api.androidx.appcompat.widget.ResourceManagerInternal.installDefaultInflateDelegates(o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.appcompat.widget.ResourceManagerInternal.INSTANCE;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** getCachedDrawable(Landroid/content/Context;J)Landroid/graphics/drawable/Drawable; */
    public static Object getCachedDrawable(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDrawableCaches;
                        o0 = ((api.java.util.WeakHashMap) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.androidx.collection.LongSparseArray.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 4:
                    try {
                        o2 = ((api.androidx.collection.LongSparseArray) o0).get(arg2);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                        if (o2 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.java.lang.ref.Reference) o2).get();
                        o2 = bridge.Runtime.cast(o2, api.android.graphics.drawable.Drawable$ConstantState.class);
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) o2).newDrawable(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 8:
                    arg1 = caughtError;
                    block = 11; continue;
                case 9:
                    try {
                        ((api.androidx.collection.LongSparseArray) o0).remove(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 11:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getPorterDuffColorFilter(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter; */
    public static Object getPorterDuffColorFilter(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ResourceManagerInternal.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.widget.ResourceManagerInternal.COLOR_FILTER_CACHE;
                        o2 = ((api.androidx.appcompat.widget.ResourceManagerInternal$ColorFilterLruCache) o1).get(arg1, arg2);
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o2 = api.android.graphics.PorterDuffColorFilter.$allocate();
                        ((api.android.graphics.PorterDuffColorFilter) o2).$init(arg1, arg2);
                        ((api.androidx.appcompat.widget.ResourceManagerInternal$ColorFilterLruCache) o1).put(arg1, arg2, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA0 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** getTintListFromCache(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object getTintListFromCache(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTintLists;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.util.WeakHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.collection.SparseArrayCompat.class);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.collection.SparseArrayCompat) arg1).get(arg2);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.content.res.ColorStateList.class);
                case 3:
                    return o1;
            }
        }
    }

    /** installDefaultInflateDelegates(Landroidx/appcompat/widget/ResourceManagerInternal;)V */
    public static void installDefaultInflateDelegates(Object arg1) throws Throwable {
        return;
    }

    /** isVectorDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int isVectorDrawable(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = "android.graphics.drawable.VectorDrawable";
                    iA0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** loadDrawableFromDelegates(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object loadDrawableFromDelegates(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDelegates;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 29; continue; }
                case 1:
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).isEmpty();
                    if (i0 != 0) { block = 29; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mKnownDrawableIdTags;
                    o2 = "appcompat_skip_skip";
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.collection.SparseArrayCompat) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i3 = ((api.java.lang.String) o2).$equals(o0);
                    if (i3 != 0) { block = 6; continue; }
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDelegates;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o3).get(o0);
                    if (o0 != null) { block = 8; continue; }
                case 6:
                    return o1;
                case 7:
                    o0 = api.androidx.collection.SparseArrayCompat.$allocate();
                    ((api.androidx.collection.SparseArrayCompat) o0).$init();
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mKnownDrawableIdTags = o0;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTypedValue;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTypedValue = o0;
                case 10:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mTypedValue;
                    o1 = ((api.android.content.Context) arg1).getResources();
                    i3 = 1;
                    ((api.android.content.res.Resources) o1).getValue(arg2, o0, i3);
                    l4 = api.androidx.appcompat.widget.ResourceManagerInternal.createCacheKey(o0);
                    o6 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getCachedDrawable(arg1, l4);
                    if (o6 == null) { block = 12; continue; }
                case 11:
                    return o6;
                case 12:
                    o7 = ((api.android.util.TypedValue) o0).string;
                    if (o7 == null) { block = 26; continue; }
                case 13:
                    o7 = ((api.java.lang.CharSequence) o7).$toString();
                    o8 = ".xml";
                    i7 = ((api.java.lang.String) o7).endsWith(o8);
                    if (i7 == 0) { block = 26; continue; }
                case 14:
                    try {
                        o1 = ((api.android.content.res.Resources) o1).getXml(arg2);
                        o7 = api.android.util.Xml.asAttributeSet(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 15:
                    try {
                        i8 = ((api.org.xmlpull.v1.XmlPullParser) o1).next();
                        i9 = 2;
                        if (i8 == i9) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 16:
                    try {
                        if (i8 == i3) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 17:
                    try {
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 18:
                    try {
                        if (i8 != i9) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 19:
                    try {
                        o3 = ((api.org.xmlpull.v1.XmlPullParser) o1).getName();
                        o8 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mKnownDrawableIdTags;
                        ((api.androidx.collection.SparseArrayCompat) o8).append(arg2, o3);
                        o8 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDelegates;
                        o3 = ((api.androidx.collection.SimpleArrayMap) o8).get(o3);
                        o3 = bridge.Runtime.cast(o3, api.androidx.appcompat.widget.ResourceManagerInternal$InflateDelegate.class);
                        if (o3 == null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    try {
                        o8 = ((api.android.content.Context) arg1).getTheme();
                        o6 = ((api.androidx.appcompat.widget.ResourceManagerInternal$InflateDelegate) o3).createFromXmlInner(arg1, o1, o7, o8);
                        block = 22; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        arg1 = caughtError;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 22:
                    try {
                        if (o6 == null) { block = 26; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    try {
                        i0 = ((api.android.util.TypedValue) o0).changingConfigurations;
                        ((api.android.graphics.drawable.Drawable) o6).setChangingConfigurations(i0);
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) self).addDrawableToCache(arg1, l4, o6);
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 24:
                    try {
                        arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        o0 = "No start tag found";
                        ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 25:
                    o0 = "ResourceManagerInternal";
                    o1 = "Exception while inflating drawable";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o1, arg1);
                case 26:
                    if (o6 != null) { block = 28; continue; }
                case 27:
                    arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mKnownDrawableIdTags;
                    ((api.androidx.collection.SparseArrayCompat) arg1).append(arg2, o2);
                case 28:
                    return o6;
                case 29:
                    return o1;
            }
        }
    }

    /** tintDrawable(Landroid/content/Context;IZLandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object tintDrawable(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getTintList(arg1, arg2);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg4).mutate();
                    arg4 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg4, o0);
                    arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getTintMode(arg2);
                    if (arg1 == null) { block = 9; continue; }
                case 2:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(arg4, arg1);
                    block = 9; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHooks;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks) o0).tintDrawable(arg1, arg2, arg4);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    iA1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).tintDrawableUsingColorFilter(arg1, arg2, arg4);
                    if (iA1 != 0) { block = 9; continue; }
                case 7:
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    iA4 = 0;
                    arg4 = null;
                case 9:
                    return arg4;
            }
        }
    }

    /** tintDrawable(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/TintInfo;[I)V */
    public static void tintDrawable$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getState();
                    o1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    if (o1 != arg1) { block = 16; continue; }
                case 1:
                    i1 = (arg1 instanceof api.android.graphics.drawable.LayerDrawable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o1 = new int[i1];
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o1);
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 4:
                    i0 = ((api.androidx.appcompat.widget.TintInfo) arg2).mHasTintList;
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    i1 = ((api.androidx.appcompat.widget.TintInfo) arg2).mHasTintMode;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.android.graphics.drawable.Drawable) arg1).clearColorFilter();
                    block = 15; continue;
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.appcompat.widget.TintInfo) arg2).mTintList;
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    i1 = ((api.androidx.appcompat.widget.TintInfo) arg2).mHasTintMode;
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    arg2 = ((api.androidx.appcompat.widget.TintInfo) arg2).mTintMode;
                    block = 14; continue;
                case 13:
                    arg2 = api.androidx.appcompat.widget.ResourceManagerInternal.DEFAULT_MODE;
                case 14:
                    arg2 = api.androidx.appcompat.widget.ResourceManagerInternal.createTintFilter(o0, arg2, arg3);
                    ((api.android.graphics.drawable.Drawable) arg1).setColorFilter(arg2);
                case 15:
                    return;
                case 16:
                    arg1 = "ResourceManagerInternal";
                    arg2 = "Mutated drawable is not the same instance as the input.";
                    api.android.util.Log.d(arg1, arg2);
                    return;
            }
        }
    }

    /** getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getDrawable(arg1, arg2, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getDrawable(Landroid/content/Context;IZ)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) self).checkVectorDrawableSetup(arg1);
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).loadDrawableFromDelegates(arg1, arg2);
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).createDrawableIfNeeded(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = api.androidx.core.content.ContextCompat.getDrawable(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).tintDrawable(arg1, arg2, arg3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        api.androidx.appcompat.widget.DrawableUtils.fixDrawable(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 11:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTintList(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object getTintList(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).getTintListFromCache(arg1, arg2);
                        if (o0 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHooks;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks) o0).getTintListForDrawableRes(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        if (o0 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) self).addTintListToCache(arg1, arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    block = 10; continue;
                case 9:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTintMode(I)Landroid/graphics/PorterDuff$Mode; */
    public static Object getTintMode(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHooks;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    oA1 = ((api.androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks) o0).getTintModeForDrawableRes(arg1);
                case 3:
                    return oA1;
            }
        }
    }

    /** onConfigurationChanged(Landroid/content/Context;)V */
    public static void onConfigurationChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mDrawableCaches;
                        arg1 = ((api.java.util.WeakHashMap) o0).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.collection.LongSparseArray.class);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.collection.LongSparseArray) arg1).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onDrawableLoadedFromResources(Landroid/content/Context;Landroidx/appcompat/widget/VectorEnabledTintResources;I)Landroid/graphics/drawable/Drawable; */
    public static Object onDrawableLoadedFromResources(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).loadDrawableFromDelegates(arg1, arg3);
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.appcompat.widget.ResourcesWrapper) arg2).getDrawableCanonical(arg3);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        iA2 = 0;
                        arg2 = null;
                        arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).tintDrawable(arg1, arg3, iA2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 7:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setHooks(Landroidx/appcompat/widget/ResourceManagerInternal$ResourceManagerHooks;)V */
    public static void setHooks(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHooks = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** tintDrawableUsingColorFilter(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;)Z */
    public static int tintDrawableUsingColorFilter(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ResourceManagerInternal) self).mHooks;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.widget.ResourceManagerInternal$ResourceManagerHooks) o0).tintDrawableUsingColorFilter(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
