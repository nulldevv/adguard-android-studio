package lowered.com.google.android.material.floatingactionbutton;

/** FloatingActionButtonImpl.java (com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) */
public final class FloatingActionButtonImpl {
    public static final int ANIM_STATE_HIDING = 1;
    public static final int ANIM_STATE_NONE = 0;
    public static final int ANIM_STATE_SHOWING = 2;
    public static final long ELEVATION_ANIM_DELAY = 100L;
    public static final long ELEVATION_ANIM_DURATION = 100L;
    /** Landroid/animation/TimeInterpolator; */
    public static Object ELEVATION_ANIM_INTERPOLATOR;
    /** [I */
    public static int[] EMPTY_STATE_SET;
    /** [I */
    public static int[] ENABLED_STATE_SET;
    /** [I */
    public static int[] FOCUSED_ENABLED_STATE_SET;
    public static final int HIDE_ANIM_DURATION_ATTR = 0;
    public static final int HIDE_ANIM_EASING_ATTR = 0;
    public static final float HIDE_ICON_SCALE = 0x1.99999a0000000p-2f;
    public static final float HIDE_OPACITY = 0x0.0p+0f;
    public static final float HIDE_SCALE = 0x1.99999a0000000p-2f;
    /** [I */
    public static int[] HOVERED_ENABLED_STATE_SET;
    /** [I */
    public static int[] HOVERED_FOCUSED_ENABLED_STATE_SET;
    /** [I */
    public static int[] PRESSED_ENABLED_STATE_SET;
    public static final float SHADOW_MULTIPLIER = 0x1.8000000000000p+0f;
    public static final int SHOW_ANIM_DURATION_ATTR = 0;
    public static final int SHOW_ANIM_EASING_ATTR = 0;
    public static final float SHOW_ICON_SCALE = 0x1.0000000000000p+0f;
    public static final float SHOW_OPACITY = 0x1.0000000000000p+0f;
    public static final float SHOW_SCALE = 0x1.0000000000000p+0f;
    public static float SPEC_HIDE_ICON_SCALE;
    public static float SPEC_HIDE_SCALE;
    public int animState;
    /** Lcom/google/android/material/floatingactionbutton/BorderDrawable; */
    public Object borderDrawable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object contentBackground;
    /** Landroid/animation/Animator; */
    public Object currentAnimator;
    public float elevation;
    public boolean ensureMinTouchTargetSize;
    /** Ljava/util/ArrayList; */
    public Object hideListeners;
    /** Lcom/google/android/material/animation/MotionSpec; */
    public Object hideMotionSpec;
    public float hoveredFocusedTranslationZ;
    public float imageMatrixScale;
    public int maxImageSize;
    public int minTouchTargetSize;
    /** Landroid/view/ViewTreeObserver$OnPreDrawListener; */
    public Object preDrawListener;
    public float pressedTranslationZ;
    /** Landroid/graphics/drawable/Drawable; */
    public Object rippleDrawable;
    public float rotation;
    public boolean shadowPaddingEnabled;
    /** Lcom/google/android/material/shadow/ShadowViewDelegate; */
    public Object shadowViewDelegate;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearance;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object shapeDrawable;
    /** Ljava/util/ArrayList; */
    public Object showListeners;
    /** Lcom/google/android/material/animation/MotionSpec; */
    public Object showMotionSpec;
    /** Lcom/google/android/material/internal/StateListAnimator; */
    public Object stateListAnimator;
    /** Landroid/graphics/Matrix; */
    public Object tmpMatrix;
    /** Landroid/graphics/Rect; */
    public Object tmpRect;
    /** Landroid/graphics/RectF; */
    public Object tmpRectF1;
    /** Landroid/graphics/RectF; */
    public Object tmpRectF2;
    /** Ljava/util/ArrayList; */
    public Object transformationCallbacks;
    /** Lcom/google/android/material/floatingactionbutton/FloatingActionButton; */
    public Object view;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ELEVATION_ANIM_INTERPOLATOR = o0;
        i0 = api.com.google.android.material.R$attr.motionDurationLong2;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.SHOW_ANIM_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.SHOW_ANIM_EASING_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionDurationMedium1;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HIDE_ANIM_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedAccelerateInterpolator;
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HIDE_ANIM_EASING_ATTR = i0;
        i0 = 0x10100a7;
        i1 = 0x101009e;
        o0 = new int[] {i0, i1};
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.PRESSED_ENABLED_STATE_SET = o0;
        i0 = 0x1010367;
        i2 = 0x101009c;
        o3 = new int[] {i0, i2, i1};
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_FOCUSED_ENABLED_STATE_SET = o3;
        o2 = new int[] {i2, i1};
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.FOCUSED_ENABLED_STATE_SET = o2;
        o0 = new int[] {i0, i1};
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_ENABLED_STATE_SET = o0;
        o0 = new int[] {i1};
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ENABLED_STATE_SET = o0;
        i0 = 0;
        o0 = null;
        o0 = new int[i0];
        api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.EMPTY_STATE_SET = o0;
        return;
    }

    /** <init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;Lcom/google/android/material/shadow/ShadowViewDelegate;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowPaddingEnabled = i0;
        i0 = 0x3f800000;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).imageMatrixScale = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).animState = i0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpRect = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpRectF1 = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpRectF2 = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpMatrix = o0;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view = arg1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowViewDelegate = arg2;
        arg2 = api.com.google.android.material.internal.StateListAnimator.$allocate();
        ((api.com.google.android.material.internal.StateListAnimator) arg2).$init();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).stateListAnimator = arg2;
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.PRESSED_ENABLED_STATE_SET;
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToPressedTranslationZAnimation) o1).$init(self);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createElevationAnimator(o1);
        ((api.com.google.android.material.internal.StateListAnimator) arg2).addState(o0, o1);
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_FOCUSED_ENABLED_STATE_SET;
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation) o1).$init(self);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createElevationAnimator(o1);
        ((api.com.google.android.material.internal.StateListAnimator) arg2).addState(o0, o1);
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.FOCUSED_ENABLED_STATE_SET;
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation) o1).$init(self);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createElevationAnimator(o1);
        ((api.com.google.android.material.internal.StateListAnimator) arg2).addState(o0, o1);
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_ENABLED_STATE_SET;
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation) o1).$init(self);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createElevationAnimator(o1);
        ((api.com.google.android.material.internal.StateListAnimator) arg2).addState(o0, o1);
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ENABLED_STATE_SET;
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ResetElevationAnimation) o1).$init(self);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createElevationAnimator(o1);
        ((api.com.google.android.material.internal.StateListAnimator) arg2).addState(o0, o1);
        o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.EMPTY_STATE_SET;
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$DisabledElevationAnimation.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$DisabledElevationAnimation) o1).$init(self);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createElevationAnimator(o1);
        ((api.com.google.android.material.internal.StateListAnimator) arg2).addState(o0, o1);
        iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getRotation());
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rotation = Float.intBitsToFloat(iA1);
        return;
    }

    /** access$002(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;I)I */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).animState = arg2;
        return arg2;
    }

    /** access$102(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;Landroid/animation/Animator;)Landroid/animation/Animator; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).currentAnimator = arg2;
        return arg2;
    }

    /** access$202(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;F)F */
    public static float access$202(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).imageMatrixScale = Float.intBitsToFloat(bits1);
        return Float.intBitsToFloat(bits1);
    }

    /** access$300(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl;FLandroid/graphics/Matrix;)V */
    public static void access$300(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) arg1).calculateImageMatrixFromScale(Float.intBitsToFloat(bits1), arg3);
        return;
    }

    /** calculateImageMatrixFromScale(FLandroid/graphics/Matrix;)V */
    public static void calculateImageMatrixFromScale(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Matrix) arg2).reset();
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).maxImageSize;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpRectF1;
                    o2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpRectF2;
                    i3 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.RectF) o1).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).maxImageSize;
                    i3 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    o0 = api.android.graphics.Matrix$ScaleToFit.CENTER;
                    ((api.android.graphics.Matrix) arg2).setRectToRect(o1, o2, o0);
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).maxImageSize;
                    i1 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    ((api.android.graphics.Matrix) arg2).postScale(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                case 3:
                    return;
            }
        }
    }

    /** createAnimator(Lcom/google/android/material/animation/MotionSpec;FFF)Landroid/animation/AnimatorSet; */
    public static Object createAnimator(Object self, Object arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null, oA3 = null, oA4 = null;
        int i3 = 0, i5 = 0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
        o2 = api.android.view.View.ALPHA;
        i3 = 1;
        o4 = new float[i3];
        i5 = 0;
        o5 = null;
        ((float[]) o4)[i5] = Float.intBitsToFloat(bits2);
        oA2 = api.android.animation.ObjectAnimator.ofFloat(o1, o2, o4);
        o1 = "opacity";
        o1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getTiming(o1);
        ((api.com.google.android.material.animation.MotionTiming) o1).apply(oA2);
        ((api.java.util.List) o0).add(oA2);
        oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
        o1 = api.android.view.View.SCALE_X;
        o2 = new float[i3];
        ((float[]) o2)[i5] = Float.intBitsToFloat(bits3);
        oA2 = api.android.animation.ObjectAnimator.ofFloat(oA2, o1, o2);
        o1 = "scale";
        o2 = ((api.com.google.android.material.animation.MotionSpec) arg1).getTiming(o1);
        ((api.com.google.android.material.animation.MotionTiming) o2).apply(oA2);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).workAroundOreoBug(oA2);
        ((api.java.util.List) o0).add(oA2);
        oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
        o2 = api.android.view.View.SCALE_Y;
        o3 = new float[i3];
        ((float[]) o3)[i5] = Float.intBitsToFloat(bits3);
        oA2 = api.android.animation.ObjectAnimator.ofFloat(oA2, o2, o3);
        oA3 = ((api.com.google.android.material.animation.MotionSpec) arg1).getTiming(o1);
        ((api.com.google.android.material.animation.MotionTiming) oA3).apply(oA2);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).workAroundOreoBug(oA2);
        ((api.java.util.List) o0).add(oA2);
        oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpMatrix;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).calculateImageMatrixFromScale(Float.intBitsToFloat(bits4), oA2);
        oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
        oA3 = api.com.google.android.material.animation.ImageMatrixProperty.$allocate();
        ((api.com.google.android.material.animation.ImageMatrixProperty) oA3).$init();
        oA4 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3.$allocate();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3) oA4).$init(self);
        o1 = api.android.graphics.Matrix.$allocate();
        o2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpMatrix;
        ((api.android.graphics.Matrix) o1).$init(o2);
        o1 = new api.android.graphics.Matrix[] {(api.android.graphics.Matrix) o1};
        oA2 = api.android.animation.ObjectAnimator.ofObject$2(oA2, oA3, oA4, o1);
        oA3 = "iconScale";
        arg1 = ((api.com.google.android.material.animation.MotionSpec) arg1).getTiming(oA3);
        ((api.com.google.android.material.animation.MotionTiming) arg1).apply(oA2);
        ((api.java.util.List) o0).add(oA2);
        arg1 = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) arg1).$init();
        api.com.google.android.material.animation.AnimatorSetCompat.playTogether(arg1, o0);
        return arg1;
    }

    /** createDefaultAnimator(FFFII)Landroid/animation/AnimatorSet; */
    public static Object createDefaultAnimator(Object self, float arg1, float arg2, float arg3, int arg4, int arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l0 = 0L;
        o10 = self;
        o11 = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) o11).$init();
        o12 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o12).$init();
        i0 = 2;
        o0 = new float[i0];
        ((float[]) o0)[0] = Float.intBitsToFloat(0);
        ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
        o13 = api.android.animation.ValueAnimator.ofFloat(o0);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).view;
        i2 = Float.floatToRawIntBits(((api.android.view.View) o0).getAlpha());
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).view;
        i4 = Float.floatToRawIntBits(((api.android.view.View) o0).getScaleX());
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).view;
        i6 = Float.floatToRawIntBits(((api.android.view.View) o0).getScaleY());
        i7 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).imageMatrixScale);
        o9 = api.android.graphics.Matrix.$allocate();
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).tmpMatrix;
        ((api.android.graphics.Matrix) o9).$init(o0);
        o14 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$4.$allocate();
        o0 = o14;
        o1 = self;
        i3 = bits1;
        i5 = bits2;
        i8 = bits3;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$4) o0).$init(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9);
        ((api.android.animation.ValueAnimator) o13).addUpdateListener(o14);
        ((api.java.util.List) o12).add(o13);
        api.com.google.android.material.animation.AnimatorSetCompat.playTogether(o11, o12);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).view;
        o0 = ((api.android.view.View) o0).getContext();
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).view;
        o1 = ((api.android.view.View) o1).getContext();
        o1 = ((api.android.content.Context) o1).getResources();
        i2 = api.com.google.android.material.R$integer.material_motion_duration_long_1;
        i1 = ((api.android.content.res.Resources) o1).getInteger(i2);
        i2 = arg4;
        i0 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(o0, i2, i1);
        l0 = (long) i0;
        ((api.android.animation.AnimatorSet) o11).setDuration(l0);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o10).view;
        o0 = ((api.android.view.View) o0).getContext();
        o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        i2 = arg5;
        o0 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o0, i2, o1);
        ((api.android.animation.AnimatorSet) o11).setInterpolator(o0);
        return o11;
    }

    /** createElevationAnimator(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$ShadowAnimatorImpl;)Landroid/animation/ValueAnimator; */
    public static Object createElevationAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        long l1 = 0L;
        o0 = api.android.animation.ValueAnimator.$allocate();
        ((api.android.animation.ValueAnimator) o0).$init();
        o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ELEVATION_ANIM_INTERPOLATOR;
        ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
        l1 = 100L;
        ((api.android.animation.ValueAnimator) o0).setDuration(l1);
        ((api.android.animation.Animator) o0).addListener(arg1);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(arg1);
        iA1 = 2;
        arg1 = new float[iA1];
        ((float[]) arg1)[0] = Float.intBitsToFloat(0);
        ((float[]) arg1)[1] = Float.intBitsToFloat(1065353216);
        ((api.android.animation.ValueAnimator) o0).setFloatValues(arg1);
        return o0;
    }

    /** getOrCreatePreDrawListener()Landroid/view/ViewTreeObserver$OnPreDrawListener; */
    public static Object getOrCreatePreDrawListener(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).preDrawListener;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$6.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$6) o0).$init(self);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).preDrawListener = o0;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).preDrawListener;
                    return o0;
            }
        }
    }

    /** shouldAnimateVisibilityChange()Z */
    public static int shouldAnimateVisibilityChange(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i0 = ((api.android.view.View) o0).isInEditMode();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** workAroundOreoBug(Landroid/animation/ObjectAnimator;)V */
    public static void workAroundOreoBug(Object self, Object arg1) throws Throwable {
        return;
    }

    /** addOnHideAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnHideAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideListeners = o0;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** addOnShowAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void addOnShowAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showListeners = o0;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showListeners;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** addTransformationCallback(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalTransformationCallback;)V */
    public static void addTransformationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).transformationCallbacks;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).transformationCallbacks = o0;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).transformationCallbacks;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** createShapeDrawable()Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object createShapeDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeAppearance;
        o0 = api.androidx.core.util.Preconditions.checkNotNull(o0);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.ShapeAppearanceModel.class);
        o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init(o0);
        return o1;
    }

    /** getContentBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getContentBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).contentBackground;
        return o0;
    }

    /** getElevation()F */
    public static float getElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).elevation);
        return Float.intBitsToFloat(i0);
    }

    /** getEnsureMinTouchTargetSize()Z */
    public static int getEnsureMinTouchTargetSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).ensureMinTouchTargetSize;
        return i0;
    }

    /** getHideMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getHideMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideMotionSpec;
        return o0;
    }

    /** getHoveredFocusedTranslationZ()F */
    public static float getHoveredFocusedTranslationZ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hoveredFocusedTranslationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getPadding(Landroid/graphics/Rect;)V */
    public static void getPadding(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).ensureMinTouchTargetSize;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).minTouchTargetSize;
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) o1).getSizeDimension();
                    i0 = i0 - i1;
                    i0 = i0 / 2;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowPaddingEnabled;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).getElevation());
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).pressedTranslationZ);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
                    i2 = (int) Double.longBitsToDouble(l2);
                    i2 = api.java.lang.Math.max(i0, i2);
                    i3 = 0x3fc00000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l3)));
                    i1 = (int) Double.longBitsToDouble(l3);
                    i0 = api.java.lang.Math.max(i0, i1);
                    ((api.android.graphics.Rect) arg1).set(i2, i0, i2, i0);
                    return;
            }
        }
    }

    /** getPressedTranslationZ()F */
    public static float getPressedTranslationZ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).pressedTranslationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getShapeAppearance()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeAppearance;
        return o0;
    }

    /** getShowMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getShowMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showMotionSpec;
        return o0;
    }

    /** hide(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener;Z)V */
    public static void hide(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).isOrWillBeHidden();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).currentAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.Animator) o0).cancel();
                case 4:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shouldAnimateVisibilityChange();
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideMotionSpec;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createAnimator(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    block = 8; continue;
                case 7:
                    i5 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HIDE_ANIM_DURATION_ATTR;
                    i6 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HIDE_ANIM_EASING_ATTR;
                    i2 = 0;
                    o2 = null;
                    i3 = 0x3ecccccd;
                    i4 = 0x3ecccccd;
                    o1 = self;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o1).createDefaultAnimator(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i5, i6);
                case 8:
                    o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$1) o1).$init(self, arg2, arg1);
                    ((api.android.animation.Animator) o0).addListener(o1);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideListeners;
                    if (arg1 == null) { block = 12; continue; }
                case 9:
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    oA2 = ((api.java.util.Iterator) arg1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator) o0).addListener(oA2);
                    block = 10; continue;
                case 12:
                    ((api.android.animation.AnimatorSet) o0).start();
                    block = 18; continue;
                case 13:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    i1 = 8;
                    block = 16; continue;
                case 15:
                    i1 = 4;
                case 16:
                    ((api.com.google.android.material.internal.VisibilityAwareImageButton) o0).internalSetVisibility(i1, arg2);
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener) arg1).onHidden();
                case 18:
                    return;
            }
        }
    }

    /** initializeBackgroundDrawable(Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Landroid/content/res/ColorStateList;I)V */
    public static void initializeBackgroundDrawable(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA4 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createShapeDrawable();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable = oA4;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA4).setTintList(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setTintMode(arg2);
                case 2:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    iA2 = -12303292;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).setShadowColor(iA2);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    arg2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    arg2 = ((api.android.view.View) arg2).getContext();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) arg1).initializeElevationOverlay(arg2);
                    arg1 = api.com.google.android.material.ripple.RippleDrawableCompat.$allocate();
                    arg2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    arg2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) arg2).getShapeAppearanceModel();
                    ((api.com.google.android.material.ripple.RippleDrawableCompat) arg1).$init(arg2);
                    arg2 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(arg3);
                    ((api.com.google.android.material.ripple.RippleDrawableCompat) arg1).setTintList(arg2);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rippleDrawable = arg1;
                    arg2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    arg2 = api.androidx.core.util.Preconditions.checkNotNull(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.drawable.Drawable.class);
                    iA3 = 2;
                    arg3 = new api.android.graphics.drawable.Drawable[iA3];
                    arg4 = 0;
                    oA4 = null;
                    ((Object[]) arg3)[arg4] = arg2;
                    iA2 = 1;
                    ((Object[]) arg3)[iA2] = arg1;
                    arg1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    ((api.android.graphics.drawable.LayerDrawable) arg1).$init(arg3);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).contentBackground = arg1;
                    return;
            }
        }
    }

    /** isOrWillBeHidden()Z */
    public static int isOrWillBeHidden(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).animState;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).animState;
                    i3 = 2;
                    if (i0 == i3) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** isOrWillBeShown()Z */
    public static int isOrWillBeShown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).animState;
                    i3 = 2;
                    if (i0 != i3) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).animState;
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** jumpDrawableToCurrentState()V */
    public static void jumpDrawableToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).stateListAnimator;
        ((api.com.google.android.material.internal.StateListAnimator) o0).jumpToCurrentState();
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    api.com.google.android.material.shape.MaterialShapeUtils.setParentAbsoluteElevation(o1, o0);
                case 2:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).requirePreDrawListener();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).getOrCreatePreDrawListener();
                    ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
                case 4:
                    return;
            }
        }
    }

    /** onCompatShadowChanged()V */
    public static void onCompatShadowChanged(Object self) throws Throwable {
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).preDrawListener;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewTreeObserver) o0).removeOnPreDrawListener(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).preDrawListener = o0;
                case 2:
                    return;
            }
        }
    }

    /** onDrawableStateChanged([I)V */
    public static void onDrawableStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).stateListAnimator;
        ((api.com.google.android.material.internal.StateListAnimator) o0).setState(arg1);
        return;
    }

    /** onElevationsChanged(FFF)V */
    public static void onElevationsChanged(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).updatePadding();
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).updateShapeElevation(Float.intBitsToFloat(bits1));
        return;
    }

    /** onPaddingUpdated(Landroid/graphics/Rect;)V */
    public static void onPaddingUpdated(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).contentBackground;
                    o1 = "Didn\'t initialize content background";
                    api.androidx.core.util.Preconditions.checkNotNull(o0, o1);
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shouldAddPadding();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.drawable.InsetDrawable.$allocate();
                    o2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).contentBackground;
                    i3 = ((api.android.graphics.Rect) arg1).left;
                    i4 = ((api.android.graphics.Rect) arg1).top;
                    i5 = ((api.android.graphics.Rect) arg1).right;
                    i6 = ((api.android.graphics.Rect) arg1).bottom;
                    o1 = o0;
                    ((api.android.graphics.drawable.InsetDrawable) o1).$init(o2, i3, i4, i5, i6);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowViewDelegate;
                    ((api.com.google.android.material.shadow.ShadowViewDelegate) arg1).setBackgroundDrawable(o0);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowViewDelegate;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).contentBackground;
                    ((api.com.google.android.material.shadow.ShadowViewDelegate) arg1).setBackgroundDrawable(o0);
                case 3:
                    return;
            }
        }
    }

    /** onPreDraw()V */
    public static void onPreDraw(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getRotation());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rotation);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rotation = Float.intBitsToFloat(i0);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).updateFromViewRotation();
                case 2:
                    return;
            }
        }
    }

    /** onScaleChanged()V */
    public static void onScaleChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).transformationCallbacks;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalTransformationCallback.class);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalTransformationCallback) o1).onScaleChanged();
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** onTranslationChanged()V */
    public static void onTranslationChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).transformationCallbacks;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalTransformationCallback.class);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalTransformationCallback) o1).onTranslationChanged();
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** removeOnHideAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnHideAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    return;
            }
        }
    }

    /** removeOnShowAnimationListener(Landroid/animation/Animator$AnimatorListener;)V */
    public static void removeOnShowAnimationListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    return;
            }
        }
    }

    /** removeTransformationCallback(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalTransformationCallback;)V */
    public static void removeTransformationCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).transformationCallbacks;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    return;
            }
        }
    }

    /** requirePreDrawListener()Z */
    public static int requirePreDrawListener(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** setBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setTintList(arg1);
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).borderDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.floatingactionbutton.BorderDrawable) o0).setBorderTint(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).elevation);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).elevation = Float.intBitsToFloat(bits1);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hoveredFocusedTranslationZ);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).pressedTranslationZ);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).onElevationsChanged(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 2:
                    return;
            }
        }
    }

    /** setEnsureMinTouchTargetSize(Z)V */
    public static void setEnsureMinTouchTargetSize(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).ensureMinTouchTargetSize = arg1;
        return;
    }

    /** setHideMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setHideMotionSpec(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hideMotionSpec = arg1;
        return;
    }

    /** setHoveredFocusedTranslationZ(F)V */
    public static void setHoveredFocusedTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hoveredFocusedTranslationZ);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hoveredFocusedTranslationZ = Float.intBitsToFloat(bits1);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).elevation);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).pressedTranslationZ);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).onElevationsChanged(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                case 2:
                    return;
            }
        }
    }

    /** setImageMatrixScale(F)V */
    public static void setImageMatrixScale(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).imageMatrixScale = Float.intBitsToFloat(bits1);
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpMatrix;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).calculateImageMatrixFromScale(Float.intBitsToFloat(bits1), o0);
        oA1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
        ((api.android.widget.ImageView) oA1).setImageMatrix(o0);
        return;
    }

    /** setMaxImageSize(I)V */
    public static void setMaxImageSize(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).maxImageSize;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).maxImageSize = arg1;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).updateImageMatrixScale();
                case 2:
                    return;
            }
        }
    }

    /** setMinTouchTargetSize(I)V */
    public static void setMinTouchTargetSize(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).minTouchTargetSize = arg1;
        return;
    }

    /** setPressedTranslationZ(F)V */
    public static void setPressedTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).pressedTranslationZ);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).pressedTranslationZ = Float.intBitsToFloat(bits1);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).elevation);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).hoveredFocusedTranslationZ);
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).onElevationsChanged(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rippleDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(arg1);
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setShadowPaddingEnabled(Z)V */
    public static void setShadowPaddingEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowPaddingEnabled = arg1;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).updatePadding();
        return;
    }

    /** setShapeAppearance(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearance(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeAppearance = arg1;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rippleDrawable;
                    i1 = (o0 instanceof api.com.google.android.material.shape.Shapeable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.shape.Shapeable.class);
                    ((api.com.google.android.material.shape.Shapeable) o0).setShapeAppearanceModel(arg1);
                case 4:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).borderDrawable;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.floatingactionbutton.BorderDrawable) o0).setShapeAppearanceModel(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setShowMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setShowMotionSpec(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showMotionSpec = arg1;
        return;
    }

    /** shouldAddPadding()Z */
    public static int shouldAddPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** shouldExpandBoundsForA11y()Z */
    public static int shouldExpandBoundsForA11y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).ensureMinTouchTargetSize;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) o0).getSizeDimension();
                    i1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).minTouchTargetSize;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** show(Lcom/google/android/material/floatingactionbutton/FloatingActionButtonImpl$InternalVisibilityChangedListener;Z)V */
    public static void show(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).isOrWillBeShown();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).currentAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.Animator) o0).cancel();
                case 4:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showMotionSpec;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = i1;
                case 7:
                    i2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shouldAnimateVisibilityChange();
                    i3 = 0x3f800000;
                    if (i2 == 0) { block = 26; continue; }
                case 8:
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i1 = ((api.android.view.View) o1).getVisibility();
                    if (i1 == 0) { block = 18; continue; }
                case 9:
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o1).setAlpha(Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    i4 = 0x3ecccccd;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i5 = i4;
                    block = 12; continue;
                case 11:
                    i5 = i2;
                case 12:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) o1).setScaleY(Float.intBitsToFloat(i5));
                    o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i5 = i4;
                    block = 15; continue;
                case 14:
                    i5 = i2;
                case 15:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) o1).setScaleX(Float.intBitsToFloat(i5));
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    i2 = i4;
                case 17:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).setImageMatrixScale(Float.intBitsToFloat(i2));
                case 18:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showMotionSpec;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).createAnimator(o0, Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
                    block = 21; continue;
                case 20:
                    i5 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.SHOW_ANIM_DURATION_ATTR;
                    i6 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.SHOW_ANIM_EASING_ATTR;
                    i2 = 0x3f800000;
                    i3 = 0x3f800000;
                    i4 = 0x3f800000;
                    o1 = self;
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) o1).createDefaultAnimator(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i5, i6);
                case 21:
                    o1 = api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2.$allocate();
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$2) o1).$init(self, arg2, arg1);
                    ((api.android.animation.Animator) o0).addListener(o1);
                    arg1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).showListeners;
                    if (arg1 == null) { block = 25; continue; }
                case 22:
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 23:
                    arg2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg2 == 0) { block = 25; continue; }
                case 24:
                    oA2 = ((api.java.util.Iterator) arg1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.android.animation.Animator$AnimatorListener.class);
                    ((api.android.animation.Animator) o0).addListener(oA2);
                    block = 23; continue;
                case 25:
                    ((api.android.animation.AnimatorSet) o0).start();
                    block = 28; continue;
                case 26:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    ((api.com.google.android.material.internal.VisibilityAwareImageButton) o0).internalSetVisibility(i1, arg2);
                    oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    ((api.android.view.View) oA2).setAlpha(Float.intBitsToFloat(i3));
                    oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) oA2).setScaleY(Float.intBitsToFloat(i3));
                    oA2 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).view;
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButton) oA2).setScaleX(Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).setImageMatrixScale(Float.intBitsToFloat(i3));
                    if (arg1 == null) { block = 28; continue; }
                case 27:
                    ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener) arg1).onShown();
                case 28:
                    return;
            }
        }
    }

    /** updateFromViewRotation()V */
    public static void updateFromViewRotation(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).rotation);
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShadowCompatRotation(i1);
                case 2:
                    return;
            }
        }
    }

    /** updateImageMatrixScale()V */
    public static void updateImageMatrixScale(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).imageMatrixScale);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).setImageMatrixScale(Float.intBitsToFloat(i0));
        return;
    }

    /** updatePadding()V */
    public static void updatePadding(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).tmpRect;
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).getPadding(o0);
        ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).onPaddingUpdated(o0);
        o1 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shadowViewDelegate;
        i2 = ((api.android.graphics.Rect) o0).left;
        i3 = ((api.android.graphics.Rect) o0).top;
        i4 = ((api.android.graphics.Rect) o0).right;
        i0 = ((api.android.graphics.Rect) o0).bottom;
        ((api.com.google.android.material.shadow.ShadowViewDelegate) o1).setShadowPadding(i2, i3, i4, i0);
        return;
    }

    /** updateShapeElevation(F)V */
    public static void updateShapeElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.FloatingActionButtonImpl) self).shapeDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(bits1));
                case 2:
                    return;
            }
        }
    }
}
