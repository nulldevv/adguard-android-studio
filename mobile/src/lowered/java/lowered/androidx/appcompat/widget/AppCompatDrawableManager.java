package lowered.androidx.appcompat.widget;

/** AppCompatDrawableManager.java (androidx.appcompat.widget.AppCompatDrawableManager) */
public final class AppCompatDrawableManager {
    public static final boolean DEBUG = false;
    /** Landroid/graphics/PorterDuff$Mode; */
    public static Object DEFAULT_MODE;
    /** Landroidx/appcompat/widget/AppCompatDrawableManager; */
    public static Object INSTANCE;
    public static final String TAG = "AppCompatDrawableManag";
    /** Landroidx/appcompat/widget/ResourceManagerInternal; */
    public Object mResourceManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        api.androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$000()Landroid/graphics/PorterDuff$Mode; */
    public static Object access$000() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatDrawableManager.DEFAULT_MODE;
        return o0;
    }

    /** get()Landroidx/appcompat/widget/AppCompatDrawableManager; */
    public static Object get() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.AppCompatDrawableManager.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.androidx.appcompat.widget.AppCompatDrawableManager.preload();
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
                        o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE;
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

    /** getPorterDuffColorFilter(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter; */
    public static Object getPorterDuffColorFilter(int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.AppCompatDrawableManager.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        oA0 = api.androidx.appcompat.widget.ResourceManagerInternal.getPorterDuffColorFilter(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return oA0;
                case 3:
                    oA0 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** preload()V */
    public static void preload() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.AppCompatDrawableManager.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.$allocate();
                        ((api.androidx.appcompat.widget.AppCompatDrawableManager) o1).$init();
                        api.androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE = o1;
                        o2 = api.androidx.appcompat.widget.ResourceManagerInternal.get();
                        ((api.androidx.appcompat.widget.AppCompatDrawableManager) o1).mResourceManager = o2;
                        o1 = api.androidx.appcompat.widget.AppCompatDrawableManager.INSTANCE;
                        o1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o1).mResourceManager;
                        o2 = api.androidx.appcompat.widget.AppCompatDrawableManager$1.$allocate();
                        ((api.androidx.appcompat.widget.AppCompatDrawableManager$1) o2).$init();
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) o1).setHooks(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** tintDrawable(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/TintInfo;[I)V */
    public static void tintDrawable(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.appcompat.widget.ResourceManagerInternal.tintDrawable(arg1, arg2, arg3);
        return;
    }

    /** getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) self).mResourceManager;
                        arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o0).getDrawable(arg1, arg2);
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
                        o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) self).mResourceManager;
                        arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o0).getDrawable(arg1, arg2, arg3);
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

    /** getTintList(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object getTintList(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) self).mResourceManager;
                        arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o0).getTintList(arg1, arg2);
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
                        o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) self).mResourceManager;
                        ((api.androidx.appcompat.widget.ResourceManagerInternal) o0).onConfigurationChanged(arg1);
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

    /** onDrawableLoadedFromResources(Landroid/content/Context;Landroidx/appcompat/widget/VectorEnabledTintResources;I)Landroid/graphics/drawable/Drawable; */
    public static Object onDrawableLoadedFromResources(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) self).mResourceManager;
                        arg1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o0).onDrawableLoadedFromResources(arg1, arg2, arg3);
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

    /** tintDrawableUsingColorFilter(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;)Z */
    public static int tintDrawableUsingColorFilter(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) self).mResourceManager;
        iA1 = ((api.androidx.appcompat.widget.ResourceManagerInternal) o0).tintDrawableUsingColorFilter(arg1, arg2, arg3);
        return iA1;
    }
}
