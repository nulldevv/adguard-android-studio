package lowered.com.google.android.material.transformation;

/** FabTransformationBehavior.java (com.google.android.material.transformation.FabTransformationBehavior) */
public abstract class FabTransformationBehavior {
    public float dependencyOriginalTranslationX;
    public float dependencyOriginalTranslationY;
    /** [I */
    public int[] tmpArray;
    /** Landroid/graphics/Rect; */
    public Object tmpRect;
    /** Landroid/graphics/RectF; */
    public Object tmpRectF1;
    /** Landroid/graphics/RectF; */
    public Object tmpRectF2;

    /** onCreateMotionSpec(Landroid/content/Context;Z)Lcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec; */
    public abstract Object onCreateMotionSpec(Object arg1, boolean arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.android.material.transformation.ExpandableTransformationBehavior) self).$init();
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRect = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1 = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2 = o0;
        i0 = 2;
        o0 = new int[i0];
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpArray = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.transformation.ExpandableTransformationBehavior) self).$init(arg1, arg2);
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRect = arg1;
        arg1 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) arg1).$init();
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1 = arg1;
        arg1 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) arg1).$init();
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2 = arg1;
        iA1 = 2;
        arg1 = new int[iA1];
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpArray = arg1;
        return;
    }

    /** calculateChildContentContainer(Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object calculateChildContentContainer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$id.mtrl_child_content_container;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).toViewGroupOrNull(o0);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.transformation.TransformationChildLayout ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = (arg1 instanceof api.com.google.android.material.transformation.TransformationChildCard ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).toViewGroupOrNull(arg1);
                    return arg1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).toViewGroupOrNull(arg1);
                    return arg1;
            }
        }
    }

    /** calculateChildVisibleBoundsAtEndOfExpansion(Landroid/view/View;Lcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Lcom/google/android/material/animation/MotionTiming;Lcom/google/android/material/animation/MotionTiming;FFFFLandroid/graphics/RectF;)V */
    public static void calculateChildVisibleBoundsAtEndOfExpansion(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5, float arg6, float arg7, float arg8, Object arg9) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits8 = Float.floatToRawIntBits(arg8);
        Object oA5 = null;
        int iA2 = 0, iA3 = 0;
        iA3 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateValueOfAnimationAtEndOfExpansion(arg2, arg3, Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits7)));
        iA2 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateValueOfAnimationAtEndOfExpansion(arg2, arg4, Float.intBitsToFloat(bits6), Float.intBitsToFloat(bits8)));
        arg4 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRect;
        ((api.android.view.View) arg1).getWindowVisibleDisplayFrame(arg4);
        oA5 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1;
        ((api.android.graphics.RectF) oA5).set$2(arg4);
        arg4 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2;
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateWindowBounds(arg1, arg4);
        ((api.android.graphics.RectF) arg4).offset(Float.intBitsToFloat(iA3), Float.intBitsToFloat(iA2));
        ((api.android.graphics.RectF) arg4).intersect(oA5);
        ((api.android.graphics.RectF) arg9).set(arg4);
        return;
    }

    /** calculateDependencyWindowBounds(Landroid/view/View;Landroid/graphics/RectF;)V */
    public static void calculateDependencyWindowBounds(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateWindowBounds(arg1, arg2);
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).dependencyOriginalTranslationX);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).dependencyOriginalTranslationY);
        ((api.android.graphics.RectF) arg2).offset(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
        return;
    }

    /** calculateMotionTiming(FFZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;)Landroid/util/Pair; */
    public static Object calculateMotionTiming(Object self, float arg1, float arg2, int arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 == 0) { block = 9; continue; }
                case 1:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits1 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 < 0) { block = 7; continue; }
                case 5:
                    if (arg3 != 0) { block = 8; continue; }
                case 6:
                    if (bits1 <= 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).timings;
                    oA2 = "translationXCurveUpwards";
                    oA1 = ((api.com.google.android.material.animation.MotionSpec) oA1).getTiming(oA2);
                    oA2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).timings;
                    oA3 = "translationYCurveUpwards";
                    oA2 = ((api.com.google.android.material.animation.MotionSpec) oA2).getTiming(oA3);
                    block = 10; continue;
                case 8:
                    oA1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).timings;
                    oA2 = "translationXCurveDownwards";
                    oA1 = ((api.com.google.android.material.animation.MotionSpec) oA1).getTiming(oA2);
                    oA2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).timings;
                    oA3 = "translationYCurveDownwards";
                    oA2 = ((api.com.google.android.material.animation.MotionSpec) oA2).getTiming(oA3);
                    block = 10; continue;
                case 9:
                    oA1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).timings;
                    oA2 = "translationXLinear";
                    oA1 = ((api.com.google.android.material.animation.MotionSpec) oA1).getTiming(oA2);
                    oA2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).timings;
                    oA3 = "translationYLinear";
                    oA2 = ((api.com.google.android.material.animation.MotionSpec) oA2).getTiming(oA3);
                case 10:
                    oA3 = api.android.util.Pair.$allocate();
                    ((api.android.util.Pair) oA3).$init(oA1, oA2);
                    return oA3;
            }
        }
    }

    /** calculateRevealCenterX(Landroid/view/View;Landroid/view/View;Lcom/google/android/material/animation/Positioning;)F */
    public static float calculateRevealCenterX(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1;
        o1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2;
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateDependencyWindowBounds(arg1, o0);
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateWindowBounds(arg2, o1);
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateTranslationX(arg1, arg2, arg3));
        iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA1));
        iA2 = 0;
        arg2 = null;
        ((api.android.graphics.RectF) o1).offset(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
        iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).centerX());
        iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
        return Float.intBitsToFloat(iA1);
    }

    /** calculateRevealCenterY(Landroid/view/View;Landroid/view/View;Lcom/google/android/material/animation/Positioning;)F */
    public static float calculateRevealCenterY(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1;
        o1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2;
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateDependencyWindowBounds(arg1, o0);
        ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateWindowBounds(arg2, o1);
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateTranslationY(arg1, arg2, arg3));
        iA2 = 0;
        arg2 = null;
        iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA1));
        ((api.android.graphics.RectF) o1).offset(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA1));
        iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).centerY());
        iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
        return Float.intBitsToFloat(iA1);
    }

    /** calculateTranslationX(Landroid/view/View;Landroid/view/View;Lcom/google/android/material/animation/Positioning;)F */
    public static float calculateTranslationX(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1;
                    o1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateDependencyWindowBounds(arg1, o0);
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateWindowBounds(arg2, o1);
                    iA1 = ((api.com.google.android.material.animation.Positioning) arg3).gravity;
                    iA1 = iA1 & 7;
                    iA2 = 1;
                    if (iA1 == iA2) { block = 7; continue; }
                case 1:
                    iA2 = 3;
                    if (iA1 == iA2) { block = 6; continue; }
                case 2:
                    iA2 = 5;
                    if (iA1 == iA2) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).right);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
                case 5:
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    block = 8; continue;
                case 6:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
                    block = 5; continue;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).centerX());
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).centerX());
                    block = 5; continue;
                case 8:
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.animation.Positioning) arg3).xAdjustment);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** calculateTranslationY(Landroid/view/View;Landroid/view/View;Lcom/google/android/material/animation/Positioning;)F */
    public static float calculateTranslationY(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF1;
                    o1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpRectF2;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateDependencyWindowBounds(arg1, o0);
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateWindowBounds(arg2, o1);
                    iA1 = ((api.com.google.android.material.animation.Positioning) arg3).gravity;
                    iA1 = iA1 & 112;
                    iA2 = 16;
                    if (iA1 == iA2) { block = 7; continue; }
                case 1:
                    iA2 = 48;
                    if (iA1 == iA2) { block = 6; continue; }
                case 2:
                    iA2 = 80;
                    if (iA1 == iA2) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).bottom);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
                case 5:
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    block = 8; continue;
                case 6:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
                    block = 5; continue;
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).centerY());
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).centerY());
                    block = 5; continue;
                case 8:
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.animation.Positioning) arg3).yAdjustment);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** calculateValueOfAnimationAtEndOfExpansion(Lcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Lcom/google/android/material/animation/MotionTiming;FF)F */
    public static float calculateValueOfAnimationAtEndOfExpansion(Object self, Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o4 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        l0 = ((api.com.google.android.material.animation.MotionTiming) arg2).getDelay();
        l2 = ((api.com.google.android.material.animation.MotionTiming) arg2).getDuration();
        arg1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg1).timings;
        o4 = "expansion";
        arg1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getTiming(o4);
        l4 = ((api.com.google.android.material.animation.MotionTiming) arg1).getDelay();
        l6 = ((api.com.google.android.material.animation.MotionTiming) arg1).getDuration();
        l4 = l4 + l6;
        l6 = 17L;
        l4 = l4 + l6;
        l4 = l4 - l0;
        iA1 = Float.floatToRawIntBits((float) l4);
        i0 = Float.floatToRawIntBits((float) l2);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
        arg2 = ((api.com.google.android.material.animation.MotionTiming) arg2).getInterpolator();
        iA1 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) arg2).getInterpolation(Float.intBitsToFloat(iA1)));
        iA1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(iA1)));
        return Float.intBitsToFloat(iA1);
    }

    /** calculateWindowBounds(Landroid/view/View;Landroid/graphics/RectF;)V */
    public static void calculateWindowBounds(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getWidth();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = ((api.android.view.View) arg1).getHeight();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = 0;
        o2 = null;
        ((api.android.graphics.RectF) arg2).set(Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).tmpArray;
        ((api.android.view.View) arg1).getLocationInWindow(o0);
        i1 = 0;
        o1 = null;
        i1 = ((int[]) o0)[i1];
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = 1;
        i0 = ((int[]) o0)[i2];
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.android.graphics.RectF) arg2).offsetTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        i0 = (int) Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits((float) i0);
        iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
        iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA1));
        iA1 = (int) Float.intBitsToFloat(iA1);
        iA1 = Float.floatToRawIntBits((float) iA1);
        ((api.android.graphics.RectF) arg2).offset(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
        return;
    }

    /** createChildrenFadeAnimation(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Ljava/util/List;Ljava/util/List;)V */
    public static void createChildrenFadeAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, oA3 = null, oA4 = null;
        int i0 = 0, iA1 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    iA7 = 1;
                    i0 = (arg2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg2 instanceof api.com.google.android.material.circularreveal.CircularRevealWidget ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = api.com.google.android.material.circularreveal.CircularRevealHelper.STRATEGY;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg2 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateChildContentContainer(arg2);
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 11; continue; }
                case 8:
                    if (arg4 != 0) { block = 10; continue; }
                case 9:
                    oA3 = api.com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA;
                    oA4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    ((api.android.util.Property) oA3).set(arg2, oA4);
                case 10:
                    oA3 = api.com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA;
                    oA4 = new float[iA7];
                    iA7 = 0x3f800000;
                    ((float[]) oA4)[iA1] = Float.intBitsToFloat(iA7);
                    arg1 = api.android.animation.ObjectAnimator.ofFloat(arg2, oA3, oA4);
                    block = 12; continue;
                case 11:
                    oA3 = api.com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA;
                    oA4 = new float[iA7];
                    ((float[]) oA4)[iA1] = Float.intBitsToFloat(i0);
                    arg1 = api.android.animation.ObjectAnimator.ofFloat(arg2, oA3, oA4);
                case 12:
                    arg2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg5).timings;
                    oA3 = "contentFade";
                    arg2 = ((api.com.google.android.material.animation.MotionSpec) arg2).getTiming(oA3);
                    ((api.com.google.android.material.animation.MotionTiming) arg2).apply(arg1);
                    ((api.java.util.List) arg6).add(arg1);
                    return;
            }
        }
    }

    /** createColorAnimation(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Ljava/util/List;Ljava/util/List;)V */
    public static void createColorAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object oA3 = null;
        int iA1 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = (arg2 instanceof api.com.google.android.material.circularreveal.CircularRevealWidget ? 1 : 0);
                    if (iA7 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.circularreveal.CircularRevealWidget.class);
                    iA1 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).getBackgroundTint(arg1);
                    iA7 = 0xffffff;
                    iA7 = iA7 & iA1;
                    if (arg3 == 0) { block = 6; continue; }
                case 3:
                    if (arg4 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.circularreveal.CircularRevealWidget) arg2).setCircularRevealScrimColor(iA1);
                case 5:
                    arg1 = api.com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR;
                    oA3 = new int[] {iA7};
                    arg1 = api.android.animation.ObjectAnimator.ofInt(arg2, arg1, oA3);
                    block = 7; continue;
                case 6:
                    oA3 = api.com.google.android.material.circularreveal.CircularRevealWidget$CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR;
                    arg1 = new int[] {iA1};
                    arg1 = api.android.animation.ObjectAnimator.ofInt(arg2, oA3, arg1);
                case 7:
                    arg2 = api.com.google.android.material.animation.ArgbEvaluatorCompat.getInstance();
                    ((api.android.animation.ValueAnimator) arg1).setEvaluator(arg2);
                    arg2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg5).timings;
                    oA3 = "color";
                    arg2 = ((api.com.google.android.material.animation.MotionSpec) arg2).getTiming(oA3);
                    ((api.com.google.android.material.animation.MotionTiming) arg2).apply(arg1);
                    ((api.java.util.List) arg6).add(arg1);
                    return;
            }
        }
    }

    /** createDependencyTranslationAnimation(Landroid/view/View;Landroid/view/View;ZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Ljava/util/List;)V */
    public static void createDependencyTranslationAnimation(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).positioning;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateTranslationX(arg1, arg2, o2));
                    o3 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg4).positioning;
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateTranslationY(arg1, arg2, o3));
                    arg4 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).calculateMotionTiming(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA2), arg3, arg4);
                    o3 = ((api.android.util.Pair) arg4).first;
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.animation.MotionTiming.class);
                    arg4 = ((api.android.util.Pair) arg4).second;
                    arg4 = bridge.Runtime.cast(arg4, api.com.google.android.material.animation.MotionTiming.class);
                    o4 = api.android.view.View.TRANSLATION_X;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).dependencyOriginalTranslationX);
                case 3:
                    o5 = new float[i1];
                    ((float[]) o5)[i0] = Float.intBitsToFloat(i2);
                    o2 = api.android.animation.ObjectAnimator.ofFloat(arg1, o4, o5);
                    o4 = api.android.view.View.TRANSLATION_Y;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) self).dependencyOriginalTranslationY);
                case 6:
                    oA3 = new float[i1];
                    ((float[]) oA3)[i0] = Float.intBitsToFloat(iA2);
                    arg1 = api.android.animation.ObjectAnimator.ofFloat(arg1, o4, oA3);
                    ((api.com.google.android.material.animation.MotionTiming) o3).apply(o2);
                    ((api.com.google.android.material.animation.MotionTiming) arg4).apply(arg1);
                    ((api.java.util.List) arg5).add(o2);
                    ((api.java.util.List) arg5).add(arg1);
                    return;
            }
        }
    }

    /** createElevationAnimation(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Ljava/util/List;Ljava/util/List;)V */
    public static void createElevationAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = 0;
                    arg7 = null;
                    i0 = 1;
                    i1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg2));
                    iA1 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(iA1));
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    if (arg4 != 0) { block = 3; continue; }
                case 2:
                    iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.view.View) arg2).setTranslationZ(Float.intBitsToFloat(iA1));
                case 3:
                    arg1 = api.android.view.View.TRANSLATION_Z;
                    oA3 = new float[i0];
                    arg4 = 0;
                    oA4 = null;
                    ((float[]) oA3)[iA7] = Float.intBitsToFloat(arg4);
                    arg1 = api.android.animation.ObjectAnimator.ofFloat(arg2, arg1, oA3);
                    block = 5; continue;
                case 4:
                    arg1 = api.android.view.View.TRANSLATION_Z;
                    arg3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    oA4 = new float[i0];
                    ((float[]) oA4)[iA7] = Float.intBitsToFloat(arg3);
                    arg1 = api.android.animation.ObjectAnimator.ofFloat(arg2, arg1, oA4);
                case 5:
                    arg2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg5).timings;
                    oA3 = "elevation";
                    arg2 = ((api.com.google.android.material.animation.MotionSpec) arg2).getTiming(oA3);
                    ((api.com.google.android.material.animation.MotionTiming) arg2).apply(arg1);
                    ((api.java.util.List) arg6).add(arg1);
                    return;
            }
        }
    }

    /** createExpansionAnimation(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;FFLjava/util/List;Ljava/util/List;)V */
    public static void createExpansionAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, float arg6, float arg7, Object arg8, Object arg9) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i16 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o12 = self;
                    o0 = arg1;
                    o8 = arg2;
                    o9 = arg5;
                    i1 = (o8 instanceof api.com.google.android.material.circularreveal.CircularRevealWidget ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o13 = o8;
                    o13 = bridge.Runtime.cast(o13, api.com.google.android.material.circularreveal.CircularRevealWidget.class);
                    o1 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o9).positioning;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) o12).calculateRevealCenterX(o0, o8, o1));
                    o2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o9).positioning;
                    i10 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) o12).calculateRevealCenterY(o0, o8, o2));
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.floatingactionbutton.FloatingActionButton.class);
                    o2 = ((api.com.google.android.material.transformation.FabTransformationBehavior) o12).tmpRect;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) o0).getContentRect(o2);
                    o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior) o12).tmpRect;
                    i0 = ((api.android.graphics.Rect) o0).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x40000000;
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o9).timings;
                    o2 = "expansion";
                    o14 = ((api.com.google.android.material.animation.MotionSpec) o0).getTiming(o2);
                    if (arg3 == 0) { block = 8; continue; }
                case 3:
                    if (arg4 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo.$allocate();
                    ((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    ((api.com.google.android.material.circularreveal.CircularRevealWidget) o13).setRevealInfo(o0);
                case 5:
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.circularreveal.CircularRevealWidget) o13).getRevealInfo();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) o0).radius);
                    i11 = i0;
                case 7:
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i2 = i1;
                    i3 = i10;
                    i6 = bits6;
                    i7 = bits7;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.math.MathUtils.distanceToFurthestCorner(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)));
                    o9 = api.com.google.android.material.circularreveal.CircularRevealCompat.createCircularReveal(o13, Float.intBitsToFloat(i1), Float.intBitsToFloat(i10), Float.intBitsToFloat(i0));
                    o0 = api.com.google.android.material.transformation.FabTransformationBehavior$4.$allocate();
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$4) o0).$init(o12, o13);
                    ((api.android.animation.Animator) o9).addListener(o0);
                    l2 = ((api.com.google.android.material.animation.MotionTiming) o14).getDelay();
                    i4 = (int) Float.intBitsToFloat(i1);
                    i5 = (int) Float.intBitsToFloat(i10);
                    o0 = self;
                    o1 = arg2;
                    i6 = i11;
                    o7 = arg8;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createPreFillRadialExpansion(o1, l2, i4, i5, Float.intBitsToFloat(i6), o7);
                    block = 9; continue;
                case 8:
                    o0 = ((api.com.google.android.material.circularreveal.CircularRevealWidget) o13).getRevealInfo();
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo) o0).radius);
                    o15 = api.com.google.android.material.circularreveal.CircularRevealCompat.createCircularReveal(o13, Float.intBitsToFloat(i1), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    l2 = ((api.com.google.android.material.animation.MotionTiming) o14).getDelay();
                    i7 = (int) Float.intBitsToFloat(i1);
                    i10 = (int) Float.intBitsToFloat(i10);
                    o0 = self;
                    o1 = arg2;
                    i4 = i7;
                    i5 = i10;
                    i16 = i7;
                    o7 = arg8;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createPreFillRadialExpansion(o1, l2, i4, i5, Float.intBitsToFloat(i6), o7);
                    l2 = ((api.com.google.android.material.animation.MotionTiming) o14).getDelay();
                    l4 = ((api.com.google.android.material.animation.MotionTiming) o14).getDuration();
                    o0 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o9).timings;
                    l6 = ((api.com.google.android.material.animation.MotionSpec) o0).getTotalDuration();
                    o0 = self;
                    i8 = i16;
                    i9 = i10;
                    i10 = i11;
                    o11 = arg8;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createPostFillRadialExpansion(o1, l2, l4, l6, i8, i9, Float.intBitsToFloat(i10), o11);
                    o9 = o15;
                case 9:
                    ((api.com.google.android.material.animation.MotionTiming) o14).apply(o9);
                    o0 = arg8;
                    ((api.java.util.List) o0).add(o9);
                    o0 = api.com.google.android.material.circularreveal.CircularRevealCompat.createCircularRevealListener(o13);
                    o1 = arg9;
                    ((api.java.util.List) o1).add(o0);
                    return;
            }
        }
    }

    /** createIconFadeAnimation(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Ljava/util/List;Ljava/util/List;)V */
    public static void createIconFadeAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.google.android.material.circularreveal.CircularRevealWidget ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    i0 = (arg1 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.circularreveal.CircularRevealWidget.class);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    arg1 = ((api.android.widget.ImageView) arg1).getDrawable();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    i1 = 255;
                    if (arg3 == 0) { block = 9; continue; }
                case 6:
                    if (arg4 != 0) { block = 8; continue; }
                case 7:
                    ((api.android.graphics.drawable.Drawable) arg1).setAlpha(i1);
                case 8:
                    oA3 = api.com.google.android.material.animation.DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT;
                    arg4 = 0;
                    oA4 = null;
                    oA4 = new int[] {arg4};
                    oA3 = api.android.animation.ObjectAnimator.ofInt(arg1, oA3, oA4);
                    block = 10; continue;
                case 9:
                    oA3 = api.com.google.android.material.animation.DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT;
                    oA4 = new int[] {i1};
                    oA3 = api.android.animation.ObjectAnimator.ofInt(arg1, oA3, oA4);
                case 10:
                    oA4 = api.com.google.android.material.transformation.FabTransformationBehavior$2.$allocate();
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$2) oA4).$init(self, arg2);
                    ((api.android.animation.ValueAnimator) oA3).addUpdateListener(oA4);
                    arg2 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) arg5).timings;
                    oA4 = "iconFade";
                    arg2 = ((api.com.google.android.material.animation.MotionSpec) arg2).getTiming(oA4);
                    ((api.com.google.android.material.animation.MotionTiming) arg2).apply(oA3);
                    ((api.java.util.List) arg6).add(oA3);
                    arg2 = api.com.google.android.material.transformation.FabTransformationBehavior$3.$allocate();
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$3) arg2).$init(self, o0, arg1);
                    ((api.java.util.List) arg7).add(arg2);
                case 11:
                    return;
            }
        }
    }

    /** createPostFillRadialExpansion(Landroid/view/View;JJJIIFLjava/util/List;)V */
    public static void createPostFillRadialExpansion(Object self, Object arg1, long arg2, long arg3, long arg4, int arg5, int arg6, float arg7, Object arg8) throws Throwable {
        int bits7 = Float.floatToRawIntBits(arg7);
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 + arg3;
                    iA4 = Long.compare(arg2, arg4);
                    if (iA4 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.view.ViewAnimationUtils.createCircularReveal(arg1, arg5, arg6, Float.intBitsToFloat(bits7), Float.intBitsToFloat(bits7));
                    ((api.android.animation.Animator) arg1).setStartDelay(arg2);
                    arg4 = arg4 - arg2;
                    ((api.android.animation.Animator) arg1).setDuration(arg4);
                    ((api.java.util.List) arg8).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** createPreFillRadialExpansion(Landroid/view/View;JIIFLjava/util/List;)V */
    public static void createPreFillRadialExpansion(Object self, Object arg1, long arg2, int arg3, int arg4, float arg5, Object arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.view.ViewAnimationUtils.createCircularReveal(arg1, arg3, arg4, Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits5));
                    ((api.android.animation.Animator) arg1).setStartDelay(l0);
                    ((api.android.animation.Animator) arg1).setDuration(arg2);
                    ((api.java.util.List) arg6).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** createTranslationAnimation(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$FabTransformationSpec;Ljava/util/List;Ljava/util/List;Landroid/graphics/RectF;)V */
    public static void createTranslationAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    o3 = arg5;
                    o11 = arg6;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    o6 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o3).positioning;
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) o10).calculateTranslationX(o0, o1, o6));
                    o7 = ((api.com.google.android.material.transformation.FabTransformationBehavior$FabTransformationSpec) o3).positioning;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.transformation.FabTransformationBehavior) o10).calculateTranslationY(o0, o1, o7));
                    o7 = ((api.com.google.android.material.transformation.FabTransformationBehavior) o10).calculateMotionTiming(Float.intBitsToFloat(i6), Float.intBitsToFloat(i0), i2, o3);
                    o8 = ((api.android.util.Pair) o7).first;
                    o12 = o8;
                    o12 = bridge.Runtime.cast(o12, api.com.google.android.material.animation.MotionTiming.class);
                    o7 = ((api.android.util.Pair) o7).second;
                    o13 = o7;
                    o13 = bridge.Runtime.cast(o13, api.com.google.android.material.animation.MotionTiming.class);
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    if (arg4 != 0) { block = 3; continue; }
                case 2:
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    ((api.android.view.View) o1).setTranslationX(Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    ((api.android.view.View) o1).setTranslationY(Float.intBitsToFloat(i2));
                case 3:
                    o2 = api.android.view.View.TRANSLATION_X;
                    i7 = 0;
                    o7 = null;
                    o8 = new float[i5];
                    ((float[]) o8)[i4] = Float.intBitsToFloat(i7);
                    o14 = api.android.animation.ObjectAnimator.ofFloat(o1, o2, o8);
                    o2 = api.android.view.View.TRANSLATION_Y;
                    o5 = new float[i5];
                    ((float[]) o5)[i4] = Float.intBitsToFloat(i7);
                    o15 = api.android.animation.ObjectAnimator.ofFloat(o1, o2, o5);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i8 = 0;
                    o8 = null;
                    o0 = self;
                    o1 = arg2;
                    o2 = arg5;
                    o3 = o12;
                    o4 = o13;
                    o9 = arg8;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).calculateChildVisibleBoundsAtEndOfExpansion(o1, o2, o3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9);
                    block = 5; continue;
                case 4:
                    o2 = api.android.view.View.TRANSLATION_X;
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    o6 = new float[i5];
                    ((float[]) o6)[i4] = Float.intBitsToFloat(i3);
                    o14 = api.android.animation.ObjectAnimator.ofFloat(o1, o2, o6);
                    o2 = api.android.view.View.TRANSLATION_Y;
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    o3 = new float[i5];
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i0);
                    o15 = api.android.animation.ObjectAnimator.ofFloat(o1, o2, o3);
                case 5:
                    ((api.com.google.android.material.animation.MotionTiming) o12).apply(o14);
                    ((api.com.google.android.material.animation.MotionTiming) o13).apply(o15);
                    ((api.java.util.List) o11).add(o14);
                    ((api.java.util.List) o11).add(o15);
                    return;
            }
        }
    }

    /** getBackgroundTint(Landroid/view/View;)I */
    public static int getBackgroundTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat.getBackgroundTintList(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getDrawableState();
                    i1 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    iA1 = ((api.android.content.res.ColorStateList) o0).getColorForState(arg1, i1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** toViewGroupOrNull(Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object toViewGroupOrNull(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** layoutDependsOn(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z */
    public static int layoutDependsOn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.android.view.View) arg2).getVisibility();
                    i0 = 8;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    iA1 = (arg3 instanceof api.com.google.android.material.floatingactionbutton.FloatingActionButton ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.floatingactionbutton.FloatingActionButton.class);
                    iA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) arg3).getExpandedComponentIdHint();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA2 = ((api.android.view.View) arg2).getId();
                    if (iA1 != iA2) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onAttachedToLayoutParams(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;)V */
    public static void onAttachedToLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).dodgeInsetEdges;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 80;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).dodgeInsetEdges = i0;
                case 2:
                    return;
            }
        }
    }

    /** onCreateExpandedStateChangeAnimation(Landroid/view/View;Landroid/view/View;ZZ)Landroid/animation/AnimatorSet; */
    public static Object onCreateExpandedStateChangeAnimation(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    i11 = arg3;
                    o0 = ((api.android.view.View) arg2).getContext();
                    o12 = ((api.com.google.android.material.transformation.FabTransformationBehavior) self).onCreateMotionSpec(o0, i11);
                    if (i11 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationX());
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o10).dependencyOriginalTranslationX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.View) arg1).getTranslationY());
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o10).dependencyOriginalTranslationY = Float.intBitsToFloat(i0);
                case 2:
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o14 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o14).$init();
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    o5 = o12;
                    o6 = o13;
                    o7 = o14;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createElevationAnimation(o1, o2, i3, i4, o5, o6, o7);
                    o9 = ((api.com.google.android.material.transformation.FabTransformationBehavior) o10).tmpRectF1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    o5 = o12;
                    o6 = o13;
                    o7 = o14;
                    o8 = o9;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createTranslationAnimation(o1, o2, i3, i4, o5, o6, o7, o8);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.RectF) o9).width());
                    i9 = Float.floatToRawIntBits(((api.android.graphics.RectF) o9).height());
                    o4 = o12;
                    o5 = o13;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createDependencyTranslationAnimation(o1, o2, i3, o4, o5);
                    i4 = arg4;
                    o5 = o12;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createIconFadeAnimation(o1, o2, i3, i4, o5, o6, o7);
                    i6 = i8;
                    i7 = i9;
                    o8 = o13;
                    o9 = o14;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createExpansionAnimation(o1, o2, i3, i4, o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8, o9);
                    o6 = o13;
                    o7 = o14;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createColorAnimation(o1, o2, i3, i4, o5, o6, o7);
                    ((api.com.google.android.material.transformation.FabTransformationBehavior) o0).createChildrenFadeAnimation(o1, o2, i3, i4, o5, o6, o7);
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    api.com.google.android.material.animation.AnimatorSetCompat.playTogether(o0, o13);
                    o1 = api.com.google.android.material.transformation.FabTransformationBehavior$1.$allocate();
                    o2 = arg1;
                    o3 = arg2;
                    ((api.com.google.android.material.transformation.FabTransformationBehavior$1) o1).$init(self, i11, o3, o2);
                    ((api.android.animation.Animator) o0).addListener(o1);
                    i1 = ((api.java.util.List) o14).size();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.List) o14).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator) o0).addListener(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }
}
