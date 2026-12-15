package lowered.androidx.appcompat.widget;

/** TintContextWrapper.java (androidx.appcompat.widget.TintContextWrapper) */
public final class TintContextWrapper {
    /** Ljava/lang/Object; */
    public static Object CACHE_LOCK;
    /** Ljava/util/ArrayList; */
    public static Object sCache;
    /** Landroid/content/res/Resources; */
    public Object mResources;
    /** Landroid/content/res/Resources$Theme; */
    public Object mTheme;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.appcompat.widget.TintContextWrapper.CACHE_LOCK = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.content.ContextWrapper) self).$init(arg1);
                    i0 = api.androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.VectorEnabledTintResources.$allocate();
                    o1 = ((api.android.content.Context) arg1).getResources();
                    ((api.androidx.appcompat.widget.VectorEnabledTintResources) o0).$init(self, o1);
                    ((api.androidx.appcompat.widget.TintContextWrapper) self).mResources = o0;
                    o0 = ((api.android.content.res.Resources) o0).newTheme();
                    ((api.androidx.appcompat.widget.TintContextWrapper) self).mTheme = o0;
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    ((api.android.content.res.Resources$Theme) o0).setTo(arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.appcompat.widget.TintResources.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    ((api.androidx.appcompat.widget.TintResources) o0).$init(self, arg1);
                    ((api.androidx.appcompat.widget.TintContextWrapper) self).mResources = o0;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.widget.TintContextWrapper) self).mTheme = arg1;
                case 3:
                    return;
            }
        }
    }

    /** shouldWrap(Landroid/content/Context;)Z */
    public static int shouldWrap(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.TintContextWrapper ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.content.Context) arg1).getResources();
                    i0 = (o0 instanceof api.androidx.appcompat.widget.TintResources ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    iA0 = (arg1 instanceof api.androidx.appcompat.widget.VectorEnabledTintResources ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = api.androidx.appcompat.widget.VectorEnabledTintResources.shouldBeUsed();
                    return iA0;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** wrap(Landroid/content/Context;)Landroid/content/Context; */
    public static Object wrap(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.TintContextWrapper.shouldWrap(arg1);
                    if (i0 == 0) { block = 23; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintContextWrapper.CACHE_LOCK;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.androidx.appcompat.widget.TintContextWrapper.sCache;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        api.androidx.appcompat.widget.TintContextWrapper.sCache = o1;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i1 = ((api.java.util.ArrayList) o1).size();
                        i1 = i1 + -1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        if (i1 < 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o2 = api.androidx.appcompat.widget.TintContextWrapper.sCache;
                        o2 = ((api.java.util.ArrayList) o2).get(i1);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.java.lang.ref.Reference) o2).get();
                        if (o2 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o2 = api.androidx.appcompat.widget.TintContextWrapper.sCache;
                        ((api.java.util.ArrayList) o2).remove(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        i1 = i1 + -1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o1 = api.androidx.appcompat.widget.TintContextWrapper.sCache;
                        i1 = ((api.java.util.ArrayList) o1).size();
                        i1 = i1 + -1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        if (i1 < 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        o2 = api.androidx.appcompat.widget.TintContextWrapper.sCache;
                        o2 = ((api.java.util.ArrayList) o2).get(i1);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                        if (o2 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o2 = ((api.java.lang.ref.Reference) o2).get();
                        o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.TintContextWrapper.class);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        if (o2 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        o3 = ((api.android.content.ContextWrapper) o2).getBaseContext();
                        if (o3 != arg1) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        i1 = i1 + -1;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        o1 = api.androidx.appcompat.widget.TintContextWrapper.$allocate();
                        ((api.androidx.appcompat.widget.TintContextWrapper) o1).$init(arg1);
                        arg1 = api.androidx.appcompat.widget.TintContextWrapper.sCache;
                        o2 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) o2).$init(o1);
                        ((api.java.util.ArrayList) arg1).add(o2);
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 22:
                    throw (Throwable) arg1;
                case 23:
                    return arg1;
            }
        }
    }

    /** getAssets()Landroid/content/res/AssetManager; */
    public static Object getAssets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.TintContextWrapper) self).mResources;
        o0 = ((api.android.content.res.Resources) o0).getAssets();
        return o0;
    }

    /** getResources()Landroid/content/res/Resources; */
    public static Object getResources(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.TintContextWrapper) self).mResources;
        return o0;
    }

    /** getTheme()Landroid/content/res/Resources$Theme; */
    public static Object getTheme(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.TintContextWrapper) self).mTheme;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.ContextWrapper) self).$parent$getTheme();
                case 2:
                    return o0;
            }
        }
    }

    /** setTheme(I)V */
    public static void setTheme(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.TintContextWrapper) self).mTheme;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.android.content.ContextWrapper) self).$parent$setTheme(arg1);
                    block = 3; continue;
                case 2:
                    i1 = 1;
                    ((api.android.content.res.Resources$Theme) o0).applyStyle(arg1, i1);
                case 3:
                    return;
            }
        }
    }
}
