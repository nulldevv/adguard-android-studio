package lowered.com.google.android.material.transition.platform;

/** TransitionUtils.java (com.google.android.material.transition.platform.TransitionUtils) */
public final class TransitionUtils {
    public static final int NO_ATTR_RES_ID = 0;
    public static final int NO_DURATION = -1;
    public static final int PATH_TYPE_ARC = 1;
    public static int PATH_TYPE_LINEAR;
    /** Landroid/graphics/RectF; */
    public static Object transformAlphaRectF;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        api.com.google.android.material.transition.platform.TransitionUtils.transformAlphaRectF = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/graphics/RectF;Lcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/CornerSize; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.transition.platform.TransitionUtils.lambda$convertToRelativeCornerSizes$0(arg1, arg2);
        return arg1;
    }

    /** calculateArea(Landroid/graphics/RectF;)F */
    public static float calculateArea(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).width());
        iA0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).height());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA0));
        return Float.intBitsToFloat(i0);
    }

    /** convertToRelativeCornerSizes(Lcom/google/android/material/shape/ShapeAppearanceModel;Landroid/graphics/RectF;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object convertToRelativeCornerSizes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.a.$allocate();
        ((api.com.google.android.material.transition.platform.a) o0).$init(arg2);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).withTransformedCornerSizes(o0);
        return arg1;
    }

    /** createColorShader(I)Landroid/graphics/Shader; */
    public static Object createColorShader(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o8 = api.android.graphics.LinearGradient.$allocate();
        i4 = 0;
        o4 = null;
        o7 = api.android.graphics.Shader$TileMode.CLAMP;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o8;
        i5 = arg1;
        i6 = arg1;
        ((api.android.graphics.LinearGradient) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i5, i6, o7);
        return o8;
    }

    /** defaultIfNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object defaultIfNull(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** findAncestorById(Landroid/view/View;I)Landroid/view/View; */
    public static Object findAncestorById(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getResourceName(arg2);
                case 1:
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    i1 = ((api.android.view.View) arg1).getId();
                    if (i1 != arg2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i1 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 1; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = " is not a valid ancestor";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findDescendantOrAncestorById(Landroid/view/View;I)Landroid/view/View; */
    public static Object findDescendantOrAncestorById(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).findViewById(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = api.com.google.android.material.transition.platform.TransitionUtils.findAncestorById(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getLocationOnScreen(Landroid/view/View;)Landroid/graphics/RectF; */
    public static Object getLocationOnScreen(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        i0 = 2;
        o0 = new int[i0];
        ((api.android.view.View) arg1).getLocationOnScreen(o0);
        i1 = 0;
        o1 = null;
        i1 = ((int[]) o0)[i1];
        i2 = 1;
        i0 = ((int[]) o0)[i2];
        i2 = ((api.android.view.View) arg1).getWidth();
        i2 = i2 + i1;
        iA0 = ((api.android.view.View) arg1).getHeight();
        iA0 = iA0 + i0;
        o3 = api.android.graphics.RectF.$allocate();
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits((float) i0);
        i2 = Float.floatToRawIntBits((float) i2);
        iA0 = Float.floatToRawIntBits((float) iA0);
        ((api.android.graphics.RectF) o3).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA0));
        return o3;
    }

    /** getRelativeBounds(Landroid/view/View;)Landroid/graphics/RectF; */
    public static Object getRelativeBounds(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        o0 = api.android.graphics.RectF.$allocate();
        i1 = ((api.android.view.View) arg1).getLeft();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.android.view.View) arg1).getTop();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.android.view.View) arg1).getRight();
        i3 = Float.floatToRawIntBits((float) i3);
        iA0 = ((api.android.view.View) arg1).getBottom();
        iA0 = Float.floatToRawIntBits((float) iA0);
        ((api.android.graphics.RectF) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(iA0));
        return o0;
    }

    /** getRelativeBoundsRect(Landroid/view/View;)Landroid/graphics/Rect; */
    public static Object getRelativeBoundsRect(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        i1 = ((api.android.view.View) arg1).getLeft();
        i2 = ((api.android.view.View) arg1).getTop();
        i3 = ((api.android.view.View) arg1).getRight();
        iA0 = ((api.android.view.View) arg1).getBottom();
        ((api.android.graphics.Rect) o0).$init(i1, i2, i3, iA0);
        return o0;
    }

    /** isShapeAppearanceSignificant(Lcom/google/android/material/shape/ShapeAppearanceModel;Landroid/graphics/RectF;)Z */
    public static int isShapeAppearanceSignificant(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getTopLeftCornerSize();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(arg2));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getTopRightCornerSize();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(arg2));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getBottomRightCornerSize();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) o0).getCornerSize(arg2));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getBottomLeftCornerSize();
                    iA0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.CornerSize) arg1).getCornerSize(arg2));
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i1));
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                case 7:
                    return iA0;
            }
        }
    }

    /** lambda$convertToRelativeCornerSizes$0(Landroid/graphics/RectF;Lcom/google/android/material/shape/CornerSize;)Lcom/google/android/material/shape/CornerSize; */
    public static Object lambda$convertToRelativeCornerSizes$0(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.google.android.material.shape.RelativeCornerSize.createFromCornerSize(arg1, arg2);
        return arg1;
    }

    /** lerp(FFF)F */
    public static float lerp(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits1));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits2));
        return Float.intBitsToFloat(bits0);
    }

    /** lerp(FFFFF)F */
    public static float lerp$2(float arg1, float arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        Object o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        i0 = bits0;
        i1 = bits1;
        i2 = bits2;
        i3 = bits3;
        i4 = bits4;
        bits0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i5));
        return Float.intBitsToFloat(bits0);
    }

    /** lerp(FFFFFZ)F */
    public static float lerp$3(float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        Object oA5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 == 0) { block = 4; continue; }
                case 1:
                    arg6 = 0;
                    oA5 = null;
                    arg6 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg6));
                    if (arg6 < 0) { block = 3; continue; }
                case 2:
                    arg6 = 0x3f800000;
                    arg6 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(arg6));
                    if (arg6 <= 0) { block = 4; continue; }
                case 3:
                    bits0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits4)));
                    return Float.intBitsToFloat(bits0);
                case 4:
                    arg6 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits2));
                    if (arg6 >= 0) { block = 6; continue; }
                case 5:
                    return Float.intBitsToFloat(bits0);
                case 6:
                    arg6 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits3));
                    if (arg6 <= 0) { block = 8; continue; }
                case 7:
                    return Float.intBitsToFloat(bits1);
                case 8:
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits2));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits3));
                    bits0 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits4)));
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** lerp(IIFFF)I */
    public static int lerp$4(int arg1, int arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits2));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits3));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits2));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits3));
                    arg1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.lerp(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2), Float.intBitsToFloat(bits4)));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    return arg1;
            }
        }
    }

    /** lerp(Lcom/google/android/material/shape/ShapeAppearanceModel;Lcom/google/android/material/shape/ShapeAppearanceModel;Landroid/graphics/RectF;Landroid/graphics/RectF;FFF)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object lerp$5(Object arg1, Object arg2, Object arg3, Object arg4, float arg5, float arg6, float arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        int bits6 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits6), Float.intBitsToFloat(bits4));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits6), Float.intBitsToFloat(bits5));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    o0 = api.com.google.android.material.transition.platform.TransitionUtils$1.$allocate();
                    o1 = o0;
                    o2 = arg3;
                    o3 = arg4;
                    i4 = bits4;
                    i5 = bits5;
                    i6 = bits6;
                    ((api.com.google.android.material.transition.platform.TransitionUtils$1) o1).$init(o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    arg1 = api.com.google.android.material.transition.platform.TransitionUtils.transformCornerSizes(arg1, arg2, arg3, o0);
                    return arg1;
            }
        }
    }

    /** maybeAddTransition(Landroid/transition/TransitionSet;Landroid/transition/Transition;)V */
    public static void maybeAddTransition(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.transition.TransitionSet) arg1).addTransition(arg2);
                case 2:
                    return;
            }
        }
    }

    /** maybeApplyThemeDuration(Landroid/transition/Transition;Landroid/content/Context;I)Z */
    public static int maybeApplyThemeDuration(Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    l0 = ((api.android.transition.Transition) arg1).getDuration();
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = -1;
                    iA1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg2, arg3, i0);
                    if (iA1 == i0) { block = 4; continue; }
                case 3:
                    lA1 = (long) iA1;
                    ((api.android.transition.Transition) arg1).setDuration(lA1);
                    iA0 = 1;
                    return iA0;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** maybeApplyThemeInterpolator(Landroid/transition/Transition;Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Z */
    public static int maybeApplyThemeInterpolator(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.transition.Transition) arg1).getInterpolator();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg2, arg3, arg4);
                    ((api.android.transition.Transition) arg1).setInterpolator(arg2);
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** maybeApplyThemePath(Landroid/transition/Transition;Landroid/content/Context;I)Z */
    public static int maybeApplyThemePath(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg2 = api.com.google.android.material.transition.platform.TransitionUtils.resolveThemePath(arg2, arg3);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.android.transition.Transition) arg1).setPathMotion(arg2);
                    iA0 = 1;
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** maybeRemoveTransition(Landroid/transition/TransitionSet;Landroid/transition/Transition;)V */
    public static void maybeRemoveTransition(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.transition.TransitionSet) arg1).removeTransition(arg2);
                case 2:
                    return;
            }
        }
    }

    /** resolveThemePath(Landroid/content/Context;I)Landroid/transition/PathMotion; */
    public static Object resolveThemePath(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i1 = 1;
                    iA0 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(arg2, o0, i1);
                    arg2 = 0;
                    oA1 = null;
                    if (iA0 == 0) { block = 10; continue; }
                case 1:
                    iA0 = ((api.android.util.TypedValue) o0).type;
                    i2 = 16;
                    if (iA0 != i2) { block = 7; continue; }
                case 2:
                    iA0 = ((api.android.util.TypedValue) o0).data;
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    return oA1;
                case 4:
                    if (iA0 != i1) { block = 6; continue; }
                case 5:
                    arg1 = api.com.google.android.material.transition.platform.MaterialArcMotion.$allocate();
                    ((api.com.google.android.material.transition.platform.MaterialArcMotion) arg1).$init();
                    return arg1;
                case 6:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid motion path type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 7:
                    arg2 = 3;
                    if (iA0 != arg2) { block = 9; continue; }
                case 8:
                    arg1 = ((api.android.util.TypedValue) o0).string;
                    arg1 = api.java.lang.String.valueOf(arg1);
                    oA1 = api.android.transition.PatternPathMotion.$allocate();
                    arg1 = api.androidx.core.graphics.PathParser.createPathFromPathData(arg1);
                    ((api.android.transition.PatternPathMotion) oA1).$init(arg1);
                    return oA1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Motion path theme attribute must either be an enum value or path data string";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 10:
                    return oA1;
            }
        }
    }

    /** saveLayerAlphaCompat(Landroid/graphics/Canvas;Landroid/graphics/Rect;I)I */
    public static int saveLayerAlphaCompat(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.android.material.transition.platform.TransitionUtils.transformAlphaRectF;
        ((api.android.graphics.RectF) o0).set$2(arg2);
        iA0 = ((api.android.graphics.Canvas) arg1).saveLayerAlpha(o0, arg3);
        return iA0;
    }

    /** transform(Landroid/graphics/Canvas;Landroid/graphics/Rect;FFFILcom/google/android/material/canvas/CanvasCompat$CanvasOperation;)V */
    public static void transform(Object arg1, Object arg2, float arg3, float arg4, float arg5, int arg6, Object arg7) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg6 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits4));
                    bits2 = 255;
                    if (arg6 >= bits2) { block = 4; continue; }
                case 3:
                    api.com.google.android.material.transition.platform.TransitionUtils.saveLayerAlphaCompat(arg1, arg2, arg6);
                case 4:
                    ((api.com.google.android.material.canvas.CanvasCompat$CanvasOperation) arg7).run(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    return;
            }
        }
    }

    /** transformCornerSizes(Lcom/google/android/material/shape/ShapeAppearanceModel;Lcom/google/android/material/shape/ShapeAppearanceModel;Landroid/graphics/RectF;Lcom/google/android/material/transition/platform/TransitionUtils$CornerSizeBinaryOperator;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object transformCornerSizes(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = api.com.google.android.material.transition.platform.TransitionUtils.isShapeAppearanceSignificant(arg1, arg3);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                    block = 3; continue;
                case 2:
                    arg3 = arg2;
                case 3:
                    arg3 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg3).toBuilder();
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getTopLeftCornerSize();
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopLeftCornerSize();
                    o0 = ((api.com.google.android.material.transition.platform.TransitionUtils$CornerSizeBinaryOperator) arg4).apply(o0, o1);
                    arg3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg3).setTopLeftCornerSize(o0);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getTopRightCornerSize();
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getTopRightCornerSize();
                    o0 = ((api.com.google.android.material.transition.platform.TransitionUtils$CornerSizeBinaryOperator) arg4).apply(o0, o1);
                    arg3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg3).setTopRightCornerSize(o0);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getBottomLeftCornerSize();
                    o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomLeftCornerSize();
                    o0 = ((api.com.google.android.material.transition.platform.TransitionUtils$CornerSizeBinaryOperator) arg4).apply(o0, o1);
                    arg3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg3).setBottomLeftCornerSize(o0);
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).getBottomRightCornerSize();
                    arg2 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg2).getBottomRightCornerSize();
                    arg1 = ((api.com.google.android.material.transition.platform.TransitionUtils$CornerSizeBinaryOperator) arg4).apply(arg1, arg2);
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg3).setBottomRightCornerSize(arg1);
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
                    return arg1;
            }
        }
    }
}
