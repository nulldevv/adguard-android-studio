package lowered.androidx.transition;

/** ChangeImageTransform.java (androidx.transition.ChangeImageTransform) */
public final class ChangeImageTransform {
    /** Landroid/util/Property; */
    public static Object ANIMATED_TRANSFORM_PROPERTY;
    /** Landroid/animation/TypeEvaluator; */
    public static Object NULL_MATRIX_EVALUATOR;
    public static final String PROPNAME_BOUNDS = "android:changeImageTransform:bounds";
    public static final String PROPNAME_MATRIX = "android:changeImageTransform:matrix";
    /** [Ljava/lang/String; */
    public static String[] sTransitionProperties;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "android:changeImageTransform:matrix";
        o1 = "android:changeImageTransform:bounds";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.transition.ChangeImageTransform.sTransitionProperties = o0;
        o0 = api.androidx.transition.ChangeImageTransform$1.$allocate();
        ((api.androidx.transition.ChangeImageTransform$1) o0).$init();
        api.androidx.transition.ChangeImageTransform.NULL_MATRIX_EVALUATOR = o0;
        o0 = api.androidx.transition.ChangeImageTransform$2.$allocate();
        o1 = api.android.graphics.Matrix.class;
        o2 = "animatedTransform";
        ((api.androidx.transition.ChangeImageTransform$2) o0).$init(o1, o2);
        api.androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.transition.Transition) self).$init();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.Transition) self).$init(arg1, arg2);
        return;
    }

    /** captureValues(Landroidx/transition/TransitionValues;)V */
    public static void captureValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i1 = (o0 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = ((api.android.view.View) o0).getVisibility();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    o2 = ((api.android.widget.ImageView) o1).getDrawable();
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    i2 = ((api.android.view.View) o0).getLeft();
                    i3 = ((api.android.view.View) o0).getTop();
                    i4 = ((api.android.view.View) o0).getRight();
                    i0 = ((api.android.view.View) o0).getBottom();
                    o5 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o5).$init(i2, i3, i4, i0);
                    o0 = "android:changeImageTransform:bounds";
                    ((api.java.util.Map) arg1).put(o0, o5);
                    o0 = "android:changeImageTransform:matrix";
                    o1 = api.androidx.transition.ChangeImageTransform.copyImageMatrix(o1);
                    ((api.java.util.Map) arg1).put(o0, o1);
                case 6:
                    return;
            }
        }
    }

    /** centerCropMatrix(Landroid/widget/ImageView;)Landroid/graphics/Matrix; */
    public static Object centerCropMatrix(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        o0 = ((api.android.widget.ImageView) arg1).getDrawable();
        i1 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
        i2 = ((api.android.view.View) arg1).getWidth();
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits((float) i1);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
        i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
        iA0 = ((api.android.view.View) arg1).getHeight();
        iA0 = Float.floatToRawIntBits((float) iA0);
        i0 = Float.floatToRawIntBits((float) i0);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(i0));
        i3 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
        i1 = 0x40000000;
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
        i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) - Float.intBitsToFloat(i0));
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(i1));
        iA0 = api.java.lang.Math.round(Float.intBitsToFloat(iA0));
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.android.graphics.Matrix) o0).postScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
        i1 = Float.floatToRawIntBits((float) i2);
        iA0 = Float.floatToRawIntBits((float) iA0);
        ((api.android.graphics.Matrix) o0).postTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA0));
        return o0;
    }

    /** copyImageMatrix(Landroid/widget/ImageView;)Landroid/graphics/Matrix; */
    public static Object copyImageMatrix(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.ImageView) arg1).getDrawable();
                    i1 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    if (i1 <= 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    if (i0 <= 0) { block = 7; continue; }
                case 2:
                    o0 = api.androidx.transition.ChangeImageTransform$3.$SwitchMap$android$widget$ImageView$ScaleType;
                    o1 = ((api.android.widget.ImageView) arg1).getScaleType();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    o0 = api.android.graphics.Matrix.$allocate();
                    arg1 = ((api.android.widget.ImageView) arg1).getImageMatrix();
                    ((api.android.graphics.Matrix) o0).$init(arg1);
                    return o0;
                case 5:
                    arg1 = api.androidx.transition.ChangeImageTransform.centerCropMatrix(arg1);
                    return arg1;
                case 6:
                    arg1 = api.androidx.transition.ChangeImageTransform.fitXYMatrix(arg1);
                    return arg1;
                case 7:
                    o0 = api.android.graphics.Matrix.$allocate();
                    arg1 = ((api.android.widget.ImageView) arg1).getImageMatrix();
                    ((api.android.graphics.Matrix) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** createMatrixAnimator(Landroid/widget/ImageView;Landroid/graphics/Matrix;Landroid/graphics/Matrix;)Landroid/animation/ObjectAnimator; */
    public static Object createMatrixAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY;
        o1 = api.androidx.transition.TransitionUtils$MatrixEvaluator.$allocate();
        ((api.androidx.transition.TransitionUtils$MatrixEvaluator) o1).$init();
        arg2 = new api.android.graphics.Matrix[] {(api.android.graphics.Matrix) arg2, (api.android.graphics.Matrix) arg3};
        arg1 = api.android.animation.ObjectAnimator.ofObject$2(arg1, o0, o1, arg2);
        return arg1;
    }

    /** createNullAnimator(Landroid/widget/ImageView;)Landroid/animation/ObjectAnimator; */
    public static Object createNullAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY;
        o1 = api.androidx.transition.ChangeImageTransform.NULL_MATRIX_EVALUATOR;
        o2 = api.androidx.transition.MatrixUtils.IDENTITY_MATRIX;
        o2 = new api.android.graphics.Matrix[] {(api.android.graphics.Matrix) o2, (api.android.graphics.Matrix) o2};
        arg1 = api.android.animation.ObjectAnimator.ofObject$2(arg1, o0, o1, o2);
        return arg1;
    }

    /** fitXYMatrix(Landroid/widget/ImageView;)Landroid/graphics/Matrix; */
    public static Object fitXYMatrix(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA0 = 0;
        o0 = ((api.android.widget.ImageView) arg1).getDrawable();
        o1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o1).$init();
        i2 = ((api.android.view.View) arg1).getWidth();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
        iA0 = ((api.android.view.View) arg1).getHeight();
        iA0 = Float.floatToRawIntBits((float) iA0);
        i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
        i0 = Float.floatToRawIntBits((float) i0);
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(i0));
        ((api.android.graphics.Matrix) o1).postScale(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA0));
        return o1;
    }

    /** captureEndValues(Landroidx/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.ChangeImageTransform) self).captureValues(arg1);
        return;
    }

    /** captureStartValues(Landroidx/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.ChangeImageTransform) self).captureValues(arg1);
        return;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    if (arg2 == null) { block = 24; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 24; continue;
                case 3:
                    o0 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o1 = "android:changeImageTransform:bounds";
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                    o2 = ((api.androidx.transition.TransitionValues) arg3).values;
                    o1 = ((api.java.util.Map) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Rect.class);
                    if (o0 == null) { block = 24; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 24; continue;
                case 6:
                    arg2 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o2 = "android:changeImageTransform:matrix";
                    arg2 = ((api.java.util.Map) arg2).get(o2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.Matrix.class);
                    o3 = ((api.androidx.transition.TransitionValues) arg3).values;
                    o2 = ((api.java.util.Map) o3).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.Matrix.class);
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    if (arg2 == null) { block = 11; continue; }
                case 9:
                    i3 = ((api.android.graphics.Matrix) arg2).$equals(o2);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = 1;
                    block = 12; continue;
                case 11:
                    i3 = 0;
                    o3 = null;
                case 12:
                    i0 = ((api.android.graphics.Rect) o0).$equals(o1);
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    return arg1;
                case 15:
                    arg1 = ((api.androidx.transition.TransitionValues) arg3).view;
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    arg3 = ((api.android.widget.ImageView) arg1).getDrawable();
                    i0 = ((api.android.graphics.drawable.Drawable) arg3).getIntrinsicWidth();
                    iA3 = ((api.android.graphics.drawable.Drawable) arg3).getIntrinsicHeight();
                    if (i0 <= 0) { block = 23; continue; }
                case 16:
                    if (iA3 > 0) { block = 18; continue; }
                case 17:
                    block = 23; continue;
                case 18:
                    if (arg2 != null) { block = 20; continue; }
                case 19:
                    arg2 = api.androidx.transition.MatrixUtils.IDENTITY_MATRIX;
                case 20:
                    if (o2 != null) { block = 22; continue; }
                case 21:
                    o2 = api.androidx.transition.MatrixUtils.IDENTITY_MATRIX;
                case 22:
                    arg3 = api.androidx.transition.ChangeImageTransform.ANIMATED_TRANSFORM_PROPERTY;
                    ((api.android.util.Property) arg3).set(arg1, arg2);
                    arg1 = ((api.androidx.transition.ChangeImageTransform) self).createMatrixAnimator(arg1, arg2, o2);
                    block = 24; continue;
                case 23:
                    arg1 = ((api.androidx.transition.ChangeImageTransform) self).createNullAnimator(arg1);
                case 24:
                    return arg1;
            }
        }
    }

    /** getTransitionProperties()[Ljava/lang/String; */
    public static Object getTransitionProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ChangeImageTransform.sTransitionProperties;
        return o0;
    }
}
