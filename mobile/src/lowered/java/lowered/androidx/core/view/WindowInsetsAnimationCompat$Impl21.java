package lowered.androidx.core.view;

/** WindowInsetsAnimationCompat.java (androidx.core.view.WindowInsetsAnimationCompat$Impl21) */
public final class WindowInsetsAnimationCompat$Impl21 {
    /** Landroid/view/animation/Interpolator; */
    public static Object DEFAULT_INSET_INTERPOLATOR;
    /** Landroid/view/animation/Interpolator; */
    public static Object HIDE_IME_INTERPOLATOR;
    /** Landroid/view/animation/Interpolator; */
    public static Object SHOW_IME_INTERPOLATOR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.android.view.animation.PathInterpolator.$allocate();
        i1 = 0x3f8ccccd;
        i2 = 0x3f800000;
        i3 = 0;
        o3 = null;
        ((api.android.view.animation.PathInterpolator) o0).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
        api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.SHOW_IME_INTERPOLATOR = o0;
        o0 = api.androidx.interpolator.view.animation.FastOutLinearInInterpolator.$allocate();
        ((api.androidx.interpolator.view.animation.FastOutLinearInInterpolator) o0).$init();
        api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.HIDE_IME_INTERPOLATOR = o0;
        o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
        ((api.android.view.animation.DecelerateInterpolator) o0).$init();
        api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.DEFAULT_INSET_INTERPOLATOR = o0;
        return;
    }

    /** <init>(ILandroid/view/animation/Interpolator;J)V */
    public static void initialize(Object self, int arg1, Object arg2, long arg3) throws Throwable {
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl) self).$init(arg1, arg2, arg3);
        return;
    }

    /** buildAnimationMask(Landroidx/core/view/WindowInsetsCompat;Landroidx/core/view/WindowInsetsCompat;)I */
    public static int buildAnimationMask(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                case 1:
                    i2 = 256;
                    if (i1 > i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getInsets(i1);
                    o3 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i1);
                    i2 = ((api.androidx.core.graphics.Insets) o2).$equals(o3);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i0 = i0 | i1;
                case 4:
                    i1 = i1 << 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** computeAnimationBounds(Landroidx/core/view/WindowInsetsCompat;Landroidx/core/view/WindowInsetsCompat;I)Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat; */
    public static Object computeAnimationBounds(Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        arg1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getInsets(arg3);
        arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(arg3);
        arg3 = ((api.androidx.core.graphics.Insets) arg1).left;
        i0 = ((api.androidx.core.graphics.Insets) arg2).left;
        arg3 = api.java.lang.Math.min(arg3, i0);
        i0 = ((api.androidx.core.graphics.Insets) arg1).top;
        i1 = ((api.androidx.core.graphics.Insets) arg2).top;
        i0 = api.java.lang.Math.min(i0, i1);
        i1 = ((api.androidx.core.graphics.Insets) arg1).right;
        i2 = ((api.androidx.core.graphics.Insets) arg2).right;
        i1 = api.java.lang.Math.min(i1, i2);
        i2 = ((api.androidx.core.graphics.Insets) arg1).bottom;
        i3 = ((api.androidx.core.graphics.Insets) arg2).bottom;
        i2 = api.java.lang.Math.min(i2, i3);
        oA2 = api.androidx.core.graphics.Insets.of(arg3, i0, i1, i2);
        i0 = ((api.androidx.core.graphics.Insets) arg1).left;
        i1 = ((api.androidx.core.graphics.Insets) arg2).left;
        i0 = api.java.lang.Math.max(i0, i1);
        i1 = ((api.androidx.core.graphics.Insets) arg1).top;
        i2 = ((api.androidx.core.graphics.Insets) arg2).top;
        i1 = api.java.lang.Math.max(i1, i2);
        i2 = ((api.androidx.core.graphics.Insets) arg1).right;
        i3 = ((api.androidx.core.graphics.Insets) arg2).right;
        i2 = api.java.lang.Math.max(i2, i3);
        iA0 = ((api.androidx.core.graphics.Insets) arg1).bottom;
        iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
        iA0 = api.java.lang.Math.max(iA0, iA1);
        arg1 = api.androidx.core.graphics.Insets.of(i0, i1, i2, iA0);
        arg2 = api.androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat.$allocate();
        ((api.androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat) arg2).$init(oA2, arg1);
        return arg2;
    }

    /** createInsetInterpolator(ILandroidx/core/view/WindowInsetsCompat;Landroidx/core/view/WindowInsetsCompat;)Landroid/view/animation/Interpolator; */
    public static Object createInsetInterpolator(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 8;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    oA0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(arg1);
                    arg1 = ((api.androidx.core.graphics.Insets) oA0).bottom;
                    iA1 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
                    iA1 = ((api.androidx.core.graphics.Insets) arg2).bottom;
                    if (arg1 <= iA1) { block = 3; continue; }
                case 2:
                    oA0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.SHOW_IME_INTERPOLATOR;
                    return oA0;
                case 3:
                    oA0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.HIDE_IME_INTERPOLATOR;
                    return oA0;
                case 4:
                    oA0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.DEFAULT_INSET_INTERPOLATOR;
                    return oA0;
            }
        }
    }

    /** createProxyListener(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat$Callback;)Landroid/view/View$OnApplyWindowInsetsListener; */
    public static Object createProxyListener(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener.$allocate();
        ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener) o0).$init(arg1, arg2);
        return o0;
    }

    /** dispatchOnEnd(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat;)V */
    public static void dispatchOnEnd(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.getCallback(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onEnd(arg2);
                    i0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).getDispatchMode();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnEnd(o1, arg2);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnPrepare(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat;Landroid/view/WindowInsets;Z)V */
    public static void dispatchOnPrepare(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.getCallback(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).mDispachedInsets = arg3;
                    if (arg4 != 0) { block = 5; continue; }
                case 2:
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onPrepare(arg2);
                    arg4 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).getDispatchMode();
                    if (arg4 != 0) { block = 4; continue; }
                case 3:
                    arg4 = 1;
                    block = 5; continue;
                case 4:
                    arg4 = i1;
                case 5:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                case 7:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o0 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnPrepare(o0, arg2, arg3, arg4);
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** dispatchOnProgress(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)V */
    public static void dispatchOnProgress(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.getCallback(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onProgress(arg2, arg3);
                    i0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).getDispatchMode();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnProgress(o1, arg2, arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnStart(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat;Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;)V */
    public static void dispatchOnStart(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.getCallback(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).onStart(arg2, arg3);
                    i0 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Callback) o0).getDispatchMode();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i0 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnStart(o1, arg2, arg3);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** forwardToViewIfNeeded(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets; */
    public static Object forwardToViewIfNeeded(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_on_apply_window_listener;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.android.view.View) arg1).onApplyWindowInsets(arg2);
                    return arg1;
            }
        }
    }

    /** getCallback(Landroid/view/View;)Landroidx/core/view/WindowInsetsAnimationCompat$Callback; */
    public static Object getCallback(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_window_insets_animation_callback;
                    arg1 = ((api.android.view.View) arg1).getTag(i0);
                    i0 = (arg1 instanceof api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener.class);
                    arg1 = ((api.androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener) arg1).mCallback;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** interpolateInsets(Landroidx/core/view/WindowInsetsCompat;Landroidx/core/view/WindowInsetsCompat;FI)Landroidx/core/view/WindowInsetsCompat; */
    public static Object interpolateInsets(Object arg1, Object arg2, float arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0;
        long l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.WindowInsetsCompat$Builder.$allocate();
                    ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).$init(arg1);
                    i1 = 1;
                case 1:
                    i2 = 256;
                    if (i1 > i2) { block = 6; continue; }
                case 2:
                    i2 = arg4 & i1;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getInsets(i1);
                    ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setInsets(i1, o2);
                    block = 5; continue;
                case 4:
                    o2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getInsets(i1);
                    o3 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i1);
                    i4 = ((api.androidx.core.graphics.Insets) o2).left;
                    i5 = ((api.androidx.core.graphics.Insets) o3).left;
                    i4 = i4 - i5;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(bits2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l8 = 4602678819172646912L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    i4 = (int) Double.longBitsToDouble(l6);
                    i6 = ((api.androidx.core.graphics.Insets) o2).top;
                    i7 = ((api.androidx.core.graphics.Insets) o3).top;
                    i6 = i6 - i7;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    i6 = (int) Double.longBitsToDouble(l6);
                    i7 = ((api.androidx.core.graphics.Insets) o2).right;
                    i10 = ((api.androidx.core.graphics.Insets) o3).right;
                    i7 = i7 - i10;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i5));
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l8));
                    i7 = (int) Double.longBitsToDouble(l10);
                    i10 = ((api.androidx.core.graphics.Insets) o2).bottom;
                    i3 = ((api.androidx.core.graphics.Insets) o3).bottom;
                    i10 = i10 - i3;
                    i3 = Float.floatToRawIntBits((float) i10);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i5));
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l8));
                    i3 = (int) Double.longBitsToDouble(l10);
                    o2 = api.androidx.core.view.WindowInsetsCompat.insetInsets(o2, i4, i6, i7, i3);
                    ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).setInsets(i1, o2);
                case 5:
                    i1 = i1 << 1;
                    block = 1; continue;
                case 6:
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat$Builder) o0).build();
                    return arg1;
            }
        }
    }

    /** setCallback(Landroid/view/View;Landroidx/core/view/WindowInsetsAnimationCompat$Callback;)V */
    public static void setCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_on_apply_window_listener;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    iA1 = api.androidx.core.R$id.tag_window_insets_animation_callback;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) arg1).setTag(iA1, o1);
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    ((api.android.view.View) arg1).setOnApplyWindowInsetsListener(o1);
                    block = 5; continue;
                case 3:
                    arg2 = api.androidx.core.view.WindowInsetsAnimationCompat$Impl21.createProxyListener(arg1, arg2);
                    i1 = api.androidx.core.R$id.tag_window_insets_animation_callback;
                    ((api.android.view.View) arg1).setTag(i1, arg2);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) arg1).setOnApplyWindowInsetsListener(arg2);
                case 5:
                    return;
            }
        }
    }
}
