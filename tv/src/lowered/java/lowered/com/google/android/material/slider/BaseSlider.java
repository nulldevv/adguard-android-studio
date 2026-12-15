package lowered.com.google.android.material.slider;

/** BaseSlider.java (com.google.android.material.slider.BaseSlider) */
public final class BaseSlider {
    public static final int DEFAULT_LABEL_ANIMATION_ENTER_DURATION = 83;
    public static final int DEFAULT_LABEL_ANIMATION_EXIT_DURATION = 117;
    public static final int DEF_STYLE_RES = 0;
    public static final String EXCEPTION_ILLEGAL_DISCRETE_VALUE = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    public static final String EXCEPTION_ILLEGAL_MIN_SEPARATION = "minSeparation(%s) must be greater or equal to 0";
    public static final String EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
    public static final String EXCEPTION_ILLEGAL_MIN_SEPARATION_STEP_SIZE_UNIT = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
    public static final String EXCEPTION_ILLEGAL_STEP_SIZE = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    public static final String EXCEPTION_ILLEGAL_VALUE = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    public static final String EXCEPTION_ILLEGAL_VALUE_FROM = "valueFrom(%s) must be smaller than valueTo(%s)";
    public static final String EXCEPTION_ILLEGAL_VALUE_TO = "valueTo(%s) must be greater than valueFrom(%s)";
    public static final int HALO_ALPHA = 63;
    public static final int LABEL_ANIMATION_ENTER_DURATION_ATTR = 0;
    public static final int LABEL_ANIMATION_ENTER_EASING_ATTR = 0;
    public static final int LABEL_ANIMATION_EXIT_DURATION_ATTR = 0;
    public static final int LABEL_ANIMATION_EXIT_EASING_ATTR = 0;
    public static final int MIN_TOUCH_TARGET_DP = 48;
    public static final String TAG = "BaseSlider";
    public static final double THRESHOLD = 0x1.a36e2eb1c432dp-14d;
    public static final int TIMEOUT_SEND_ACCESSIBILITY_EVENT = 200;
    public static final int UNIT_PX = 0;
    public static final int UNIT_VALUE = 1;
    public static final String WARNING_FLOATING_POINT_ERROR = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
    /** Lcom/google/android/material/slider/BaseSlider$AccessibilityEventSender; */
    public Object accessibilityEventSender;
    /** Lcom/google/android/material/slider/BaseSlider$AccessibilityHelper; */
    public Object accessibilityHelper;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object accessibilityManager;
    public int activeThumbIdx;
    /** Landroid/graphics/Paint; */
    public Object activeTicksPaint;
    /** Landroid/graphics/Paint; */
    public Object activeTrackPaint;
    /** Ljava/util/List; */
    public Object changeListeners;
    /** Landroid/graphics/drawable/Drawable; */
    public Object customThumbDrawable;
    /** Ljava/util/List; */
    public Object customThumbDrawablesForValues;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object defaultThumbDrawable;
    public int defaultThumbRadius;
    public int defaultTickActiveRadius;
    public int defaultTickInactiveRadius;
    public int defaultTrackHeight;
    public boolean dirtyConfig;
    public int focusedThumbIdx;
    public boolean forceDrawCompatHalo;
    /** Lcom/google/android/material/slider/LabelFormatter; */
    public Object formatter;
    /** Landroid/content/res/ColorStateList; */
    public Object haloColor;
    /** Landroid/graphics/Paint; */
    public Object haloPaint;
    public int haloRadius;
    /** Landroid/graphics/Paint; */
    public Object inactiveTicksPaint;
    /** Landroid/graphics/Paint; */
    public Object inactiveTrackPaint;
    public boolean isLongPress;
    public int labelBehavior;
    public int labelPadding;
    public int labelStyle;
    /** Ljava/util/List; */
    public Object labels;
    public boolean labelsAreAnimatedIn;
    /** Landroid/animation/ValueAnimator; */
    public Object labelsInAnimator;
    /** Landroid/animation/ValueAnimator; */
    public Object labelsOutAnimator;
    /** Landroid/view/MotionEvent; */
    public Object lastEvent;
    public int minTouchTargetSize;
    public int minTrackSidePadding;
    public int minWidgetHeight;
    public int scaledTouchSlop;
    public int separationUnit;
    public float stepSize;
    public boolean thumbIsPressed;
    /** Landroid/graphics/Paint; */
    public Object thumbPaint;
    public int thumbRadius;
    public int tickActiveRadius;
    /** Landroid/content/res/ColorStateList; */
    public Object tickColorActive;
    /** Landroid/content/res/ColorStateList; */
    public Object tickColorInactive;
    public int tickInactiveRadius;
    public boolean tickVisible;
    /** [F */
    public float[] ticksCoordinates;
    public float touchDownX;
    /** Ljava/util/List; */
    public Object touchListeners;
    public float touchPosition;
    /** Landroid/content/res/ColorStateList; */
    public Object trackColorActive;
    /** Landroid/content/res/ColorStateList; */
    public Object trackColorInactive;
    public int trackHeight;
    public int trackSidePadding;
    public int trackWidth;
    public float valueFrom;
    public float valueTo;
    /** Ljava/util/ArrayList; */
    public Object values;
    public int widgetHeight;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Slider;
        api.com.google.android.material.slider.BaseSlider.DEF_STYLE_RES = i0;
        i0 = api.com.google.android.material.R$attr.motionDurationMedium4;
        api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_ENTER_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionDurationShort3;
        api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_EXIT_DURATION_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
        api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_ENTER_EASING_ATTR = i0;
        i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedAccelerateInterpolator;
        api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_EXIT_EASING_ATTR = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.slider.BaseSlider) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.sliderStyle;
        ((api.com.google.android.material.slider.BaseSlider) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        i0 = api.com.google.android.material.slider.BaseSlider.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).labels = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).changeListeners = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).touchListeners = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.slider.BaseSlider) self).labelsAreAnimatedIn = iA1;
        ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed = iA1;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).values = o0;
        i0 = -1;
        ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i0;
        ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx = i0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.slider.BaseSlider) self).stepSize = Float.intBitsToFloat(i0);
        i0 = 1;
        ((api.com.google.android.material.slider.BaseSlider) self).tickVisible = i0;
        ((api.com.google.android.material.slider.BaseSlider) self).isLongPress = iA1;
        o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable = o1;
        o2 = api.java.util.Collections.emptyList();
        ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues = o2;
        ((api.com.google.android.material.slider.BaseSlider) self).separationUnit = iA1;
        arg1 = ((api.android.view.View) self).getContext();
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).inactiveTrackPaint = o2;
        o3 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) o2).setStyle(o3);
        o4 = api.android.graphics.Paint$Cap.ROUND;
        ((api.android.graphics.Paint) o2).setStrokeCap(o4);
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).activeTrackPaint = o2;
        ((api.android.graphics.Paint) o2).setStyle(o3);
        ((api.android.graphics.Paint) o2).setStrokeCap(o4);
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).thumbPaint = o2;
        o5 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) o2).setStyle(o5);
        o6 = api.android.graphics.PorterDuffXfermode.$allocate();
        o7 = api.android.graphics.PorterDuff$Mode.CLEAR;
        ((api.android.graphics.PorterDuffXfermode) o6).$init(o7);
        ((api.android.graphics.Paint) o2).setXfermode(o6);
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).haloPaint = o2;
        ((api.android.graphics.Paint) o2).setStyle(o5);
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).inactiveTicksPaint = o2;
        ((api.android.graphics.Paint) o2).setStyle(o3);
        ((api.android.graphics.Paint) o2).setStrokeCap(o4);
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init();
        ((api.com.google.android.material.slider.BaseSlider) self).activeTicksPaint = o2;
        ((api.android.graphics.Paint) o2).setStyle(o3);
        ((api.android.graphics.Paint) o2).setStrokeCap(o4);
        o2 = ((api.android.content.Context) arg1).getResources();
        ((api.com.google.android.material.slider.BaseSlider) self).loadResources(o2);
        ((api.com.google.android.material.slider.BaseSlider) self).processAttributes(arg1, arg2, arg3);
        ((api.android.view.View) self).setFocusable(i0);
        ((api.android.view.View) self).setClickable(i0);
        iA2 = 2;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setShadowCompatibilityMode(iA2);
        arg1 = api.android.view.ViewConfiguration.get(arg1);
        iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
        ((api.com.google.android.material.slider.BaseSlider) self).scaledTouchSlop = iA1;
        arg1 = api.com.google.android.material.slider.BaseSlider$AccessibilityHelper.$allocate();
        ((api.com.google.android.material.slider.BaseSlider$AccessibilityHelper) arg1).$init(self);
        ((api.com.google.android.material.slider.BaseSlider) self).accessibilityHelper = arg1;
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg1);
        arg1 = ((api.android.view.View) self).getContext();
        arg2 = "accessibility";
        arg1 = ((api.android.content.Context) arg1).getSystemService(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityManager.class);
        ((api.com.google.android.material.slider.BaseSlider) self).accessibilityManager = arg1;
        return;
    }

    /** access$000(Lcom/google/android/material/slider/BaseSlider;)Ljava/util/List; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.slider.BaseSlider) arg1).labels;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/slider/BaseSlider;)Lcom/google/android/material/slider/BaseSlider$AccessibilityHelper; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.slider.BaseSlider) arg1).accessibilityHelper;
        return arg1;
    }

    /** access$400(Lcom/google/android/material/slider/BaseSlider;F)Ljava/lang/String; */
    public static Object access$400(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.com.google.android.material.slider.BaseSlider) arg1).formatValue(Float.intBitsToFloat(bits1));
        return arg1;
    }

    /** access$500(Lcom/google/android/material/slider/BaseSlider;IF)Z */
    public static int access$500(Object arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.slider.BaseSlider) arg1).snapThumbToValue(arg2, Float.intBitsToFloat(bits2));
        return iA0;
    }

    /** access$600(Lcom/google/android/material/slider/BaseSlider;)V */
    public static void access$600(Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) arg1).updateHaloHotspot();
        return;
    }

    /** access$700(Lcom/google/android/material/slider/BaseSlider;I)F */
    public static float access$700(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) arg1).calculateStepIncrement(arg2));
        return Float.intBitsToFloat(iA0);
    }

    /** adjustCustomThumbDrawableBounds(Landroid/graphics/drawable/Drawable;)V */
    public static void adjustCustomThumbDrawableBounds(Object self, Object arg1) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i0 = i0 * 2;
                    i1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    i2 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    if (i1 != i4) { block = 3; continue; }
                case 1:
                    if (i2 != i4) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i3, i3, i0, i0);
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i4 = api.java.lang.Math.max(i1, i2);
                    i4 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(i2);
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(i3, i3, i1, i0);
                case 4:
                    return;
            }
        }
    }

    /** attachLabelToContentView(Lcom/google/android/material/tooltip/TooltipDrawable;)V */
    public static void attachLabelToContentView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.ViewUtils.getContentView(self);
        ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).setRelativeToView(o0);
        return;
    }

    /** calculateIncrementForKey(I)Ljava/lang/Float; */
    public static Object calculateIncrementForKey(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).isLongPress;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 20;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).calculateStepIncrement(i0));
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).calculateStepIncrement());
                case 3:
                    i1 = 21;
                    if (arg1 == i1) { block = 14; continue; }
                case 4:
                    i1 = 22;
                    if (arg1 == i1) { block = 11; continue; }
                case 5:
                    i1 = 69;
                    if (arg1 == i1) { block = 10; continue; }
                case 6:
                    i1 = 70;
                    if (arg1 == i1) { block = 9; continue; }
                case 7:
                    i1 = 81;
                    if (arg1 == i1) { block = 9; continue; }
                case 8:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 9:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    return oA1;
                case 10:
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg1));
                    return oA1;
                case 11:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (arg1 == 0) { block = 13; continue; }
                case 12:
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                case 13:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    return oA1;
                case 14:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                case 17:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    return oA1;
            }
        }
    }

    /** calculateStepIncrement()F */
    public static float calculateStepIncrement(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                case 2:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** calculateStepIncrement(I)F */
    public static float calculateStepIncrement$2(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).calculateStepIncrement());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg1));
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(arg1));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** calculateTrackCenter()I */
    public static int calculateTrackCenter(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).widgetHeight;
                    i0 = i0 / 2;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).shouldAlwaysShowLabel();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o1 = ((api.java.util.List) o1).get(i3);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    i3 = ((api.com.google.android.material.tooltip.TooltipDrawable) o1).getIntrinsicHeight();
                case 3:
                    i0 = i0 + i3;
                    return i0;
            }
        }
    }

    /** createLabelAnimator(Z)Landroid/animation/ValueAnimator; */
    public static Object createLabelAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).labelsOutAnimator;
                    block = 6; continue;
                case 5:
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).labelsInAnimator;
                case 6:
                    i2 = Float.floatToRawIntBits(api.com.google.android.material.slider.BaseSlider.getAnimatorCurrentValueOrDefault(o3, Float.intBitsToFloat(i2)));
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    i1 = 2;
                    o1 = new float[i1];
                    i3 = 0;
                    o3 = null;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i2);
                    i2 = 1;
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o1);
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_ENTER_DURATION_ATTR;
                    i2 = 83;
                    arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(oA1, i1, i2);
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_ENTER_EASING_ATTR;
                    o3 = api.com.google.android.material.animation.AnimationUtils.DECELERATE_INTERPOLATOR;
                    o1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o1, i2, o3);
                    block = 12; continue;
                case 11:
                    oA1 = ((api.android.view.View) self).getContext();
                    i1 = api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_EXIT_DURATION_ATTR;
                    i2 = 117;
                    arg1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(oA1, i1, i2);
                    o1 = ((api.android.view.View) self).getContext();
                    i2 = api.com.google.android.material.slider.BaseSlider.LABEL_ANIMATION_EXIT_EASING_ATTR;
                    o3 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
                    o1 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(o1, i2, o3);
                case 12:
                    l2 = (long) arg1;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l2);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(o1);
                    oA1 = api.com.google.android.material.slider.BaseSlider$1.$allocate();
                    ((api.com.google.android.material.slider.BaseSlider$1) oA1).$init(self);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(oA1);
                    return o0;
            }
        }
    }

    /** createLabelPool()V */
    public static void createLabelPool(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 <= i1) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    i2 = ((api.java.util.List) o2).size();
                    o0 = ((api.java.util.List) o0).subList(i1, i2);
                    o1 = ((api.java.util.List) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    i3 = api.androidx.core.view.ViewCompat.isAttachedToWindow(self);
                    if (i3 == 0) { block = 2; continue; }
                case 4:
                    ((api.com.google.android.material.slider.BaseSlider) self).detachLabelFromContentView(o2);
                    block = 2; continue;
                case 5:
                    ((api.java.util.List) o0).clear();
                case 6:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 9; continue; }
                case 7:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    i3 = ((api.com.google.android.material.slider.BaseSlider) self).labelStyle;
                    o0 = api.com.google.android.material.tooltip.TooltipDrawable.createFromAttributes(o0, o1, i2, i3);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    ((api.java.util.List) o1).add(o0);
                    i1 = api.androidx.core.view.ViewCompat.isAttachedToWindow(self);
                    if (i1 == 0) { block = 6; continue; }
                case 8:
                    ((api.com.google.android.material.slider.BaseSlider) self).attachLabelToContentView(o0);
                    block = 6; continue;
                case 9:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i2 = i1;
                case 12:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o0 = ((api.java.util.List) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    i3 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setStrokeWidth(Float.intBitsToFloat(i3));
                    block = 13; continue;
                case 15:
                    return;
            }
        }
    }

    /** detachLabelFromContentView(Lcom/google/android/material/tooltip/TooltipDrawable;)V */
    public static void detachLabelFromContentView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.internal.ViewUtils.getContentViewOverlay(self);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.ViewOverlayImpl) o0).remove(arg1);
                    o0 = api.com.google.android.material.internal.ViewUtils.getContentView(self);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).detachView(o0);
                case 2:
                    return;
            }
        }
    }

    /** dimenToValue(F)F */
    public static float dimenToValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** dispatchOnChangedFromUser(I)V */
    public static void dispatchOnChangedFromUser(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).changeListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.slider.BaseOnChangeListener.class);
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o2 = ((api.java.util.ArrayList) o2).get(arg1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    i3 = 1;
                    ((api.com.google.android.material.slider.BaseOnChangeListener) o1).onValueChange(self, Float.intBitsToFloat(i2), i3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityManager;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.slider.BaseSlider) self).scheduleAccessibilityEventSender(arg1);
                case 6:
                    return;
            }
        }
    }

    /** dispatchOnChangedProgrammatically()V */
    public static void dispatchOnChangedProgrammatically(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).changeListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.slider.BaseOnChangeListener.class);
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    i4 = 0;
                    o4 = null;
                    ((api.com.google.android.material.slider.BaseOnChangeListener) o1).onValueChange(self, Float.intBitsToFloat(i3), i4);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** drawActiveTrack(Landroid/graphics/Canvas;II)V */
    public static void drawActiveTrack(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).getActiveRange();
        i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
        i2 = Float.floatToRawIntBits((float) i1);
        i3 = 1;
        i3 = Float.floatToRawIntBits(((float[]) o0)[i3]);
        arg2 = Float.floatToRawIntBits((float) arg2);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(arg2));
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = 0;
        o2 = null;
        i0 = Float.floatToRawIntBits(((float[]) o0)[i2]);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg2));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        i8 = Float.floatToRawIntBits((float) arg3);
        o9 = ((api.com.google.android.material.slider.BaseSlider) self).activeTrackPaint;
        o4 = arg1;
        i6 = i8;
        ((api.android.graphics.Canvas) o4).drawLine(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9);
        return;
    }

    /** drawInactiveTrack(Landroid/graphics/Canvas;II)V */
    public static void drawInactiveTrack(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).getActiveRange();
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i2 = Float.floatToRawIntBits((float) i1);
                    i3 = 1;
                    i3 = Float.floatToRawIntBits(((float[]) o0)[i3]);
                    i4 = Float.floatToRawIntBits((float) arg2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = i1 + arg2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i2));
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    i9 = Float.floatToRawIntBits((float) arg3);
                    i1 = i1 + arg2;
                    i8 = Float.floatToRawIntBits((float) i1);
                    o10 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTrackPaint;
                    o5 = arg1;
                    i7 = i9;
                    ((api.android.graphics.Canvas) o5).drawLine(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10);
                case 2:
                    arg2 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i1 = Float.floatToRawIntBits((float) arg2);
                    i2 = 0;
                    o2 = null;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) arg2);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i3 = Float.floatToRawIntBits((float) arg2);
                    i6 = Float.floatToRawIntBits((float) arg3);
                    o7 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTrackPaint;
                    o2 = arg1;
                    i4 = i6;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                case 4:
                    return;
            }
        }
    }

    /** drawThumbDrawable(Landroid/graphics/Canvas;IIFLandroid/graphics/drawable/Drawable;)V */
    public static void drawThumbDrawable(Object self, Object arg1, int arg2, int arg3, float arg4, Object arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA4 = null;
        int i0 = 0;
        ((api.android.graphics.Canvas) arg1).save();
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
        bits4 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(bits4)));
        arg2 = Float.floatToRawIntBits((float) arg2);
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(arg2));
        arg2 = (int) Float.intBitsToFloat(bits4);
        i0 = i0 + arg2;
        arg2 = Float.floatToRawIntBits((float) i0);
        oA4 = ((api.android.graphics.drawable.Drawable) arg5).getBounds();
        bits4 = ((api.android.graphics.Rect) oA4).width();
        bits4 = Float.floatToRawIntBits((float) bits4);
        i0 = 0x40000000;
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(i0));
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(bits4));
        arg3 = Float.floatToRawIntBits((float) arg3);
        oA4 = ((api.android.graphics.drawable.Drawable) arg5).getBounds();
        bits4 = ((api.android.graphics.Rect) oA4).height();
        bits4 = Float.floatToRawIntBits((float) bits4);
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(i0));
        arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) - Float.intBitsToFloat(bits4));
        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
        ((api.android.graphics.drawable.Drawable) arg5).draw(arg1);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** drawThumbs(Landroid/graphics/Canvas;II)V */
    public static void drawThumbs(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 10; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i6 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o7 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawable;
                    if (o7 == null) { block = 4; continue; }
                case 3:
                    o2 = self;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    ((api.com.google.android.material.slider.BaseSlider) o2).drawThumbDrawable(o3, i4, i5, Float.intBitsToFloat(i6), o7);
                    block = 9; continue;
                case 4:
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o7 = o1;
                    o7 = bridge.Runtime.cast(o7, api.android.graphics.drawable.Drawable.class);
                    o2 = self;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    ((api.com.google.android.material.slider.BaseSlider) o2).drawThumbDrawable(o3, i4, i5, Float.intBitsToFloat(i6), o7);
                    block = 9; continue;
                case 6:
                    i1 = ((api.android.view.View) self).isEnabled();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(i6)));
                    i3 = Float.floatToRawIntBits((float) arg2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits((float) arg3);
                    i3 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = ((api.com.google.android.material.slider.BaseSlider) self).thumbPaint;
                    ((api.android.graphics.Canvas) arg1).drawCircle(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4);
                case 8:
                    o7 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    o2 = self;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    ((api.com.google.android.material.slider.BaseSlider) o2).drawThumbDrawable(o3, i4, i5, Float.intBitsToFloat(i6), o7);
                case 9:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** ensureLabelsAdded()V */
    public static void ensureLabelsAdded(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelsAreAnimatedIn;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsAreAnimatedIn = i0;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).createLabelAnimator(i0);
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsInAnimator = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsOutAnimator = o1;
                    ((api.android.animation.ValueAnimator) o0).start();
                case 4:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 >= i2) { block = 11; continue; }
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o3 = ((api.java.util.ArrayList) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    ((api.com.google.android.material.slider.BaseSlider) self).setValueForLabel(o2, Float.intBitsToFloat(i3));
                case 10:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    o1 = ((api.java.util.ArrayList) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    ((api.com.google.android.material.slider.BaseSlider) self).setValueForLabel(o0, Float.intBitsToFloat(i1));
                    return;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    i1 = ((api.java.util.List) o1).size();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Not enough labels(%d) to display all the values(%d)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** ensureLabelsRemoved()V */
    public static void ensureLabelsRemoved(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelsAreAnimatedIn;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsAreAnimatedIn = i0;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).createLabelAnimator(i0);
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsOutAnimator = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsInAnimator = o1;
                    o1 = api.com.google.android.material.slider.BaseSlider$2.$allocate();
                    ((api.com.google.android.material.slider.BaseSlider$2) o1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(o1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labelsOutAnimator;
                    ((api.android.animation.ValueAnimator) o0).start();
                case 2:
                    return;
            }
        }
    }

    /** focusThumbOnFocusGained(I)V */
    public static void focusThumbOnFocusGained(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0x7fffffff;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    i2 = -2147483648;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 17;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 66;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocusInAbsoluteDirection(i2);
                    block = 9; continue;
                case 6:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocusInAbsoluteDirection(i1);
                    block = 9; continue;
                case 7:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i2);
                    block = 9; continue;
                case 8:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i1);
                case 9:
                    return;
            }
        }
    }

    /** formatValue(F)Ljava/lang/String; */
    public static Object formatValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).hasLabelFormatter();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).formatter;
                    oA1 = ((api.com.google.android.material.slider.LabelFormatter) o0).getFormattedValue(Float.intBitsToFloat(bits1));
                    return oA1;
                case 2:
                    i0 = (int) Float.intBitsToFloat(bits1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = "%.0f";
                    block = 5; continue;
                case 4:
                    o0 = "%.2f";
                case 5:
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    oA1 = api.java.lang.String.format(o0, oA1);
                    return oA1;
            }
        }
    }

    /** getActiveRange()[F */
    public static Object getActiveRange(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).getValues();
                    o0 = api.java.util.Collections.max(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).getValues();
                    o1 = api.java.util.Collections.min(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                case 2:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(i1)));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(i0)));
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = new float[i5];
                    ((float[]) o2)[i4] = Float.intBitsToFloat(i0);
                    ((float[]) o2)[i3] = Float.intBitsToFloat(i1);
                    block = 5; continue;
                case 4:
                    o2 = new float[i5];
                    ((float[]) o2)[i4] = Float.intBitsToFloat(i1);
                    ((float[]) o2)[i3] = Float.intBitsToFloat(i0);
                case 5:
                    return o2;
            }
        }
    }

    /** getAnimatorCurrentValueOrDefault(Landroid/animation/ValueAnimator;F)F */
    public static float getAnimatorCurrentValueOrDefault(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.animation.ValueAnimator) arg1).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    bits1 = Float.floatToRawIntBits(((api.java.lang.Float) oA1).floatValue());
                    ((api.android.animation.ValueAnimator) arg1).cancel();
                case 3:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getClampedValue(IF)F */
    public static float getClampedValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).getMinSeparation());
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).separationUnit;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).dimenToValue(Float.intBitsToFloat(i0)));
                case 2:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                case 4:
                    i1 = arg1 + 1;
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    block = 7; continue;
                case 6:
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o1 = ((api.java.util.ArrayList) o2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                case 7:
                    arg1 = arg1 + -1;
                    if (arg1 >= 0) { block = 9; continue; }
                case 8:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    block = 10; continue;
                case 9:
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    oA1 = ((api.java.util.ArrayList) o2).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    arg1 = Float.floatToRawIntBits(((api.java.lang.Float) oA1).floatValue());
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i0));
                case 10:
                    arg1 = Float.floatToRawIntBits(api.androidx.core.math.MathUtils.clamp(Float.intBitsToFloat(bits2), Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1)));
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** getColorForState(Landroid/content/res/ColorStateList;)I */
    public static int getColorForState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.android.view.View) self).getDrawableState();
        i1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
        iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o0, i1);
        return iA1;
    }

    /** getValueOfTouchPosition()F */
    public static float getValueOfTouchPosition(Object self) throws Throwable {
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).touchPosition);
                    l0 = Double.doubleToRawLongBits(((api.com.google.android.material.slider.BaseSlider) self).snapPosition(Float.intBitsToFloat(i0)));
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    l2 = 4607182418800017408L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                case 2:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getValueOfTouchPositionAbsolute()F */
    public static float getValueOfTouchPositionAbsolute(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).touchPosition);
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                case 2:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** initializeCustomThumbDrawable(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object initializeCustomThumbDrawable(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
        arg1 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
        arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) arg1).newDrawable();
        ((api.com.google.android.material.slider.BaseSlider) self).adjustCustomThumbDrawableBounds(arg1);
        return arg1;
    }

    /** invalidateTrack()V */
    public static void invalidateTrack(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTrackPaint;
        i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
        i1 = Float.floatToRawIntBits((float) i1);
        ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i1));
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).activeTrackPaint;
        i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
        i1 = Float.floatToRawIntBits((float) i1);
        ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i1));
        return;
    }

    /** isInVerticalScrollingContainer()Z */
    public static int isInVerticalScrollingContainer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                case 1:
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i2 = 1;
                    i3 = ((api.android.view.View) o1).canScrollVertically(i2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i3 = -1;
                    i3 = ((api.android.view.View) o1).canScrollVertically(i3);
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.android.view.ViewGroup) o1).shouldDelayChildPressedState();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o0 = ((api.android.view.ViewParent) o0).getParent();
                    block = 1; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isMouseEvent(Landroid/view/MotionEvent;)Z */
    public static int isMouseEvent(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.android.view.MotionEvent) arg1).getToolType(i0);
                    i1 = 3;
                    if (iA0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    return i0;
            }
        }
    }

    /** isMultipleOfStepSize(F)Z */
    public static int isMultipleOfStepSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.math.BigDecimal.$allocate();
                    oA1 = api.java.lang.Float.$toString(Float.intBitsToFloat(bits1));
                    ((api.java.math.BigDecimal) o0).$init$2(oA1);
                    oA1 = api.java.math.BigDecimal.$allocate();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o1 = api.java.lang.Float.$toString(Float.intBitsToFloat(i1));
                    ((api.java.math.BigDecimal) oA1).$init$2(o1);
                    o1 = api.java.math.MathContext.DECIMAL64;
                    oA1 = ((api.java.math.BigDecimal) o0).divide(oA1, o1);
                    l0 = Double.doubleToRawLongBits(((api.java.math.BigDecimal) oA1).doubleValue());
                    l2 = api.java.lang.Math.round(Double.longBitsToDouble(l0));
                    l2 = Double.doubleToRawLongBits((double) l2);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l2)));
                    l2 = 4547007122018943789L;
                    bits1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (bits1 >= 0) { block = 2; continue; }
                case 1:
                    bits1 = 1;
                    block = 3; continue;
                case 2:
                    bits1 = 0;
                    oA1 = null;
                case 3:
                    return bits1;
            }
        }
    }

    /** isPotentialVerticalScroll(Landroid/view/MotionEvent;)Z */
    public static int isPotentialVerticalScroll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = api.com.google.android.material.slider.BaseSlider.isMouseEvent(arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.slider.BaseSlider) self).isInVerticalScrollingContainer();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** loadResources(Landroid/content/res/Resources;)V */
    public static void loadResources(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_widget_height;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).minWidgetHeight = i0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_track_side_padding;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).minTrackSidePadding = i0;
        ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding = i0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_thumb_radius;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbRadius = i0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_track_height;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).defaultTrackHeight = i0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_tick_radius;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).defaultTickActiveRadius = i0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_tick_radius;
        i0 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).defaultTickInactiveRadius = i0;
        i0 = api.com.google.android.material.R$dimen.mtrl_slider_label_padding;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
        ((api.com.google.android.material.slider.BaseSlider) self).labelPadding = iA1;
        return;
    }

    /** maybeCalculateTicksCoordinates()V */
    public static void maybeCalculateTicksCoordinates(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).validateConfigurationIfDirty();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
                    i2 = i2 * 2;
                    i1 = i1 / i2;
                    i1 = i1 + 1;
                    i0 = api.java.lang.Math.min(i0, i1);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = i0 * 2;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    i1 = i0 * 2;
                    o1 = new float[i1];
                    ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates = o1;
                case 5:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = i0 + -1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = 0;
                    o2 = null;
                case 6:
                    i3 = i0 * 2;
                    if (i2 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    i4 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = Float.floatToRawIntBits((float) i2);
                    i6 = 0x40000000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    ((float[]) o3)[i2] = Float.intBitsToFloat(i4);
                    i4 = i2 + 1;
                    i5 = ((api.com.google.android.material.slider.BaseSlider) self).calculateTrackCenter();
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i5);
                    i2 = i2 + 2;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** maybeDrawCompatHalo(Landroid/graphics/Canvas;II)V */
    public static void maybeDrawCompatHalo(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).shouldDrawCompatHalo();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    o1 = ((api.java.util.ArrayList) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(i1)));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(arg2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    arg2 = (int) Float.intBitsToFloat(i0);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).haloRadius;
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).haloPaint;
                    ((api.android.graphics.Canvas) arg1).drawCircle(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3), Float.intBitsToFloat(i0), o1);
                case 2:
                    return;
            }
        }
    }

    /** maybeDrawTicks(Landroid/graphics/Canvas;)V */
    public static void maybeDrawTicks(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).getActiveRange();
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    i2 = 0;
                    o2 = null;
                    i3 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i1 = api.com.google.android.material.slider.BaseSlider.pivotIndex(o1, Float.intBitsToFloat(i3));
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    i4 = 1;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    i0 = api.com.google.android.material.slider.BaseSlider.pivotIndex(o3, Float.intBitsToFloat(i0));
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    i1 = i1 * 2;
                    o4 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTicksPaint;
                    ((api.android.graphics.Canvas) arg1).drawPoints(o3, i2, i1, o4);
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    i0 = i0 * 2;
                    i3 = i0 - i1;
                    o4 = ((api.com.google.android.material.slider.BaseSlider) self).activeTicksPaint;
                    ((api.android.graphics.Canvas) arg1).drawPoints(o2, i1, i3, o4);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).ticksCoordinates;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 - i0;
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTicksPaint;
                    ((api.android.graphics.Canvas) arg1).drawPoints(o1, i0, i2, o3);
                case 4:
                    return;
            }
        }
    }

    /** maybeIncreaseTrackSidePadding()Z */
    public static int maybeIncreaseTrackSidePadding(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbRadius;
                    i0 = i0 - i1;
                    i1 = 0;
                    o1 = null;
                    i0 = api.java.lang.Math.max(i0, i1);
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
                    i3 = ((api.com.google.android.material.slider.BaseSlider) self).defaultTrackHeight;
                    i2 = i2 - i3;
                    i2 = i2 / 2;
                    i2 = api.java.lang.Math.max(i2, i1);
                    i3 = ((api.com.google.android.material.slider.BaseSlider) self).tickActiveRadius;
                    i4 = ((api.com.google.android.material.slider.BaseSlider) self).defaultTickActiveRadius;
                    i3 = i3 - i4;
                    i3 = api.java.lang.Math.max(i3, i1);
                    i4 = ((api.com.google.android.material.slider.BaseSlider) self).tickInactiveRadius;
                    i5 = ((api.com.google.android.material.slider.BaseSlider) self).defaultTickInactiveRadius;
                    i4 = i4 - i5;
                    i4 = api.java.lang.Math.max(i4, i1);
                    i5 = ((api.com.google.android.material.slider.BaseSlider) self).minTrackSidePadding;
                    i0 = api.java.lang.Math.max(i0, i2);
                    i2 = api.java.lang.Math.max(i3, i4);
                    i0 = api.java.lang.Math.max(i0, i2);
                    i5 = i5 + i0;
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    if (i0 != i5) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding = i5;
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(self);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.view.View) self).getWidth();
                    ((api.com.google.android.material.slider.BaseSlider) self).updateTrackWidth(i0);
                case 4:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** maybeIncreaseWidgetHeight()Z */
    public static int maybeIncreaseWidgetHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + i1;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
                    i1 = i1 + i0;
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i0 = i0 * 2;
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i0 = i0 + i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + i2;
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).minWidgetHeight;
                    i0 = api.java.lang.Math.max(i1, i0);
                    i0 = api.java.lang.Math.max(i2, i0);
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).widgetHeight;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).widgetHeight = i0;
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** moveFocus(I)Z */
    public static int moveFocus(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    l1 = (long) i0;
                    l3 = (long) arg1;
                    l5 = l1 + l3;
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    i1 = 1;
                    arg1 = arg1 - i1;
                    l9 = (long) arg1;
                    l7 = 0L;
                    l2 = api.androidx.core.math.MathUtils.clamp(l5, l7, l9);
                    arg1 = (int) l2;
                    ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx = arg1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    i2 = -1;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = arg1;
                case 4:
                    ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
                    ((api.android.view.View) self).postInvalidate();
                    return i1;
            }
        }
    }

    /** moveFocusInAbsoluteDirection(I)Z */
    public static int moveFocusInAbsoluteDirection(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = -2147483648;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = 0x7fffffff;
                    block = 4; continue;
                case 3:
                    arg1 = -arg1;
                case 4:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(arg1);
                    return arg1;
            }
        }
    }

    /** normalizeValue(F)F */
    public static float normalizeValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i1));
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i0);
                case 2:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** onKeyDownNoActiveThumb(ILandroid/view/KeyEvent;)Ljava/lang/Boolean; */
    public static Object onKeyDownNoActiveThumb(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 61;
                    i1 = -1;
                    i2 = 1;
                    if (arg1 == i0) { block = 12; continue; }
                case 1:
                    iA2 = 66;
                    if (arg1 == iA2) { block = 11; continue; }
                case 2:
                    iA2 = 81;
                    if (arg1 == iA2) { block = 10; continue; }
                case 3:
                    iA2 = 69;
                    if (arg1 == iA2) { block = 9; continue; }
                case 4:
                    iA2 = 70;
                    if (arg1 == iA2) { block = 10; continue; }
                case 5:
                    switch (arg1) {
                        case 21: block = 8; continue;
                        case 22: block = 7; continue;
                        case 23: block = 11; continue;
                    }
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 7:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocusInAbsoluteDirection(i2);
                    oA1 = api.java.lang.Boolean.TRUE;
                    return oA1;
                case 8:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocusInAbsoluteDirection(i1);
                    oA1 = api.java.lang.Boolean.TRUE;
                    return oA1;
                case 9:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i1);
                    oA1 = api.java.lang.Boolean.TRUE;
                    return oA1;
                case 10:
                    ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i2);
                    oA1 = api.java.lang.Boolean.TRUE;
                    return oA1;
                case 11:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = arg1;
                    ((api.android.view.View) self).postInvalidate();
                    oA1 = api.java.lang.Boolean.TRUE;
                    return oA1;
                case 12:
                    arg1 = ((api.android.view.KeyEvent) arg2).hasNoModifiers();
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i2);
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    return oA1;
                case 14:
                    arg1 = ((api.android.view.KeyEvent) arg2).isShiftPressed();
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i1);
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    return oA1;
                case 16:
                    oA1 = api.java.lang.Boolean.FALSE;
                    return oA1;
            }
        }
    }

    /** onStartTrackingTouch()V */
    public static void onStartTrackingTouch(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).touchListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.slider.BaseOnSliderTouchListener.class);
                    ((api.com.google.android.material.slider.BaseOnSliderTouchListener) o1).onStartTrackingTouch(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onStopTrackingTouch()V */
    public static void onStopTrackingTouch(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).touchListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.slider.BaseOnSliderTouchListener.class);
                    ((api.com.google.android.material.slider.BaseOnSliderTouchListener) o1).onStopTrackingTouch(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** pivotIndex([FF)I */
    public static int pivotIndex(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int iA0 = 0;
        iA0 = java.lang.reflect.Array.getLength(arg1);
        iA0 = iA0 / 2;
        iA0 = iA0 + -1;
        iA0 = Float.floatToRawIntBits((float) iA0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(iA0));
        iA0 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
        return iA0;
    }

    /** processAttributes(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void processAttributes(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = api.com.google.android.material.R$styleable.Slider;
                    i4 = api.com.google.android.material.slider.BaseSlider.DEF_STYLE_RES;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.Slider_labelStyle;
                    i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Tooltip;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i0);
                    ((api.com.google.android.material.slider.BaseSlider) self).labelStyle = arg3;
                    arg3 = api.com.google.android.material.R$styleable.Slider_android_valueFrom;
                    i0 = 0;
                    o0 = null;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.slider.BaseSlider) self).valueFrom = Float.intBitsToFloat(arg3);
                    arg3 = api.com.google.android.material.R$styleable.Slider_android_valueTo;
                    i1 = 0x3f800000;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(arg3, Float.intBitsToFloat(i1)));
                    ((api.com.google.android.material.slider.BaseSlider) self).valueTo = Float.intBitsToFloat(arg3);
                    arg3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    oA3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg3));
                    oA3 = new api.java.lang.Float[] {(api.java.lang.Float) oA3};
                    ((api.com.google.android.material.slider.BaseSlider) self).setValues(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Slider_android_stepSize;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.slider.BaseSlider) self).stepSize = Float.intBitsToFloat(arg3);
                    oA3 = ((api.android.view.View) self).getContext();
                    i1 = 48;
                    arg3 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(oA3, i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg3));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
                    arg3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i1 = api.com.google.android.material.R$styleable.Slider_minTouchTargetSize;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i1, Float.intBitsToFloat(arg3)));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg3));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
                    arg3 = (int) Double.longBitsToDouble(l1);
                    ((api.com.google.android.material.slider.BaseSlider) self).minTouchTargetSize = arg3;
                    arg3 = api.com.google.android.material.R$styleable.Slider_trackColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    i1 = api.com.google.android.material.R$styleable.Slider_trackColor;
                    block = 3; continue;
                case 2:
                    i1 = api.com.google.android.material.R$styleable.Slider_trackColorInactive;
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg3 = api.com.google.android.material.R$styleable.Slider_trackColor;
                    block = 6; continue;
                case 5:
                    arg3 = api.com.google.android.material.R$styleable.Slider_trackColorActive;
                case 6:
                    o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, i1);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = api.com.google.android.material.R$color.material_slider_inactive_track_color;
                    o1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, i1);
                case 9:
                    ((api.com.google.android.material.slider.BaseSlider) self).setTrackInactiveTintList(o1);
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    if (oA3 == null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg3 = api.com.google.android.material.R$color.material_slider_active_track_color;
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg3);
                case 12:
                    ((api.com.google.android.material.slider.BaseSlider) self).setTrackActiveTintList(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Slider_thumbColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Slider_thumbStrokeColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    arg3 = api.com.google.android.material.R$styleable.Slider_thumbStrokeColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    ((api.com.google.android.material.slider.BaseSlider) self).setThumbStrokeColor(oA3);
                case 14:
                    arg3 = api.com.google.android.material.R$styleable.Slider_thumbStrokeWidth;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.slider.BaseSlider) self).setThumbStrokeWidth(Float.intBitsToFloat(arg3));
                    arg3 = api.com.google.android.material.R$styleable.Slider_haloColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    if (oA3 == null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg3 = api.com.google.android.material.R$color.material_slider_halo_color;
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg3);
                case 17:
                    ((api.com.google.android.material.slider.BaseSlider) self).setHaloTintList(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Slider_tickVisible;
                    i1 = 1;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, i1);
                    ((api.com.google.android.material.slider.BaseSlider) self).tickVisible = arg3;
                    arg3 = api.com.google.android.material.R$styleable.Slider_tickColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 19; continue; }
                case 18:
                    i2 = api.com.google.android.material.R$styleable.Slider_tickColor;
                    block = 20; continue;
                case 19:
                    i2 = api.com.google.android.material.R$styleable.Slider_tickColorInactive;
                case 20:
                    if (arg3 == 0) { block = 22; continue; }
                case 21:
                    arg3 = api.com.google.android.material.R$styleable.Slider_tickColor;
                    block = 23; continue;
                case 22:
                    arg3 = api.com.google.android.material.R$styleable.Slider_tickColorActive;
                case 23:
                    o2 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, i2);
                    if (o2 == null) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i2 = api.com.google.android.material.R$color.material_slider_inactive_tick_marks_color;
                    o2 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, i2);
                case 26:
                    ((api.com.google.android.material.slider.BaseSlider) self).setTickInactiveTintList(o2);
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
                    if (oA3 == null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    arg3 = api.com.google.android.material.R$color.material_slider_active_tick_marks_color;
                    oA3 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, arg3);
                case 29:
                    ((api.com.google.android.material.slider.BaseSlider) self).setTickActiveTintList(oA3);
                    iA1 = api.com.google.android.material.R$styleable.Slider_thumbRadius;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(iA1, i6);
                    ((api.com.google.android.material.slider.BaseSlider) self).setThumbRadius(iA1);
                    iA1 = api.com.google.android.material.R$styleable.Slider_haloRadius;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(iA1, i6);
                    ((api.com.google.android.material.slider.BaseSlider) self).setHaloRadius(iA1);
                    iA1 = api.com.google.android.material.R$styleable.Slider_thumbElevation;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.slider.BaseSlider) self).setThumbElevation(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Slider_trackHeight;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(iA1, i6);
                    ((api.com.google.android.material.slider.BaseSlider) self).setTrackHeight(iA1);
                    iA1 = api.com.google.android.material.R$styleable.Slider_tickRadiusActive;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(iA1, i6);
                    ((api.com.google.android.material.slider.BaseSlider) self).setTickActiveRadius(iA1);
                    iA1 = api.com.google.android.material.R$styleable.Slider_tickRadiusInactive;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(iA1, i6);
                    ((api.com.google.android.material.slider.BaseSlider) self).setTickInactiveRadius(iA1);
                    iA1 = api.com.google.android.material.R$styleable.Slider_labelBehavior;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getInt(iA1, i6);
                    ((api.com.google.android.material.slider.BaseSlider) self).setLabelBehavior(iA1);
                    iA1 = api.com.google.android.material.R$styleable.Slider_android_enabled;
                    iA1 = ((api.android.content.res.TypedArray) arg2).getBoolean(iA1, i1);
                    if (iA1 != 0) { block = 31; continue; }
                case 30:
                    ((api.com.google.android.material.slider.BaseSlider) self).setEnabled(i6);
                case 31:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** scheduleAccessibilityEventSender(I)V */
    public static void scheduleAccessibilityEventSender(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityEventSender;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.slider.BaseSlider$AccessibilityEventSender.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.slider.BaseSlider$AccessibilityEventSender) o0).$init(self, o1);
                    ((api.com.google.android.material.slider.BaseSlider) self).accessibilityEventSender = o0;
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) self).removeCallbacks(o0);
                case 3:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityEventSender;
                    ((api.com.google.android.material.slider.BaseSlider$AccessibilityEventSender) o0).setVirtualViewId(arg1);
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityEventSender;
                    l0 = 200L;
                    ((api.android.view.View) self).postDelayed(oA1, l0);
                    return;
            }
        }
    }

    /** setValueForLabel(Lcom/google/android/material/tooltip/TooltipDrawable;F)V */
    public static void setValueForLabel(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).formatValue(Float.intBitsToFloat(bits2));
        ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).setText(o0);
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
        bits2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(bits2)));
        i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
        i1 = Float.floatToRawIntBits((float) i1);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
        bits2 = (int) Float.intBitsToFloat(bits2);
        i0 = i0 + bits2;
        bits2 = ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).getIntrinsicWidth();
        bits2 = bits2 / 2;
        i0 = i0 - bits2;
        bits2 = ((api.com.google.android.material.slider.BaseSlider) self).calculateTrackCenter();
        i1 = ((api.com.google.android.material.slider.BaseSlider) self).labelPadding;
        i2 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
        i1 = i1 + i2;
        bits2 = bits2 - i1;
        i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).getIntrinsicHeight();
        i1 = bits2 - i1;
        i2 = ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).getIntrinsicWidth();
        i2 = i2 + i0;
        ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, i1, i2, bits2);
        oA2 = api.android.graphics.Rect.$allocate();
        o0 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
        ((api.android.graphics.Rect) oA2).$init(o0);
        o0 = api.com.google.android.material.internal.ViewUtils.getContentView(self);
        api.com.google.android.material.internal.DescendantOffsetUtils.offsetDescendantRect(o0, self, oA2);
        ((api.android.graphics.drawable.Drawable) arg1).setBounds(oA2);
        oA2 = api.com.google.android.material.internal.ViewUtils.getContentViewOverlay(self);
        ((api.com.google.android.material.internal.ViewOverlayImpl) oA2).add(arg1);
        return;
    }

    /** setValuesInternal(Ljava/util/ArrayList;)V */
    public static void setValuesInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    api.java.util.Collections.sort(arg1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i0 = ((api.java.util.ArrayList) o0).$equals(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.com.google.android.material.slider.BaseSlider) self).values = arg1;
                    iA1 = 1;
                    ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx = iA1;
                    ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
                    ((api.com.google.android.material.slider.BaseSlider) self).createLabelPool();
                    ((api.com.google.android.material.slider.BaseSlider) self).dispatchOnChangedProgrammatically();
                    ((api.android.view.View) self).postInvalidate();
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "At least one value must be set";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** shouldAlwaysShowLabel()Z */
    public static int shouldAlwaysShowLabel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior;
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** shouldDrawCompatHalo()Z */
    public static int shouldDrawCompatHalo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).forceDrawCompatHalo;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getBackground();
                    i0 = (o0 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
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

    /** snapActiveThumbToValue(F)Z */
    public static int snapActiveThumbToValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
        bits1 = ((api.com.google.android.material.slider.BaseSlider) self).snapThumbToValue(i0, Float.intBitsToFloat(bits1));
        return bits1;
    }

    /** snapPosition(F)D */
    public static double snapPosition(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    bits1 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
                    l1 = Double.doubleToRawLongBits((double) bits1);
                    l3 = Double.doubleToRawLongBits((double) i0);
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                    return Double.longBitsToDouble(l1);
                case 2:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** snapThumbToValue(IF)Z */
    public static int snapThumbToValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o0 = ((api.java.util.ArrayList) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = 4547007122018943789L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).getClampedValue(arg1, Float.intBitsToFloat(bits2)));
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    ((api.java.util.ArrayList) o0).set(arg1, oA2);
                    ((api.com.google.android.material.slider.BaseSlider) self).dispatchOnChangedFromUser(arg1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** snapTouchPosition()Z */
    public static int snapTouchPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).getValueOfTouchPosition());
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).snapActiveThumbToValue(Float.intBitsToFloat(i0));
        return i0;
    }

    /** updateHaloHotspot()V */
    public static void updateHaloHotspot(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).shouldDrawCompatHalo();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getMeasuredWidth();
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getBackground();
                    i1 = (o0 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    o1 = ((api.java.util.ArrayList) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(i1)));
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).calculateTrackCenter();
                    i3 = ((api.com.google.android.material.slider.BaseSlider) self).haloRadius;
                    i4 = i1 - i3;
                    i5 = i2 - i3;
                    i1 = i1 + i3;
                    i2 = i2 + i3;
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(o0, i4, i5, i1, i2);
                case 4:
                    return;
            }
        }
    }

    /** updateTrackWidth(I)V */
    public static void updateTrackWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
        i0 = i0 * 2;
        arg1 = arg1 - i0;
        i0 = 0;
        o0 = null;
        arg1 = api.java.lang.Math.max(arg1, i0);
        ((api.com.google.android.material.slider.BaseSlider) self).trackWidth = arg1;
        ((api.com.google.android.material.slider.BaseSlider) self).maybeCalculateTicksCoordinates();
        return;
    }

    /** updateWidgetLayout()V */
    public static void updateWidgetLayout(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).maybeIncreaseWidgetHeight();
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).maybeIncreaseTrackSidePadding();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestLayout();
                    block = 4; continue;
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).postInvalidate();
                case 4:
                    return;
            }
        }
    }

    /** validateConfigurationIfDirty()V */
    public static void validateConfigurationIfDirty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).validateValueFrom();
                    ((api.com.google.android.material.slider.BaseSlider) self).validateValueTo();
                    ((api.com.google.android.material.slider.BaseSlider) self).validateStepSize();
                    ((api.com.google.android.material.slider.BaseSlider) self).validateValues();
                    ((api.com.google.android.material.slider.BaseSlider) self).validateMinSeparation();
                    ((api.com.google.android.material.slider.BaseSlider) self).warnAboutFloatingPointError();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig = i0;
                case 2:
                    return;
            }
        }
    }

    /** validateMinSeparation()V */
    public static void validateMinSeparation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).getMinSeparation());
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i2 < 0) { block = 10; continue; }
                case 1:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i3 <= 0) { block = 9; continue; }
                case 2:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 9; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).separationUnit;
                    i3 = 1;
                    if (i1 != i3) { block = 8; continue; }
                case 4:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i1 < 0) { block = 7; continue; }
                case 5:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).isMultipleOfStepSize(Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 8:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2};
                    o2 = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 9:
                    return;
                case 10:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "minSeparation(%s) must be greater or equal to 0";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** validateStepSize()V */
    public static void validateStepSize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).valueLandsOnTick(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** validateValueFrom()V */
    public static void validateValueFrom(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "valueFrom(%s) must be smaller than valueTo(%s)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** validateValueTo()V */
    public static void validateValueTo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "valueTo(%s) must be greater than valueFrom(%s)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** validateValues()V */
    public static void validateValues(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 < 0) { block = 8; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 > 0) { block = 8; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i3 = 0;
                    o3 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 <= 0) { block = 1; continue; }
                case 5:
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).valueLandsOnTick(Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
                    o2 = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    return;
            }
        }
    }

    /** valueLandsOnTick(F)Z */
    public static int valueLandsOnTick(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        bits1 = ((api.com.google.android.material.slider.BaseSlider) self).isMultipleOfStepSize(Float.intBitsToFloat(bits1));
        return bits1;
    }

    /** valueToX(F)F */
    public static float valueToX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        bits1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(bits1)));
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
        i0 = Float.floatToRawIntBits((float) i0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
        i0 = Float.floatToRawIntBits((float) i0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(bits1);
    }

    /** warnAboutFloatingPointError()V */
    public static void warnAboutFloatingPointError(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    o2 = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.google.android.material.slider.BaseSlider.TAG;
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o3 = "stepSize";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o0};
                    o0 = api.java.lang.String.format(o2, o0);
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.google.android.material.slider.BaseSlider.TAG;
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o3 = "valueFrom";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o0};
                    o0 = api.java.lang.String.format(o2, o0);
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o0);
                case 6:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    i1 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.com.google.android.material.slider.BaseSlider.TAG;
                    o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    o3 = "valueTo";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o0};
                    o0 = api.java.lang.String.format(o2, o0);
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o0);
                case 8:
                    return;
            }
        }
    }

    /** addOnChangeListener(Lcom/google/android/material/slider/BaseOnChangeListener;)V */
    public static void addOnChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).changeListeners;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addOnSliderTouchListener(Lcom/google/android/material/slider/BaseOnSliderTouchListener;)V */
    public static void addOnSliderTouchListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).touchListeners;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** clearOnChangeListeners()V */
    public static void clearOnChangeListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).changeListeners;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** clearOnSliderTouchListeners()V */
    public static void clearOnSliderTouchListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).touchListeners;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** dispatchHoverEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchHoverEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityHelper;
                    i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).dispatchHoverEvent(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).$parent$dispatchHoverEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) self).$parent$dispatchKeyEvent(arg1);
        return iA1;
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTrackPaint;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorInactive;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(o1);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).activeTrackPaint;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorActive;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(o1);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTicksPaint;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorInactive;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(o1);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).activeTicksPaint;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorActive;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(o1);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    i2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).isStateful();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o1).setState(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).isStateful();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 6:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).haloPaint;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).haloColor;
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(o1);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).haloPaint;
                    i1 = 63;
                    ((api.android.graphics.Paint) o0).setAlpha(i1);
                    return;
            }
        }
    }

    /** forceDrawCompatHalo(Z)V */
    public static void forceDrawCompatHalo(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).forceDrawCompatHalo = arg1;
        return;
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.android.widget.SeekBar.class;
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }

    /** getAccessibilityFocusedVirtualViewId()I */
    public static int getAccessibilityFocusedVirtualViewId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityHelper;
        i0 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).getAccessibilityFocusedVirtualViewId();
        return i0;
    }

    /** getActiveThumbIndex()I */
    public static int getActiveThumbIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
        return i0;
    }

    /** getFocusedThumbIndex()I */
    public static int getFocusedThumbIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
        return i0;
    }

    /** getHaloRadius()I */
    public static int getHaloRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).haloRadius;
        return i0;
    }

    /** getHaloTintList()Landroid/content/res/ColorStateList; */
    public static Object getHaloTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).haloColor;
        return o0;
    }

    /** getLabelBehavior()I */
    public static int getLabelBehavior(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior;
        return i0;
    }

    /** getMinSeparation()F */
    public static float getMinSeparation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return Float.intBitsToFloat(i0);
    }

    /** getStepSize()F */
    public static float getStepSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
        return Float.intBitsToFloat(i0);
    }

    /** getThumbElevation()F */
    public static float getThumbElevation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getElevation());
        return Float.intBitsToFloat(i0);
    }

    /** getThumbRadius()I */
    public static int getThumbRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
        return i0;
    }

    /** getThumbStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getThumbStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getStrokeColor();
        return o0;
    }

    /** getThumbStrokeWidth()F */
    public static float getThumbStrokeWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getStrokeWidth());
        return Float.intBitsToFloat(i0);
    }

    /** getThumbTintList()Landroid/content/res/ColorStateList; */
    public static Object getThumbTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getFillColor();
        return o0;
    }

    /** getTickActiveRadius()I */
    public static int getTickActiveRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickActiveRadius;
        return i0;
    }

    /** getTickActiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickActiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorActive;
        return o0;
    }

    /** getTickInactiveRadius()I */
    public static int getTickInactiveRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickInactiveRadius;
        return i0;
    }

    /** getTickInactiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickInactiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorInactive;
        return o0;
    }

    /** getTickTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickTintList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorInactive;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorActive;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorActive;
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getTrackActiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackActiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorActive;
        return o0;
    }

    /** getTrackHeight()I */
    public static int getTrackHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
        return i0;
    }

    /** getTrackInactiveTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackInactiveTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorInactive;
        return o0;
    }

    /** getTrackSidePadding()I */
    public static int getTrackSidePadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
        return i0;
    }

    /** getTrackTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackTintList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorInactive;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorActive;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorActive;
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getTrackWidth()I */
    public static int getTrackWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
        return i0;
    }

    /** getValueFrom()F */
    public static float getValueFrom(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
        return Float.intBitsToFloat(i0);
    }

    /** getValueTo()F */
    public static float getValueTo(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
        return Float.intBitsToFloat(i0);
    }

    /** getValues()Ljava/util/List; */
    public static Object getValues(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** hasLabelFormatter()Z */
    public static int hasLabelFormatter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).formatter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isRtl()Z */
    public static int isRtl(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isTickVisible()Z */
    public static int isTickVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickVisible;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    ((api.com.google.android.material.slider.BaseSlider) self).attachLabelToContentView(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityEventSender;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).removeCallbacks(o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).labelsAreAnimatedIn = i0;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    ((api.com.google.android.material.slider.BaseSlider) self).detachLabelFromContentView(o1);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) self).$parent$onDetachedFromWindow();
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).validateConfigurationIfDirty();
                    ((api.com.google.android.material.slider.BaseSlider) self).maybeCalculateTicksCoordinates();
                case 2:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).calculateTrackCenter();
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    ((api.com.google.android.material.slider.BaseSlider) self).drawInactiveTrack(arg1, i1, i0);
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).getValues();
                    o1 = api.java.util.Collections.max(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    ((api.com.google.android.material.slider.BaseSlider) self).drawActiveTrack(arg1, i1, i0);
                case 4:
                    ((api.com.google.android.material.slider.BaseSlider) self).maybeDrawTicks(arg1);
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.android.view.View) self).isFocused();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    i1 = ((api.android.view.View) self).isEnabled();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    ((api.com.google.android.material.slider.BaseSlider) self).maybeDrawCompatHalo(arg1, i1, i0);
                case 8:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    i2 = -1;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).shouldAlwaysShowLabel();
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    i1 = ((api.android.view.View) self).isEnabled();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.slider.BaseSlider) self).ensureLabelsAdded();
                    block = 13; continue;
                case 12:
                    ((api.com.google.android.material.slider.BaseSlider) self).ensureLabelsRemoved();
                case 13:
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    ((api.com.google.android.material.slider.BaseSlider) self).drawThumbs(arg1, i1, i0);
                    return;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(arg1, arg2, arg3);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = -1;
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = arg1;
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityHelper;
                    arg2 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) oA1).clearKeyboardFocusForVirtualView(arg2);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).focusThumbOnFocusGained(arg2);
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityHelper;
                    arg2 = ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) oA1).requestKeyboardFocusForVirtualView(arg2);
                case 3:
                    return;
            }
        }
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).$parent$onKeyDown(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i1;
                case 4:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    i3 = -1;
                    if (i0 != i3) { block = 9; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).onKeyDownNoActiveThumb(arg1, arg2);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 8; continue;
                case 7:
                    arg1 = ((api.android.view.View) self).$parent$onKeyDown(arg1, arg2);
                case 8:
                    return arg1;
                case 9:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).isLongPress;
                    i4 = ((api.android.view.KeyEvent) arg2).isLongPress();
                    i0 = i0 | i4;
                    ((api.com.google.android.material.slider.BaseSlider) self).isLongPress = i0;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).calculateIncrementForKey(arg1);
                    if (o0 == null) { block = 13; continue; }
                case 10:
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    iA2 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    oA1 = ((api.java.util.ArrayList) oA1).get(iA2);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    arg1 = Float.floatToRawIntBits(((api.java.lang.Float) oA1).floatValue());
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(iA2));
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).snapActiveThumbToValue(Float.intBitsToFloat(arg1));
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
                    ((api.android.view.View) self).postInvalidate();
                case 12:
                    return i2;
                case 13:
                    i0 = 23;
                    if (arg1 == i0) { block = 22; continue; }
                case 14:
                    i0 = 61;
                    if (arg1 == i0) { block = 17; continue; }
                case 15:
                    i0 = 66;
                    if (arg1 == i0) { block = 22; continue; }
                case 16:
                    arg1 = ((api.android.view.View) self).$parent$onKeyDown(arg1, arg2);
                    return arg1;
                case 17:
                    arg1 = ((api.android.view.KeyEvent) arg2).hasNoModifiers();
                    if (arg1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i2);
                    return arg1;
                case 19:
                    arg1 = ((api.android.view.KeyEvent) arg2).isShiftPressed();
                    if (arg1 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).moveFocus(i3);
                    return arg1;
                case 21:
                    return i1;
                case 22:
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i3;
                    ((api.android.view.View) self).postInvalidate();
                    return i2;
            }
        }
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.slider.BaseSlider) self).isLongPress = i0;
        arg1 = ((api.android.view.View) self).$parent$onKeyUp(arg1, arg2);
        return arg1;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.google.android.material.slider.BaseSlider) self).widgetHeight;
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).shouldAlwaysShowLabel();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    o0 = ((api.java.util.List) o0).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    i2 = ((api.com.google.android.material.tooltip.TooltipDrawable) o0).getIntrinsicHeight();
                case 3:
                    arg2 = arg2 + i2;
                    i0 = 0x40000000;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i0);
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.slider.BaseSlider$SliderState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider$SliderState) arg1).valueFrom);
                    ((api.com.google.android.material.slider.BaseSlider) self).valueFrom = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider$SliderState) arg1).valueTo);
                    ((api.com.google.android.material.slider.BaseSlider) self).valueTo = Float.intBitsToFloat(i0);
                    o0 = ((api.com.google.android.material.slider.BaseSlider$SliderState) arg1).values;
                    ((api.com.google.android.material.slider.BaseSlider) self).setValuesInternal(o0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider$SliderState) arg1).stepSize);
                    ((api.com.google.android.material.slider.BaseSlider) self).stepSize = Float.intBitsToFloat(i0);
                    iA1 = ((api.com.google.android.material.slider.BaseSlider$SliderState) arg1).hasFocus;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).requestFocus();
                case 2:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.google.android.material.slider.BaseSlider$SliderState.$allocate();
        ((api.com.google.android.material.slider.BaseSlider$SliderState) o1).$init(o0);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
        ((api.com.google.android.material.slider.BaseSlider$SliderState) o1).valueFrom = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
        ((api.com.google.android.material.slider.BaseSlider$SliderState) o1).valueTo = Float.intBitsToFloat(i0);
        o0 = api.java.util.ArrayList.$allocate();
        o2 = ((api.com.google.android.material.slider.BaseSlider) self).values;
        ((api.java.util.ArrayList) o0).$init(o2);
        ((api.com.google.android.material.slider.BaseSlider$SliderState) o1).values = o0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
        ((api.com.google.android.material.slider.BaseSlider$SliderState) o1).stepSize = Float.intBitsToFloat(i0);
        i0 = ((api.android.view.View) self).hasFocus();
        ((api.com.google.android.material.slider.BaseSlider$SliderState) o1).hasFocus = i0;
        return o1;
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).updateTrackWidth(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
        return;
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i3 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.slider.BaseSlider) self).touchPosition = Float.intBitsToFloat(i2);
                    i3 = 0;
                    o3 = null;
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.slider.BaseSlider) self).touchPosition = Float.intBitsToFloat(i2);
                    i3 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.slider.BaseSlider) self).touchPosition = Float.intBitsToFloat(i2);
                    i2 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i3 = 1;
                    if (i2 == 0) { block = 24; continue; }
                case 3:
                    if (i2 == i3) { block = 15; continue; }
                case 4:
                    i4 = 2;
                    if (i2 == i4) { block = 7; continue; }
                case 5:
                    i0 = 3;
                    if (i2 == i0) { block = 15; continue; }
                case 6:
                    block = 29; continue;
                case 7:
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed;
                    if (i2 != 0) { block = 12; continue; }
                case 8:
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).isPotentialVerticalScroll(arg1);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).touchDownX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).scaledTouchSlop;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 >= 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    o0 = ((api.android.view.View) self).getParent();
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i3);
                    ((api.com.google.android.material.slider.BaseSlider) self).onStartTrackingTouch();
                case 12:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).pickActiveThumb();
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 29; continue;
                case 14:
                    ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed = i3;
                    ((api.com.google.android.material.slider.BaseSlider) self).snapTouchPosition();
                    ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
                    ((api.android.view.View) self).invalidate();
                    block = 29; continue;
                case 15:
                    ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed = i1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).lastEvent;
                    if (o0 == null) { block = 21; continue; }
                case 16:
                    i0 = ((api.android.view.MotionEvent) o0).getActionMasked();
                    if (i0 != 0) { block = 21; continue; }
                case 17:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).lastEvent;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o0).getX());
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).scaledTouchSlop;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 21; continue; }
                case 18:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).lastEvent;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o0).getY());
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).scaledTouchSlop;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 21; continue; }
                case 19:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).pickActiveThumb();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    ((api.com.google.android.material.slider.BaseSlider) self).onStartTrackingTouch();
                case 21:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    i1 = -1;
                    if (i0 == i1) { block = 23; continue; }
                case 22:
                    ((api.com.google.android.material.slider.BaseSlider) self).snapTouchPosition();
                    ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i1;
                    ((api.com.google.android.material.slider.BaseSlider) self).onStopTrackingTouch();
                case 23:
                    ((api.android.view.View) self).invalidate();
                    block = 29; continue;
                case 24:
                    ((api.com.google.android.material.slider.BaseSlider) self).touchDownX = Float.intBitsToFloat(i0);
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).isPotentialVerticalScroll(arg1);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 29; continue;
                case 26:
                    o0 = ((api.android.view.View) self).getParent();
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i3);
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).pickActiveThumb();
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    ((api.android.view.View) self).requestFocus();
                    ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed = i3;
                    ((api.com.google.android.material.slider.BaseSlider) self).snapTouchPosition();
                    ((api.com.google.android.material.slider.BaseSlider) self).updateHaloHotspot();
                    ((api.android.view.View) self).invalidate();
                    ((api.com.google.android.material.slider.BaseSlider) self).onStartTrackingTouch();
                case 29:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbIsPressed;
                    ((api.android.view.View) self).setPressed(i0);
                    arg1 = api.android.view.MotionEvent.obtain(arg1);
                    ((api.com.google.android.material.slider.BaseSlider) self).lastEvent = arg1;
                    return i3;
            }
        }
    }

    /** onVisibilityChanged(Landroid/view/View;I)V */
    public static void onVisibilityChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onVisibilityChanged(arg1, arg2);
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    arg1 = api.com.google.android.material.internal.ViewUtils.getContentViewOverlay(self);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    oA2 = ((api.com.google.android.material.slider.BaseSlider) self).labels;
                    oA2 = ((api.java.util.List) oA2).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.tooltip.TooltipDrawable.class);
                    ((api.com.google.android.material.internal.ViewOverlayImpl) arg1).remove(o0);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** pickActiveThumb()Z */
    public static int pickActiveThumb(Object self) throws Throwable {
        Object o4 = null, o5 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    i1 = 1;
                    i2 = -1;
                    if (i0 == i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).getValueOfTouchPositionAbsolute());
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueToX(Float.intBitsToFloat(i0)));
                    i4 = 0;
                    o4 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i4;
                    o5 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Float.class);
                    i5 = Float.floatToRawIntBits(((api.java.lang.Float) o5).floatValue());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    i6 = i1;
                case 3:
                    o7 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i7 = ((api.java.util.ArrayList) o7).size();
                    if (i6 >= i7) { block = 21; continue; }
                case 4:
                    o7 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o7 = ((api.java.util.ArrayList) o7).get(i6);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Float.class);
                    i7 = Float.floatToRawIntBits(((api.java.lang.Float) o7).floatValue());
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i0));
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i7)));
                    o8 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    o8 = ((api.java.util.ArrayList) o8).get(i6);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Float.class);
                    i8 = Float.floatToRawIntBits(((api.java.lang.Float) o8).floatValue());
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueToX(Float.intBitsToFloat(i8)));
                    i9 = api.java.lang.Float.compare(Float.intBitsToFloat(i7), Float.intBitsToFloat(i5));
                    if (i9 <= i1) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    i9 = ((api.com.google.android.material.slider.BaseSlider) self).isRtl();
                    i10 = 0;
                    o10 = null;
                    if (i9 == 0) { block = 10; continue; }
                case 7:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    if (i9 <= 0) { block = 9; continue; }
                case 8:
                    i9 = i1;
                    block = 12; continue;
                case 9:
                    i9 = i4;
                    block = 12; continue;
                case 10:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    if (i9 >= 0) { block = 9; continue; }
                case 11:
                    block = 8; continue;
                case 12:
                    i10 = api.java.lang.Float.compare(Float.intBitsToFloat(i7), Float.intBitsToFloat(i5));
                    if (i10 >= 0) { block = 14; continue; }
                case 13:
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i6;
                    block = 19; continue;
                case 14:
                    i10 = api.java.lang.Float.compare(Float.intBitsToFloat(i7), Float.intBitsToFloat(i5));
                    if (i10 != 0) { block = 20; continue; }
                case 15:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                    i8 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i8)));
                    i10 = ((api.com.google.android.material.slider.BaseSlider) self).scaledTouchSlop;
                    i10 = Float.floatToRawIntBits((float) i10);
                    i8 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(i10));
                    if (i8 >= 0) { block = 17; continue; }
                case 16:
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i2;
                    return i4;
                case 17:
                    if (i9 == 0) { block = 20; continue; }
                case 18:
                    ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = i6;
                case 19:
                    i5 = i7;
                case 20:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 21:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx;
                    if (i0 == i2) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i1 = i4;
                case 24:
                    return i1;
            }
        }
    }

    /** removeOnChangeListener(Lcom/google/android/material/slider/BaseOnChangeListener;)V */
    public static void removeOnChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).changeListeners;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** removeOnSliderTouchListener(Lcom/google/android/material/slider/BaseOnSliderTouchListener;)V */
    public static void removeOnSliderTouchListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).touchListeners;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** setActiveThumbIndex(I)V */
    public static void setActiveThumbIndex(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).activeThumbIdx = arg1;
        return;
    }

    /** setCustomThumbDrawable(I)V */
    public static void setCustomThumbDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getDrawable(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setCustomThumbDrawable(oA1);
        return;
    }

    /** setCustomThumbDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setCustomThumbDrawable$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.slider.BaseSlider) self).initializeCustomThumbDrawable(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawable = arg1;
        arg1 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues;
        ((api.java.util.List) arg1).clear();
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setCustomThumbDrawablesForValues([I)V */
    public static void setCustomThumbDrawablesForValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.android.graphics.drawable.Drawable[i0];
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.View) self).getResources();
                    i3 = ((int[]) arg1)[i1];
                    o2 = ((api.android.content.res.Resources) o2).getDrawable(i3);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.com.google.android.material.slider.BaseSlider) self).setCustomThumbDrawablesForValues(o0);
                    return;
            }
        }
    }

    /** setCustomThumbDrawablesForValues([Landroid/graphics/drawable/Drawable;)V */
    public static void setCustomThumbDrawablesForValues$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawable = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues = o0;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues;
                    o2 = ((api.com.google.android.material.slider.BaseSlider) self).initializeCustomThumbDrawable(o2);
                    ((api.java.util.List) o3).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.view.View) self).postInvalidate();
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setEnabled(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = 2;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setLayerType(arg1, o0);
                    return;
            }
        }
    }

    /** setFocusedThumbIndex(I)V */
    public static void setFocusedThumbIndex(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).values;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).focusedThumbIdx = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).accessibilityHelper;
                    ((api.androidx.customview.widget.ExploreByTouchHelper) o0).requestKeyboardFocusForVirtualView(arg1);
                    ((api.android.view.View) self).postInvalidate();
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "index out of range";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setHaloRadius(I)V */
    public static void setHaloRadius(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).haloRadius;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).haloRadius = arg1;
                    oA1 = ((api.android.view.View) self).getBackground();
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).shouldDrawCompatHalo();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = (oA1 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    oA1 = bridge.Runtime.cast(oA1, api.android.graphics.drawable.RippleDrawable.class);
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).haloRadius;
                    api.com.google.android.material.drawable.DrawableUtils.setRippleDrawableRadius(oA1, i0);
                    return;
                case 5:
                    ((api.android.view.View) self).postInvalidate();
                    return;
            }
        }
    }

    /** setHaloRadiusResource(I)V */
    public static void setHaloRadiusResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setHaloRadius(arg1);
        return;
    }

    /** setHaloTintList(Landroid/content/res/ColorStateList;)V */
    public static void setHaloTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).haloColor;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).haloColor = arg1;
                    o0 = ((api.android.view.View) self).getBackground();
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).shouldDrawCompatHalo();
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.RippleDrawable.class);
                    ((api.android.graphics.drawable.RippleDrawable) o0).setColor(arg1);
                    return;
                case 5:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).haloPaint;
                    iA1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(arg1);
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).haloPaint;
                    i0 = 63;
                    ((api.android.graphics.Paint) arg1).setAlpha(i0);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setLabelBehavior(I)V */
    public static void setLabelBehavior(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).labelBehavior = arg1;
                    ((api.android.view.View) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setLabelFormatter(Lcom/google/android/material/slider/LabelFormatter;)V */
    public static void setLabelFormatter(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).formatter = arg1;
        return;
    }

    /** setSeparationUnit(I)V */
    public static void setSeparationUnit(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).separationUnit = arg1;
        arg1 = 1;
        ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig = arg1;
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setStepSize(F)V */
    public static void setStepSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).stepSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).stepSize = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig = bits1;
                    ((api.android.view.View) self).postInvalidate();
                case 3:
                    return;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueFrom);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).valueTo);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o1 = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
                    oA1 = api.java.lang.String.format(o1, oA1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setThumbElevation(F)V */
    public static void setThumbElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(bits1));
        return;
    }

    /** setThumbElevationResource(I)V */
    public static void setThumbElevationResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.slider.BaseSlider) self).setThumbElevation(Float.intBitsToFloat(arg1));
        return;
    }

    /** setThumbRadius(I)V */
    public static void setThumbRadius(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius = arg1;
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    o0 = api.com.google.android.material.shape.ShapeAppearanceModel.builder();
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).setAllCorners(i2, Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).build();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA1).setShapeAppearanceModel(o0);
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i1 = i0 * 2;
                    i0 = i0 * 2;
                    ((api.android.graphics.drawable.Drawable) oA1).setBounds(i2, i2, i1, i0);
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawable;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.slider.BaseSlider) self).adjustCustomThumbDrawableBounds(oA1);
                case 4:
                    oA1 = ((api.com.google.android.material.slider.BaseSlider) self).customThumbDrawablesForValues;
                    oA1 = ((api.java.util.List) oA1).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.Drawable.class);
                    ((api.com.google.android.material.slider.BaseSlider) self).adjustCustomThumbDrawableBounds(o0);
                    block = 5; continue;
                case 7:
                    ((api.com.google.android.material.slider.BaseSlider) self).updateWidgetLayout();
                    return;
            }
        }
    }

    /** setThumbRadiusResource(I)V */
    public static void setThumbRadiusResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setThumbRadius(arg1);
        return;
    }

    /** setThumbStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setThumbStrokeColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setStrokeColor(arg1);
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setThumbStrokeColorResource(I)V */
    public static void setThumbStrokeColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
                    ((api.com.google.android.material.slider.BaseSlider) self).setThumbStrokeColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setThumbStrokeWidth(F)V */
    public static void setThumbStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setStrokeWidth(Float.intBitsToFloat(bits1));
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setThumbStrokeWidthResource(I)V */
    public static void setThumbStrokeWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getResources();
                    arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
                    ((api.com.google.android.material.slider.BaseSlider) self).setThumbStrokeWidth(Float.intBitsToFloat(arg1));
                case 2:
                    return;
            }
        }
    }

    /** setThumbTintList(Landroid/content/res/ColorStateList;)V */
    public static void setThumbTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getFillColor();
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).defaultThumbDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(arg1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTickActiveRadius(I)V */
    public static void setTickActiveRadius(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickActiveRadius;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).tickActiveRadius = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).activeTicksPaint;
                    arg1 = arg1 * 2;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(arg1));
                    ((api.com.google.android.material.slider.BaseSlider) self).updateWidgetLayout();
                case 2:
                    return;
            }
        }
    }

    /** setTickActiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickActiveTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorActive;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).tickColorActive = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).activeTicksPaint;
                    iA1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(arg1);
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTickInactiveRadius(I)V */
    public static void setTickInactiveRadius(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickInactiveRadius;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).tickInactiveRadius = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTicksPaint;
                    arg1 = arg1 * 2;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(arg1));
                    ((api.com.google.android.material.slider.BaseSlider) self).updateWidgetLayout();
                case 2:
                    return;
            }
        }
    }

    /** setTickInactiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickInactiveTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).tickColorInactive;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).tickColorInactive = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTicksPaint;
                    iA1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(arg1);
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTickTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).setTickInactiveTintList(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setTickActiveTintList(arg1);
        return;
    }

    /** setTickVisible(Z)V */
    public static void setTickVisible(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).tickVisible;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).tickVisible = arg1;
                    ((api.android.view.View) self).postInvalidate();
                case 2:
                    return;
            }
        }
    }

    /** setTrackActiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackActiveTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorActive;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).trackColorActive = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).activeTrackPaint;
                    iA1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(arg1);
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTrackHeight(I)V */
    public static void setTrackHeight(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackHeight;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.slider.BaseSlider) self).trackHeight = arg1;
                    ((api.com.google.android.material.slider.BaseSlider) self).invalidateTrack();
                    ((api.com.google.android.material.slider.BaseSlider) self).updateWidgetLayout();
                case 2:
                    return;
            }
        }
    }

    /** setTrackInactiveTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackInactiveTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).trackColorInactive;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.slider.BaseSlider) self).trackColorInactive = arg1;
                    o0 = ((api.com.google.android.material.slider.BaseSlider) self).inactiveTrackPaint;
                    iA1 = ((api.com.google.android.material.slider.BaseSlider) self).getColorForState(arg1);
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTrackTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackTintList(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.slider.BaseSlider) self).setTrackInactiveTintList(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setTrackActiveTintList(arg1);
        return;
    }

    /** setValueFrom(F)V */
    public static void setValueFrom(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).valueFrom = Float.intBitsToFloat(bits1);
        bits1 = 1;
        ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig = bits1;
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setValueTo(F)V */
    public static void setValueTo(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).valueTo = Float.intBitsToFloat(bits1);
        bits1 = 1;
        ((api.com.google.android.material.slider.BaseSlider) self).dirtyConfig = bits1;
        ((api.android.view.View) self).postInvalidate();
        return;
    }

    /** setValues(Ljava/util/List;)V */
    public static void setValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setValuesInternal(o0);
        return;
    }

    /** setValues([Ljava/lang/Float;)V */
    public static void setValues$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.java.util.Collections.addAll(o0, arg1);
        ((api.com.google.android.material.slider.BaseSlider) self).setValuesInternal(o0);
        return;
    }

    /** updateBoundsForVirtualViewId(ILandroid/graphics/Rect;)V */
    public static void updateBoundsForVirtualViewId(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.slider.BaseSlider) self).trackSidePadding;
                    o1 = ((api.com.google.android.material.slider.BaseSlider) self).getValues();
                    oA1 = ((api.java.util.List) o1).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    arg1 = Float.floatToRawIntBits(((api.java.lang.Float) oA1).floatValue());
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.slider.BaseSlider) self).normalizeValue(Float.intBitsToFloat(arg1)));
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).trackWidth;
                    i1 = Float.floatToRawIntBits((float) i1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i1));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    i0 = i0 + arg1;
                    arg1 = ((api.com.google.android.material.slider.BaseSlider) self).calculateTrackCenter();
                    i1 = ((api.com.google.android.material.slider.BaseSlider) self).thumbRadius;
                    i2 = ((api.com.google.android.material.slider.BaseSlider) self).minTouchTargetSize;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i1 = i1 / 2;
                    i2 = i0 - i1;
                    i3 = arg1 - i1;
                    i0 = i0 + i1;
                    arg1 = arg1 + i1;
                    ((api.android.graphics.Rect) arg2).set(i2, i3, i0, arg1);
                    return;
            }
        }
    }
}
