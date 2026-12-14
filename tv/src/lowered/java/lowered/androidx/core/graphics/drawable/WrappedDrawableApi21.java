package lowered.androidx.core.graphics.drawable;

/** androidx.core.graphics.drawable.WrappedDrawableApi21 */
public final class WrappedDrawableApi21 {
    public static final String TAG = "WrappedDrawableApi21";
    /** Ljava/lang/reflect/Method; */
    public static Object sIsProjectedDrawableMethod;

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).$init(arg1);
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi21) self).findAndCacheIsProjectedDrawableMethod();
        return;
    }

    /** <init>(Landroidx/core/graphics/drawable/WrappedDrawableState;Landroid/content/res/Resources;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).$init(arg1, arg2);
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi21) self).findAndCacheIsProjectedDrawableMethod();
        return;
    }

    /** findAndCacheIsProjectedDrawableMethod()V */
    public static void findAndCacheIsProjectedDrawableMethod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.drawable.WrappedDrawableApi21.sIsProjectedDrawableMethod;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.android.graphics.drawable.Drawable.class;
                        o1 = "isProjected";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        api.androidx.core.graphics.drawable.WrappedDrawableApi21.sIsProjectedDrawableMethod = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = "WrappedDrawableApi21";
                    o2 = "Failed to retrieve Drawable#isProjected() method";
                    api.io.sentry.android.core.w0.g(o1, o2, o0);
                case 4:
                    return;
            }
        }
    }

    /** getDirtyBounds()Landroid/graphics/Rect; */
    public static Object getDirtyBounds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        o0 = ((api.android.graphics.drawable.Drawable) o0).getDirtyBounds();
        return o0;
    }

    /** getOutline(Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).getOutline(arg1);
        return;
    }

    /** isCompatTintEnabled()Z */
    public static int isCompatTintEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isProjected()Z */
    public static int isProjected(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = api.androidx.core.graphics.drawable.WrappedDrawableApi21.sIsProjectedDrawableMethod;
                    if (o1 == null) { block = 6; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        o0 = ((api.java.lang.reflect.Method) o1).invoke(o0, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return i0;
                case 5:
                    o0 = caughtError;
                    o1 = "WrappedDrawableApi21";
                    o2 = "Error calling Drawable#isProjected() method";
                    api.io.sentry.android.core.w0.g(o1, o2, o0);
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** setHotspot(FF)V */
    public static void setHotspot(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setHotspot(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** setHotspotBounds(IIII)V */
    public static void setHotspotBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setHotspotBounds(arg1, arg2, arg3, arg4);
        return;
    }

    /** setState([I)Z */
    public static int setState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).$parent$setState(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi21) self).isCompatTintEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).$parent$setTint(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).setTint(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi21) self).isCompatTintEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).$parent$setTintList(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).setTintList(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi21) self).isCompatTintEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).$parent$setTintMode(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).setTintMode(arg1);
                case 3:
                    return;
            }
        }
    }
}
