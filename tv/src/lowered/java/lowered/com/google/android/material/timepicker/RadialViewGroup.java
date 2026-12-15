package lowered.com.google.android.material.timepicker;

/** RadialViewGroup.java (com.google.android.material.timepicker.RadialViewGroup) */
public final class RadialViewGroup {
    public static final int LEVEL_1 = 1;
    public static final int LEVEL_2 = 2;
    public static final float LEVEL_RADIUS_RATIO = 0x1.51eb860000000p-1f;
    public static final String SKIP_TAG = "skip";
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object background;
    public int radius;
    /** Ljava/lang/Runnable; */
    public Object updateLayoutParametersRunnable;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(arg1, arg2, arg3);
        o0 = api.android.view.LayoutInflater.from(arg1);
        i1 = api.com.google.android.material.R$layout.material_radial_view_group;
        ((api.android.view.LayoutInflater) o0).inflate(i1, self);
        o0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).createBackground();
        api.androidx.core.view.ViewCompat.setBackground(self, o0);
        o0 = api.com.google.android.material.R$styleable.RadialViewGroup;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, i1);
        iA2 = api.com.google.android.material.R$styleable.RadialViewGroup_materialCircleRadius;
        iA2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA2, i1);
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).radius = iA2;
        arg2 = api.com.google.android.material.timepicker.c.$allocate();
        ((api.com.google.android.material.timepicker.c) arg2).$init(self);
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParametersRunnable = arg2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** addConstraints(Ljava/util/List;Landroidx/constraintlayout/widget/ConstraintSet;I)V */
    public static void addConstraints(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.List) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    i2 = ((api.android.view.View) o2).getId();
                    i3 = api.com.google.android.material.R$id.circle_center;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).constrainCircle(i2, i3, arg3, Float.intBitsToFloat(i1));
                    i2 = ((api.java.util.List) arg1).size();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0x43b40000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** createBackground()Landroid/graphics/drawable/Drawable; */
    public static Object createBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init();
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).background = o0;
        o1 = api.com.google.android.material.shape.RelativeCornerSize.$allocate();
        i2 = 0x3f000000;
        ((api.com.google.android.material.shape.RelativeCornerSize) o1).$init(Float.intBitsToFloat(i2));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setCornerSize(o1);
        o0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).background;
        i1 = -1;
        o1 = api.android.content.res.ColorStateList.valueOf(i1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
        o0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).background;
        return o0;
    }

    /** shouldSkipView(Landroid/view/View;)Z */
    public static int shouldSkipView(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "skip";
        arg1 = ((api.android.view.View) arg1).getTag();
        iA0 = ((api.java.lang.String) o0).$equals(arg1);
        return iA0;
    }

    /** updateLayoutParamsAsync()V */
    public static void updateLayoutParamsAsync(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getHandler();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParametersRunnable;
                    ((api.android.os.Handler) o0).removeCallbacks(o1);
                    o1 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParametersRunnable;
                    ((api.android.os.Handler) o0).post(o1);
                case 2:
                    return;
            }
        }
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                    arg2 = ((api.android.view.View) arg1).getId();
                    iA3 = -1;
                    if (arg2 != iA3) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.view.ViewCompat.generateViewId();
                    ((api.android.view.View) arg1).setId(arg2);
                case 2:
                    ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParamsAsync();
                    return;
            }
        }
    }

    /** getLeveledRadius(I)I */
    public static int getLeveledRadius(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).radius;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = 0x3f28f5c3;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(arg1));
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).radius;
                case 3:
                    return arg1;
            }
        }
    }

    /** getRadius()I */
    public static int getRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).radius;
        return i0;
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onFinishInflate();
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParams();
        return;
    }

    /** onViewRemoved(Landroid/view/View;)V */
    public static void onViewRemoved(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onViewRemoved(arg1);
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParamsAsync();
        return;
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).background;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(oA1);
        return;
    }

    /** setRadius(I)V */
    public static void setRadius(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).radius = arg1;
        ((api.com.google.android.material.timepicker.RadialViewGroup) self).updateLayoutParams();
        return;
    }

    /** updateLayoutParams()V */
    public static void updateLayoutParams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$clone(self);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i2 >= i3) { block = 11; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.android.view.View) o3).getId();
                    i5 = api.com.google.android.material.R$id.circle_center;
                    if (i4 == i5) { block = 10; continue; }
                case 3:
                    i4 = api.com.google.android.material.timepicker.RadialViewGroup.shouldSkipView(o3);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    i4 = api.com.google.android.material.R$id.material_clock_level;
                    o4 = ((api.android.view.View) o3).getTag(i4);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    i4 = 1;
                    o4 = api.java.lang.Integer.valueOf(i4);
                case 7:
                    i5 = ((api.java.util.Map) o1).containsKey(o4);
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o1).put(o4, o5);
                case 9:
                    o4 = ((api.java.util.Map) o1).get(o4);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    ((api.java.util.List) o4).add(o3);
                case 10:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = ((api.com.google.android.material.timepicker.RadialViewGroup) self).getLeveledRadius(i2);
                    ((api.com.google.android.material.timepicker.RadialViewGroup) self).addConstraints(o3, o0, i2);
                    block = 12; continue;
                case 14:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).applyTo(self);
                    return;
            }
        }
    }
}
