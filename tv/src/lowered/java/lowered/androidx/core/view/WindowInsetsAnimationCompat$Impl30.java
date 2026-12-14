package lowered.androidx.core.view;

/** androidx.core.view.WindowInsetsAnimationCompat$Impl30 */
public final class WindowInsetsAnimationCompat$Impl30 {
    /** Landroid/view/WindowInsetsAnimation; */
    public Object mWrapped;

    /** <init>(ILandroid/view/animation/Interpolator;J)V */
    public static void initialize(Object self, int arg1, Object arg2, long arg3) throws Throwable {
        Object oA1 = null;
        oA1 = api.androidx.core.view.V.a(arg1, arg2, arg3);
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).$init(oA1);
        return;
    }

    /** <init>(Landroid/view/WindowInsetsAnimation;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L;
        i0 = 0;
        o0 = null;
        l1 = 0L;
        i3 = 0;
        o3 = null;
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl) self).$init(i3, o0, l1);
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped = arg1;
        return;
    }

    /** createPlatformBounds(Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;)Landroid/view/WindowInsetsAnimation$Bounds; */
    public static Object createPlatformBounds(Object arg1) throws Throwable {
        Object o0 = null;
        api.androidx.core.view.L.a();
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat) arg1).getLowerBound();
        o0 = ((api.androidx.core.graphics.Insets) o0).toPlatformInsets();
        arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat) arg1).getUpperBound();
        arg1 = ((api.androidx.core.graphics.Insets) arg1).toPlatformInsets();
        arg1 = api.androidx.core.view.K.a(o0, arg1);
        return arg1;
    }

    /** getHigherBounds(Landroid/view/WindowInsetsAnimation$Bounds;)Landroidx/core/graphics/Insets; */
    public static Object getHigherBounds(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.S.a(arg1);
        arg1 = api.androidx.core.graphics.Insets.toCompatInsets(arg1);
        return arg1;
    }

    /** getLowerBounds(Landroid/view/WindowInsetsAnimation$Bounds;)Landroidx/core/graphics/Insets; */
    public static Object getLowerBounds(Object arg1) throws Throwable {
        arg1 = api.androidx.core.view.T.a(arg1);
        arg1 = api.androidx.core.graphics.Insets.toCompatInsets(arg1);
        return arg1;
    }

    /** setCallback(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat$Callback;)V */
    public static void setCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback.$allocate();
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30$ProxyCallback) o0).$init(arg2);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.core.view.U.a(arg1, o0);
                    return;
            }
        }
    }

    /** getDurationMillis()J */
    public static long getDurationMillis(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped;
        l0 = api.androidx.core.view.J.a(o0);
        return l0;
    }

    /** getFraction()F */
    public static float getFraction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped;
        i0 = Float.floatToRawIntBits(api.androidx.core.view.P.a(o0));
        return Float.intBitsToFloat(i0);
    }

    /** getInterpolatedFraction()F */
    public static float getInterpolatedFraction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped;
        i0 = Float.floatToRawIntBits(api.androidx.core.view.Q.a(o0));
        return Float.intBitsToFloat(i0);
    }

    /** getInterpolator()Landroid/view/animation/Interpolator; */
    public static Object getInterpolator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped;
        o0 = api.androidx.core.view.N.a(o0);
        return o0;
    }

    /** getTypeMask()I */
    public static int getTypeMask(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped;
        i0 = api.androidx.core.view.M.a(o0);
        return i0;
    }

    /** setFraction(F)V */
    public static void setFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl30) self).mWrapped;
        api.androidx.core.view.O.a(o0, Float.intBitsToFloat(bits1));
        return;
    }
}
