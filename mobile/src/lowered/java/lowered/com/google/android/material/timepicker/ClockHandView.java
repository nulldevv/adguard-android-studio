package lowered.com.google.android.material.timepicker;

/** ClockHandView.java (com.google.android.material.timepicker.ClockHandView) */
public final class ClockHandView {
    public static final int DEFAULT_ANIMATION_DURATION = 200;
    public boolean animatingOnTouchUp;
    public int animationDuration;
    /** Landroid/animation/TimeInterpolator; */
    public Object animationInterpolator;
    public float centerDotRadius;
    public boolean changedDuringTouch;
    public int circleRadius;
    public int currentLevel;
    public double degRad;
    public float downX;
    public float downY;
    public boolean isInTapRegion;
    public boolean isMultiLevel;
    /** Ljava/util/List; */
    public Object listeners;
    /** Lcom/google/android/material/timepicker/ClockHandView$OnActionUpListener; */
    public Object onActionUpListener;
    public float originalDeg;
    /** Landroid/graphics/Paint; */
    public Object paint;
    /** Landroid/animation/ValueAnimator; */
    public Object rotationAnimator;
    public int scaledTouchSlop;
    /** Landroid/graphics/RectF; */
    public Object selectorBox;
    public int selectorRadius;
    public int selectorStrokeWidth;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.ClockHandView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialClockStyle;
        ((api.com.google.android.material.timepicker.ClockHandView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        o0 = api.android.animation.ValueAnimator.$allocate();
        ((api.android.animation.ValueAnimator) o0).$init();
        ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.timepicker.ClockHandView) self).listeners = o0;
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.com.google.android.material.timepicker.ClockHandView) self).paint = o0;
        o1 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o1).$init();
        ((api.com.google.android.material.timepicker.ClockHandView) self).selectorBox = o1;
        i1 = 1;
        ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel = i1;
        o2 = api.com.google.android.material.R$styleable.ClockHandView;
        i3 = api.com.google.android.material.R$style.Widget_MaterialComponents_TimePicker_Clock;
        arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o2, arg3, i3);
        arg3 = api.com.google.android.material.R$attr.motionDurationLong2;
        i2 = 200;
        arg3 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg1, arg3, i2);
        ((api.com.google.android.material.timepicker.ClockHandView) self).animationDuration = arg3;
        arg3 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        o2 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        oA3 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(arg1, arg3, o2);
        ((api.com.google.android.material.timepicker.ClockHandView) self).animationInterpolator = oA3;
        arg3 = api.com.google.android.material.R$styleable.ClockHandView_materialCircleRadius;
        i2 = 0;
        o2 = null;
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i2);
        ((api.com.google.android.material.timepicker.ClockHandView) self).circleRadius = arg3;
        arg3 = api.com.google.android.material.R$styleable.ClockHandView_selectorSize;
        arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i2);
        ((api.com.google.android.material.timepicker.ClockHandView) self).selectorRadius = arg3;
        oA3 = ((api.android.view.View) self).getResources();
        i3 = api.com.google.android.material.R$dimen.material_clock_hand_stroke_width;
        i3 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(i3);
        ((api.com.google.android.material.timepicker.ClockHandView) self).selectorStrokeWidth = i3;
        i3 = api.com.google.android.material.R$dimen.material_clock_hand_center_dot_radius;
        arg3 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(i3);
        arg3 = Float.floatToRawIntBits((float) arg3);
        ((api.com.google.android.material.timepicker.ClockHandView) self).centerDotRadius = Float.intBitsToFloat(arg3);
        arg3 = api.com.google.android.material.R$styleable.ClockHandView_clockHandColor;
        arg3 = ((api.android.content.res.TypedArray) arg2).getColor(arg3, i2);
        ((api.android.graphics.Paint) o0).setAntiAlias(i1);
        ((api.android.graphics.Paint) o0).setColor(arg3);
        arg3 = 0;
        oA3 = null;
        ((api.com.google.android.material.timepicker.ClockHandView) self).setHandRotation(Float.intBitsToFloat(arg3));
        arg1 = api.android.view.ViewConfiguration.get(arg1);
        iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
        ((api.com.google.android.material.timepicker.ClockHandView) self).scaledTouchSlop = iA1;
        iA1 = 2;
        api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, iA1);
        ((api.android.content.res.TypedArray) arg2).recycle();
        return;
    }

    /** a(Lcom/google/android/material/timepicker/ClockHandView;Landroid/animation/ValueAnimator;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockHandView) arg1).lambda$setHandRotation$0(arg2);
        return;
    }

    /** adjustLevel(FF)V */
    public static void adjustLevel(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = 2;
                    i0 = i0 / i1;
                    i2 = ((api.android.view.View) self).getHeight();
                    i2 = i2 / i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits((float) i2);
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.math.MathUtils.dist(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    bits2 = ((api.com.google.android.material.timepicker.ClockHandView) self).getLeveledCircleRadius(i1);
                    o0 = ((api.android.view.View) self).getContext();
                    i2 = 12;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(o0, i2));
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i0));
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 > 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 1;
                case 3:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel = i1;
                    return;
            }
        }
    }

    /** drawSelector(Landroid/graphics/Canvas;)V */
    public static void drawSelector(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        i0 = ((api.android.view.View) self).getHeight();
        i0 = i0 / 2;
        i1 = ((api.android.view.View) self).getWidth();
        i1 = i1 / 2;
        i2 = ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel;
        i2 = ((api.com.google.android.material.timepicker.ClockHandView) self).getLeveledCircleRadius(i2);
        i9 = Float.floatToRawIntBits((float) i1);
        i3 = Float.floatToRawIntBits((float) i2);
        l4 = Double.doubleToRawLongBits(((api.com.google.android.material.timepicker.ClockHandView) self).degRad);
        l4 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l4)));
        i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i9));
        i10 = Float.floatToRawIntBits((float) i0);
        l5 = Double.doubleToRawLongBits(((api.com.google.android.material.timepicker.ClockHandView) self).degRad);
        l5 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l5)));
        i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i5));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i10));
        o5 = ((api.com.google.android.material.timepicker.ClockHandView) self).paint;
        i6 = 0;
        o6 = null;
        ((api.android.graphics.Paint) o5).setStrokeWidth(Float.intBitsToFloat(i6));
        i5 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorRadius;
        i5 = Float.floatToRawIntBits((float) i5);
        o6 = ((api.com.google.android.material.timepicker.ClockHandView) self).paint;
        ((api.android.graphics.Canvas) arg1).drawCircle(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3), Float.intBitsToFloat(i5), o6);
        l3 = Double.doubleToRawLongBits(((api.com.google.android.material.timepicker.ClockHandView) self).degRad);
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l3)));
        l5 = Double.doubleToRawLongBits(((api.com.google.android.material.timepicker.ClockHandView) self).degRad);
        l5 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l5)));
        i7 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorRadius;
        i2 = i2 - i7;
        i2 = Float.floatToRawIntBits((float) i2);
        l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
        i2 = (int) Double.longBitsToDouble(l5);
        i1 = i1 + i2;
        i6 = Float.floatToRawIntBits((float) i1);
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l3));
        i1 = (int) Double.longBitsToDouble(l7);
        i0 = i0 + i1;
        i7 = Float.floatToRawIntBits((float) i0);
        o0 = ((api.com.google.android.material.timepicker.ClockHandView) self).paint;
        i1 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorStrokeWidth;
        i1 = Float.floatToRawIntBits((float) i1);
        ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i1));
        o8 = ((api.com.google.android.material.timepicker.ClockHandView) self).paint;
        o3 = arg1;
        i4 = i9;
        i5 = i10;
        ((api.android.graphics.Canvas) o3).drawLine(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).centerDotRadius);
        o1 = ((api.com.google.android.material.timepicker.ClockHandView) self).paint;
        ((api.android.graphics.Canvas) arg1).drawCircle(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i0), o1);
        return;
    }

    /** getDegreesFromXY(FF)I */
    public static int getDegreesFromXY(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0;
        long l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = i0 / 2;
                    i1 = ((api.android.view.View) self).getHeight();
                    i1 = i1 / 2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) i1);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(lA1), Double.longBitsToDouble(l2)));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(lA1)));
                    bits1 = (int) Double.longBitsToDouble(lA1);
                    bits2 = bits1 + 90;
                    if (bits2 >= 0) { block = 2; continue; }
                case 1:
                    bits2 = bits1 + 450;
                case 2:
                    return bits2;
            }
        }
    }

    /** getLeveledCircleRadius(I)I */
    public static int getLeveledCircleRadius(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.timepicker.ClockHandView) self).circleRadius;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = 0x3f28f5c3;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(arg1));
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.timepicker.ClockHandView) self).circleRadius;
                case 3:
                    return arg1;
            }
        }
    }

    /** getValuesForAnimation(F)Landroid/util/Pair; */
    public static Object getValuesForAnimation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).getHandRotation());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i2 = 0x43340000;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 7; continue; }
                case 1:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    i3 = 0x43b40000;
                    if (i1 <= 0) { block = 4; continue; }
                case 2:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i3));
                case 4:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 7; continue; }
                case 5:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                case 7:
                    o1 = api.android.util.Pair.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
                    ((api.android.util.Pair) o1).$init(o0, oA1);
                    return o1;
            }
        }
    }

    /** handleTouchInput(FFZZZ)Z */
    public static int handleTouchInput(Object self, float arg1, float arg2, int arg3, int arg4, int arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = ((api.com.google.android.material.timepicker.ClockHandView) self).getDegreesFromXY(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).getHandRotation());
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (bits2 == 0) { block = 2; continue; }
                case 1:
                    bits2 = i1;
                    block = 3; continue;
                case 2:
                    bits2 = i0;
                case 3:
                    if (arg4 == 0) { block = 6; continue; }
                case 4:
                    if (bits2 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    if (bits2 != 0) { block = 10; continue; }
                case 7:
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    return i0;
                case 10:
                    if (arg5 == 0) { block = 13; continue; }
                case 11:
                    bits2 = ((api.com.google.android.material.timepicker.ClockHandView) self).animatingOnTouchUp;
                    if (bits2 == 0) { block = 13; continue; }
                case 12:
                    i0 = i1;
                case 13:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).setHandRotation(Float.intBitsToFloat(bits1), i0);
                    return i1;
            }
        }
    }

    /** lambda$setHandRotation$0(Landroid/animation/ValueAnimator;)V */
    public static void lambda$setHandRotation$0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        i0 = 1;
        ((api.com.google.android.material.timepicker.ClockHandView) self).setHandRotationInternal(Float.intBitsToFloat(iA1), i0);
        return;
    }

    /** setHandRotationInternal(FZ)V */
    public static void setHandRotationInternal(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x43b40000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) % Float.intBitsToFloat(i0));
                    ((api.com.google.android.material.timepicker.ClockHandView) self).originalDeg = Float.intBitsToFloat(bits1);
                    i0 = 0x42b40000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
                    ((api.com.google.android.material.timepicker.ClockHandView) self).degRad = Double.longBitsToDouble(l0);
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = i0 / 2;
                    i1 = ((api.android.view.View) self).getWidth();
                    i1 = i1 / 2;
                    i2 = ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel;
                    i2 = ((api.com.google.android.material.timepicker.ClockHandView) self).getLeveledCircleRadius(i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    l3 = Double.doubleToRawLongBits(((api.com.google.android.material.timepicker.ClockHandView) self).degRad);
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l3)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits((float) i0);
                    l3 = Double.doubleToRawLongBits(((api.com.google.android.material.timepicker.ClockHandView) self).degRad);
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l3)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    o2 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorBox;
                    i3 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorRadius;
                    i4 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits((float) i3);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i5));
                    i6 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.timepicker.ClockHandView) self).listeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.timepicker.ClockHandView$OnRotateListener.class);
                    ((api.com.google.android.material.timepicker.ClockHandView$OnRotateListener) o1).onRotate(Float.intBitsToFloat(bits1), arg2);
                    block = 1; continue;
                case 3:
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** addOnRotateListener(Lcom/google/android/material/timepicker/ClockHandView$OnRotateListener;)V */
    public static void addOnRotateListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ClockHandView) self).listeners;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** getCurrentLevel()I */
    public static int getCurrentLevel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel;
        return i0;
    }

    /** getCurrentSelectorBox()Landroid/graphics/RectF; */
    public static Object getCurrentSelectorBox(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorBox;
        return o0;
    }

    /** getHandRotation()F */
    public static float getHandRotation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).originalDeg);
        return Float.intBitsToFloat(i0);
    }

    /** getSelectorRadius()I */
    public static int getSelectorRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.timepicker.ClockHandView) self).selectorRadius;
        return i0;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$onDraw(arg1);
        ((api.com.google.android.material.timepicker.ClockHandView) self).drawSelector(arg1);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    arg1 = ((api.android.animation.ValueAnimator) oA1).isRunning();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).getHandRotation());
                    ((api.com.google.android.material.timepicker.ClockHandView) self).setHandRotation(Float.intBitsToFloat(arg1));
                case 2:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i7 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i8 = 1;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    if (i0 == i8) { block = 4; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    i0 = i1;
                    i4 = i0;
                    i5 = i4;
                    block = 14; continue;
                case 4:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).downX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockHandView) self).downY);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i3));
                    i3 = (int) Float.intBitsToFloat(i3);
                    i2 = i2 * i2;
                    i3 = i3 * i3;
                    i2 = i2 + i3;
                    i3 = ((api.com.google.android.material.timepicker.ClockHandView) self).scaledTouchSlop;
                    if (i2 <= i3) { block = 6; continue; }
                case 5:
                    i2 = i8;
                    block = 7; continue;
                case 6:
                    i2 = i1;
                case 7:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).isInTapRegion = i2;
                    i2 = ((api.com.google.android.material.timepicker.ClockHandView) self).changedDuringTouch;
                    if (i0 != i8) { block = 9; continue; }
                case 8:
                    i0 = i8;
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    i3 = ((api.com.google.android.material.timepicker.ClockHandView) self).isMultiLevel;
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).adjustLevel(Float.intBitsToFloat(i7), Float.intBitsToFloat(iA1));
                case 12:
                    i5 = i1;
                    i4 = i2;
                    block = 14; continue;
                case 13:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).downX = Float.intBitsToFloat(i7);
                    ((api.com.google.android.material.timepicker.ClockHandView) self).downY = Float.intBitsToFloat(iA1);
                    ((api.com.google.android.material.timepicker.ClockHandView) self).isInTapRegion = i8;
                    ((api.com.google.android.material.timepicker.ClockHandView) self).changedDuringTouch = i1;
                    i0 = i1;
                    i4 = i0;
                    i5 = i8;
                case 14:
                    i9 = ((api.com.google.android.material.timepicker.ClockHandView) self).changedDuringTouch;
                    o1 = self;
                    i2 = i7;
                    i3 = iA1;
                    i6 = i0;
                    i1 = ((api.com.google.android.material.timepicker.ClockHandView) o1).handleTouchInput(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, i6);
                    i1 = i1 | i9;
                    ((api.com.google.android.material.timepicker.ClockHandView) self).changedDuringTouch = i1;
                    if (i1 == 0) { block = 18; continue; }
                case 15:
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.com.google.android.material.timepicker.ClockHandView) self).onActionUpListener;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    iA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).getDegreesFromXY(Float.intBitsToFloat(i7), Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i1 = ((api.com.google.android.material.timepicker.ClockHandView) self).isInTapRegion;
                    ((api.com.google.android.material.timepicker.ClockHandView$OnActionUpListener) o0).onActionUp(Float.intBitsToFloat(iA1), i1);
                case 18:
                    return i8;
            }
        }
    }

    /** setAnimateOnTouchUp(Z)V */
    public static void setAnimateOnTouchUp(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockHandView) self).animatingOnTouchUp = arg1;
        return;
    }

    /** setCircleRadius(I)V */
    public static void setCircleRadius(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockHandView) self).circleRadius = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setCurrentLevel(I)V */
    public static void setCurrentLevel(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setHandRotation(F)V */
    public static void setHandRotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.ClockHandView) self).setHandRotation(Float.intBitsToFloat(bits1), i0);
        return;
    }

    /** setHandRotation(FZ)V */
    public static void setHandRotation$2(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o1).cancel();
                case 2:
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).setHandRotationInternal(Float.intBitsToFloat(bits1), i0);
                    return;
                case 4:
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).getValuesForAnimation(Float.intBitsToFloat(bits1));
                    oA2 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    o1 = ((api.android.util.Pair) oA1).first;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    oA1 = ((api.android.util.Pair) oA1).second;
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    bits1 = Float.floatToRawIntBits(((api.java.lang.Float) oA1).floatValue());
                    i2 = 2;
                    o2 = new float[i2];
                    ((float[]) o2)[i0] = Float.intBitsToFloat(i1);
                    i0 = 1;
                    ((float[]) o2)[i0] = Float.intBitsToFloat(bits1);
                    ((api.android.animation.ValueAnimator) oA2).setFloatValues(o2);
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    arg2 = ((api.com.google.android.material.timepicker.ClockHandView) self).animationDuration;
                    l0 = (long) arg2;
                    ((api.android.animation.ValueAnimator) oA1).setDuration(l0);
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    oA2 = ((api.com.google.android.material.timepicker.ClockHandView) self).animationInterpolator;
                    ((api.android.animation.ValueAnimator) oA1).setInterpolator(oA2);
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    oA2 = api.com.google.android.material.timepicker.a.$allocate();
                    ((api.com.google.android.material.timepicker.a) oA2).$init(self);
                    ((api.android.animation.ValueAnimator) oA1).addUpdateListener(oA2);
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    oA2 = api.com.google.android.material.timepicker.ClockHandView$1.$allocate();
                    ((api.com.google.android.material.timepicker.ClockHandView$1) oA2).$init(self);
                    ((api.android.animation.Animator) oA1).addListener(oA2);
                    oA1 = ((api.com.google.android.material.timepicker.ClockHandView) self).rotationAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    return;
            }
        }
    }

    /** setMultiLevel(Z)V */
    public static void setMultiLevel(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.ClockHandView) self).isMultiLevel;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.com.google.android.material.timepicker.ClockHandView) self).currentLevel = i0;
                case 3:
                    ((api.com.google.android.material.timepicker.ClockHandView) self).isMultiLevel = arg1;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setOnActionUpListener(Lcom/google/android/material/timepicker/ClockHandView$OnActionUpListener;)V */
    public static void setOnActionUpListener(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockHandView) self).onActionUpListener = arg1;
        return;
    }
}
