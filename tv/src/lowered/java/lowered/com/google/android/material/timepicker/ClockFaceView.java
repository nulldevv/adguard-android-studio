package lowered.com.google.android.material.timepicker;

/** ClockFaceView.java (com.google.android.material.timepicker.ClockFaceView) */
public final class ClockFaceView {
    public static final float EPSILON = 0x1.0624de0000000p-10f;
    public static final int INITIAL_CAPACITY = 12;
    public static final String VALUE_PLACEHOLDER = "";
    public int clockHandPadding;
    /** Lcom/google/android/material/timepicker/ClockHandView; */
    public Object clockHandView;
    public int clockSize;
    public float currentHandRotation;
    /** [I */
    public int[] gradientColors;
    /** [F */
    public float[] gradientPositions;
    public int minimumHeight;
    public int minimumWidth;
    /** Landroid/graphics/RectF; */
    public Object scratch;
    /** Landroid/graphics/Rect; */
    public Object scratchLineBounds;
    /** Landroid/content/res/ColorStateList; */
    public Object textColor;
    /** Landroid/util/SparseArray; */
    public Object textViewPool;
    /** Landroid/graphics/Rect; */
    public Object textViewRect;
    /** Landroidx/core/view/AccessibilityDelegateCompat; */
    public Object valueAccessibilityDelegate;
    /** [Ljava/lang/String; */
    public String[] values;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.ClockFaceView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.materialClockStyle;
        ((api.com.google.android.material.timepicker.ClockFaceView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.timepicker.RadialViewGroup) self).$init(arg1, arg2, arg3);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewRect = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).scratchLineBounds = o0;
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool = o0;
                    i0 = 3;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1063675494);
                    ((float[]) o0)[2] = Float.intBitsToFloat(1065353216);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).gradientPositions = o0;
                    o0 = api.com.google.android.material.R$styleable.ClockFaceView;
                    i1 = api.com.google.android.material.R$style.Widget_MaterialComponents_TimePicker_Clock;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, i1);
                    oA3 = ((api.android.view.View) self).getResources();
                    i0 = api.com.google.android.material.R$styleable.ClockFaceView_clockNumberTextColor;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, i0);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).textColor = o0;
                    o1 = api.android.view.LayoutInflater.from(arg1);
                    i2 = api.com.google.android.material.R$layout.material_clockface_view;
                    i3 = 1;
                    ((api.android.view.LayoutInflater) o1).inflate(i2, self, i3);
                    i1 = api.com.google.android.material.R$id.material_clock_hand;
                    o1 = ((api.android.view.View) self).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.timepicker.ClockHandView.class);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView = o1;
                    i2 = api.com.google.android.material.R$dimen.material_clock_hand_padding;
                    i2 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(i2);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandPadding = i2;
                    i2 = 0x10100a1;
                    o2 = new int[] {i2};
                    i4 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    i2 = ((api.android.content.res.ColorStateList) o0).getColorForState(o2, i4);
                    i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    o0 = new int[] {i2, i2, i0};
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).gradientColors = o0;
                    ((api.com.google.android.material.timepicker.ClockHandView) o1).addOnRotateListener(self);
                    i0 = api.com.google.android.material.R$color.material_timepicker_clockface;
                    o0 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(arg1, i0);
                    i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    i1 = api.com.google.android.material.R$styleable.ClockFaceView_clockFaceBackgroundColor;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, i1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                case 3:
                    ((api.com.google.android.material.timepicker.RadialViewGroup) self).setBackgroundColor(i0);
                    arg1 = ((api.android.view.View) self).getViewTreeObserver();
                    o0 = api.com.google.android.material.timepicker.ClockFaceView$1.$allocate();
                    ((api.com.google.android.material.timepicker.ClockFaceView$1) o0).$init(self);
                    ((api.android.view.ViewTreeObserver) arg1).addOnPreDrawListener(o0);
                    ((api.android.view.View) self).setFocusable(i3);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    arg1 = api.com.google.android.material.timepicker.ClockFaceView$2.$allocate();
                    ((api.com.google.android.material.timepicker.ClockFaceView$2) arg1).$init(self);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).valueAccessibilityDelegate = arg1;
                    iA1 = 12;
                    arg1 = new api.java.lang.String[iA1];
                    arg2 = "";
                    api.java.util.Arrays.fill(arg1, arg2);
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).setValues(arg1, iA2);
                    iA1 = api.com.google.android.material.R$dimen.material_time_picker_minimum_screen_height;
                    iA1 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(iA1);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).minimumHeight = iA1;
                    iA1 = api.com.google.android.material.R$dimen.material_time_picker_minimum_screen_width;
                    iA1 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(iA1);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).minimumWidth = iA1;
                    iA1 = api.com.google.android.material.R$dimen.material_clock_size;
                    iA1 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(iA1);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).clockSize = iA1;
                    return;
            }
        }
    }

    /** access$000(Lcom/google/android/material/timepicker/ClockFaceView;)Lcom/google/android/material/timepicker/ClockHandView; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.ClockFaceView) arg1).clockHandView;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/timepicker/ClockFaceView;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.timepicker.ClockFaceView) arg1).clockHandPadding;
        return iA0;
    }

    /** access$200(Lcom/google/android/material/timepicker/ClockFaceView;)Landroid/util/SparseArray; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.ClockFaceView) arg1).textViewPool;
        return arg1;
    }

    /** access$300(Lcom/google/android/material/timepicker/ClockFaceView;)Landroid/graphics/Rect; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.timepicker.ClockFaceView) arg1).textViewRect;
        return arg1;
    }

    /** findIntersectingTextView()V */
    public static void findIntersectingTextView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView;
                    o0 = ((api.com.google.android.material.timepicker.ClockHandView) o0).getCurrentSelectorBox();
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).getSelectedTextView(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    i4 = ((api.android.util.SparseArray) o4).size();
                    if (i3 >= i4) { block = 9; continue; }
                case 2:
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    o4 = ((api.android.util.SparseArray) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    if (o4 != o1) { block = 6; continue; }
                case 5:
                    i5 = 1;
                    block = 7; continue;
                case 6:
                    i5 = i2;
                case 7:
                    ((api.android.widget.TextView) o4).setSelected(i5);
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).getGradientForTextView(o0, o4);
                    o6 = ((api.android.widget.TextView) o4).getPaint();
                    ((api.android.graphics.Paint) o6).setShader(o5);
                    ((api.android.view.View) o4).invalidate();
                case 8:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** getGradientForTextView(Landroid/graphics/RectF;Landroid/widget/TextView;)Landroid/graphics/RadialGradient; */
    public static Object getGradientForTextView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewRect;
                    ((api.android.view.View) arg2).getHitRect(o0);
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewRect;
                    ((api.android.graphics.RectF) o0).set$2(o1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratchLineBounds;
                    ((api.android.widget.TextView) arg2).getLineBounds(i0, o1);
                    arg2 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratchLineBounds;
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = ((api.android.graphics.Rect) o0).top;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg2).inset(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    arg2 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    iA2 = api.android.graphics.RectF.intersects(arg1, arg2);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg2 = api.android.graphics.RadialGradient.$allocate();
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerX());
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerY());
                    o2 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).top);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).width());
                    i0 = 0x3f000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).gradientColors;
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).gradientPositions;
                    o6 = api.android.graphics.Shader$TileMode.CLAMP;
                    o0 = arg2;
                    ((api.android.graphics.RadialGradient) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4, o5, o6);
                    return arg2;
            }
        }
    }

    /** getSelectedTextView(Landroid/graphics/RectF;)Landroid/widget/TextView; */
    public static Object getSelectedTextView(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x7f7fffff;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    i3 = ((api.android.util.SparseArray) o3).size();
                    if (i2 >= i3) { block = 7; continue; }
                case 2:
                    o3 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    o3 = ((api.android.util.SparseArray) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewRect;
                    ((api.android.view.View) o3).getHitRect(o4);
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewRect;
                    ((api.android.graphics.RectF) o4).set$2(o5);
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    ((api.android.graphics.RectF) o4).union(arg1);
                    o4 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).width());
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).scratch;
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o5).height());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0));
                    if (i5 >= 0) { block = 6; continue; }
                case 5:
                    o1 = o3;
                    i0 = i4;
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** max3(FFF)F */
    public static float max3(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1)));
        bits0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2)));
        return Float.intBitsToFloat(bits0);
    }

    /** updateTextViews(I)V */
    public static void updateTextViews(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    o1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    i1 = ((api.android.util.SparseArray) o1).size();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).values;
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = api.java.lang.Math.max(i5, i1);
                    if (i3 >= i5) { block = 11; continue; }
                case 2:
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    o5 = ((api.android.util.SparseArray) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    o6 = ((api.com.google.android.material.timepicker.ClockFaceView) self).values;
                    i6 = java.lang.reflect.Array.getLength(o6);
                    if (i3 < i6) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewGroup) self).removeView(o5);
                    o5 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    ((api.android.util.SparseArray) o5).remove(i3);
                    block = 10; continue;
                case 4:
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    i5 = api.com.google.android.material.R$layout.material_clockface_textview;
                    o5 = ((api.android.view.LayoutInflater) o0).inflate(i5, self, i2);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    o6 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    ((api.android.util.SparseArray) o6).put(i3, o5);
                    ((api.android.view.ViewGroup) self).addView(o5);
                case 6:
                    o6 = ((api.com.google.android.material.timepicker.ClockFaceView) self).values;
                    o6 = ((Object[]) o6)[i3];
                    ((api.android.widget.TextView) o5).setText(o6);
                    i6 = api.com.google.android.material.R$id.material_value_index;
                    o7 = api.java.lang.Integer.valueOf(i3);
                    ((api.android.view.View) o5).setTag(i6, o7);
                    i6 = i3 / 12;
                    i7 = 1;
                    i6 = i6 + i7;
                    i8 = api.com.google.android.material.R$id.material_clock_level;
                    o9 = api.java.lang.Integer.valueOf(i6);
                    ((api.android.view.View) o5).setTag(i8, o9);
                    if (i6 <= i7) { block = 8; continue; }
                case 7:
                    i4 = i7;
                case 8:
                    o6 = ((api.com.google.android.material.timepicker.ClockFaceView) self).valueAccessibilityDelegate;
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(o5, o6);
                    o6 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textColor;
                    ((api.android.widget.TextView) o5).setTextColor(o6);
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    o6 = ((api.android.view.View) self).getResources();
                    o7 = ((api.com.google.android.material.timepicker.ClockFaceView) self).values;
                    o7 = ((Object[]) o7)[i3];
                    o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                    o6 = ((api.android.content.res.Resources) o6).getString(arg1, o7);
                    ((api.android.view.View) o5).setContentDescription(o6);
                case 10:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 11:
                    oA1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView;
                    ((api.com.google.android.material.timepicker.ClockHandView) oA1).setMultiLevel(i4);
                    return;
            }
        }
    }

    /** getCurrentLevel()I */
    public static int getCurrentLevel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView;
        i0 = ((api.com.google.android.material.timepicker.ClockHandView) o0).getCurrentLevel();
        return i0;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
        o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).values;
        i0 = java.lang.reflect.Array.getLength(o0);
        i1 = 0;
        o1 = null;
        i2 = 1;
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i2, i0, i1, i2);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setCollectionInfo(o0);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
        ((api.com.google.android.material.timepicker.ClockFaceView) self).findIntersectingTextView();
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        oA1 = ((api.android.view.View) self).getResources();
        oA1 = ((api.android.content.res.Resources) oA1).getDisplayMetrics();
        arg2 = ((api.android.util.DisplayMetrics) oA1).heightPixels;
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg1 = ((api.android.util.DisplayMetrics) oA1).widthPixels;
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockSize;
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).minimumHeight;
        i1 = Float.floatToRawIntBits((float) i1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(arg2));
        arg2 = ((api.com.google.android.material.timepicker.ClockFaceView) self).minimumWidth;
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
        arg1 = 0x3f800000;
        arg1 = Float.floatToRawIntBits(api.com.google.android.material.timepicker.ClockFaceView.max3(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg1)));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(arg1));
        arg1 = (int) Float.intBitsToFloat(i0);
        arg2 = 0x40000000;
        arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, arg2);
        ((api.android.view.View) self).setMeasuredDimension(arg1, arg1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onMeasure(arg2, arg2);
        return;
    }

    /** onRotate(FZ)V */
    public static void onRotate(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.timepicker.ClockFaceView) self).currentHandRotation);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(bits1));
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(arg2)));
                    i0 = 0x3a83126f;
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).currentHandRotation = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.timepicker.ClockFaceView) self).findIntersectingTextView();
                case 2:
                    return;
            }
        }
    }

    /** setCurrentLevel(I)V */
    public static void setCurrentLevel(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).setCurrentLevel(arg1);
        return;
    }

    /** setHandRotation(F)V */
    public static void setHandRotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView;
        ((api.com.google.android.material.timepicker.ClockHandView) o0).setHandRotation(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.timepicker.ClockFaceView) self).findIntersectingTextView();
        return;
    }

    /** setRadius(I)V */
    public static void setRadius(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).getRadius();
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.RadialViewGroup) self).$parent$setRadius(arg1);
                    oA1 = ((api.com.google.android.material.timepicker.ClockFaceView) self).clockHandView;
                    i0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).getRadius();
                    ((api.com.google.android.material.timepicker.ClockHandView) oA1).setCircleRadius(i0);
                case 2:
                    return;
            }
        }
    }

    /** setValues([Ljava/lang/String;I)V */
    public static void setValues(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.timepicker.ClockFaceView) self).values = arg1;
        ((api.com.google.android.material.timepicker.ClockFaceView) self).updateTextViews(arg2);
        return;
    }

    /** updateLayoutParams()V */
    public static void updateLayoutParams(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.timepicker.RadialViewGroup) self).$parent$updateLayoutParams();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    i2 = ((api.android.util.SparseArray) o2).size();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.timepicker.ClockFaceView) self).textViewPool;
                    o2 = ((api.android.util.SparseArray) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    ((api.android.view.View) o2).setVisibility(i0);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
