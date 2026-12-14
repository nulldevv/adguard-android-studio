package lowered.androidx.constraintlayout.helper.widget;

/** androidx.constraintlayout.helper.widget.Flow */
public final class Flow {
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    public static final String TAG = "Flow";
    public static final int VERTICAL = 1;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static int WRAP_NONE;
    /** Landroidx/constraintlayout/core/widgets/Flow; */
    public Object mFlow;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.VirtualLayout) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.widget.VirtualLayout) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.constraintlayout.widget.VirtualLayout) self).$init(arg1, arg2, arg3);
        return;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.VirtualLayout) self).$parent$init(arg1);
                    o0 = api.androidx.constraintlayout.core.widgets.Flow.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Flow) o0).$init();
                    ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow = o0;
                    if (arg1 == null) { block = 57; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 56; continue; }
                case 3:
                    i3 = ((api.android.content.res.TypedArray) arg1).getIndex(i2);
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_orientation;
                    if (i3 != i4) { block = 5; continue; }
                case 4:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setOrientation(i3);
                    block = 55; continue;
                case 5:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_padding;
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPadding(i3);
                    block = 55; continue;
                case 7:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_paddingStart;
                    if (i3 != i4) { block = 9; continue; }
                case 8:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPaddingStart(i3);
                    block = 55; continue;
                case 9:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_paddingEnd;
                    if (i3 != i4) { block = 11; continue; }
                case 10:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPaddingEnd(i3);
                    block = 55; continue;
                case 11:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_paddingLeft;
                    if (i3 != i4) { block = 13; continue; }
                case 12:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPaddingLeft(i3);
                    block = 55; continue;
                case 13:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_paddingTop;
                    if (i3 != i4) { block = 15; continue; }
                case 14:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPaddingTop(i3);
                    block = 55; continue;
                case 15:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_paddingRight;
                    if (i3 != i4) { block = 17; continue; }
                case 16:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPaddingRight(i3);
                    block = 55; continue;
                case 17:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_paddingBottom;
                    if (i3 != i4) { block = 19; continue; }
                case 18:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o4).setPaddingBottom(i3);
                    block = 55; continue;
                case 19:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_wrapMode;
                    if (i3 != i4) { block = 21; continue; }
                case 20:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setWrapMode(i3);
                    block = 55; continue;
                case 21:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_horizontalStyle;
                    if (i3 != i4) { block = 23; continue; }
                case 22:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setHorizontalStyle(i3);
                    block = 55; continue;
                case 23:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_verticalStyle;
                    if (i3 != i4) { block = 25; continue; }
                case 24:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setVerticalStyle(i3);
                    block = 55; continue;
                case 25:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle;
                    if (i3 != i4) { block = 27; continue; }
                case 26:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setFirstHorizontalStyle(i3);
                    block = 55; continue;
                case 27:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle;
                    if (i3 != i4) { block = 29; continue; }
                case 28:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setLastHorizontalStyle(i3);
                    block = 55; continue;
                case 29:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_firstVerticalStyle;
                    if (i3 != i4) { block = 31; continue; }
                case 30:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setFirstVerticalStyle(i3);
                    block = 55; continue;
                case 31:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_lastVerticalStyle;
                    if (i3 != i4) { block = 33; continue; }
                case 32:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setLastVerticalStyle(i3);
                    block = 55; continue;
                case 33:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_horizontalBias;
                    i5 = 0x3f000000;
                    if (i3 != i4) { block = 35; continue; }
                case 34:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setHorizontalBias(Float.intBitsToFloat(i3));
                    block = 55; continue;
                case 35:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_firstHorizontalBias;
                    if (i3 != i4) { block = 37; continue; }
                case 36:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setFirstHorizontalBias(Float.intBitsToFloat(i3));
                    block = 55; continue;
                case 37:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_lastHorizontalBias;
                    if (i3 != i4) { block = 39; continue; }
                case 38:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setLastHorizontalBias(Float.intBitsToFloat(i3));
                    block = 55; continue;
                case 39:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_firstVerticalBias;
                    if (i3 != i4) { block = 41; continue; }
                case 40:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setFirstVerticalBias(Float.intBitsToFloat(i3));
                    block = 55; continue;
                case 41:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_lastVerticalBias;
                    if (i3 != i4) { block = 43; continue; }
                case 42:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setLastVerticalBias(Float.intBitsToFloat(i3));
                    block = 55; continue;
                case 43:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_verticalBias;
                    if (i3 != i4) { block = 45; continue; }
                case 44:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i5)));
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setVerticalBias(Float.intBitsToFloat(i3));
                    block = 55; continue;
                case 45:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_horizontalAlign;
                    i5 = 2;
                    if (i3 != i4) { block = 47; continue; }
                case 46:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i5);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setHorizontalAlign(i3);
                    block = 55; continue;
                case 47:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_verticalAlign;
                    if (i3 != i4) { block = 49; continue; }
                case 48:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i5);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setVerticalAlign(i3);
                    block = 55; continue;
                case 49:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_horizontalGap;
                    if (i3 != i4) { block = 51; continue; }
                case 50:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setHorizontalGap(i3);
                    block = 55; continue;
                case 51:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_verticalGap;
                    if (i3 != i4) { block = 53; continue; }
                case 52:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setVerticalGap(i3);
                    block = 55; continue;
                case 53:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_flow_maxElementsWrap;
                    if (i3 != i4) { block = 55; continue; }
                case 54:
                    o4 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    i5 = -1;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i5);
                    ((api.androidx.constraintlayout.core.widgets.Flow) o4).setMaxElementsWrap(i3);
                case 55:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 56:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 57:
                    arg1 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).validateParams();
                    return;
            }
        }
    }

    /** loadParameters(Landroidx/constraintlayout/widget/ConstraintSet$Constraint;Landroidx/constraintlayout/core/widgets/HelperWidget;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;Landroid/util/SparseArray;)V */
    public static void loadParameters(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$loadParameters(arg1, arg2, arg3, arg4);
                    iA1 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.Flow ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.constraintlayout.core.widgets.Flow.class);
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg3).orientation;
                    iA3 = -1;
                    if (iA1 == iA3) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.Flow) arg2).setOrientation(iA1);
                case 3:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.helper.widget.Flow) self).onMeasure(o0, arg1, arg2);
        return;
    }

    /** onMeasure(Landroidx/constraintlayout/core/widgets/VirtualLayout;II)V */
    public static void onMeasure$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i1 = api.android.view.View$MeasureSpec.getMode(arg3);
                    arg3 = api.android.view.View$MeasureSpec.getSize(arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).measure(i0, arg2, i1, arg3);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).getMeasuredWidth();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).getMeasuredHeight();
                    ((api.android.view.View) self).setMeasuredDimension(arg2, iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) self).setMeasuredDimension(iA1, iA1);
                case 3:
                    return;
            }
        }
    }

    /** resolveRtl(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Z)V */
    public static void resolveRtl(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) arg1).applyRtl(arg2);
        return;
    }

    /** setFirstHorizontalBias(F)V */
    public static void setFirstHorizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setFirstHorizontalBias(Float.intBitsToFloat(bits1));
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setFirstHorizontalStyle(I)V */
    public static void setFirstHorizontalStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setFirstHorizontalStyle(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setFirstVerticalBias(F)V */
    public static void setFirstVerticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setFirstVerticalBias(Float.intBitsToFloat(bits1));
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setFirstVerticalStyle(I)V */
    public static void setFirstVerticalStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setFirstVerticalStyle(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setHorizontalAlign(I)V */
    public static void setHorizontalAlign(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setHorizontalAlign(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setHorizontalBias(F)V */
    public static void setHorizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setHorizontalBias(Float.intBitsToFloat(bits1));
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setHorizontalGap(I)V */
    public static void setHorizontalGap(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setHorizontalGap(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setHorizontalStyle(I)V */
    public static void setHorizontalStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setHorizontalStyle(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setMaxElementsWrap(I)V */
    public static void setMaxElementsWrap(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setMaxElementsWrap(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setOrientation(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setPadding(I)V */
    public static void setPadding(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o0).setPadding(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setPaddingBottom(I)V */
    public static void setPaddingBottom(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o0).setPaddingBottom(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setPaddingLeft(I)V */
    public static void setPaddingLeft(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o0).setPaddingLeft(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setPaddingRight(I)V */
    public static void setPaddingRight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o0).setPaddingRight(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setPaddingTop(I)V */
    public static void setPaddingTop(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o0).setPaddingTop(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setVerticalAlign(I)V */
    public static void setVerticalAlign(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setVerticalAlign(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setVerticalBias(F)V */
    public static void setVerticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setVerticalBias(Float.intBitsToFloat(bits1));
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setVerticalGap(I)V */
    public static void setVerticalGap(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setVerticalGap(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setVerticalStyle(I)V */
    public static void setVerticalStyle(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setVerticalStyle(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setWrapMode(I)V */
    public static void setWrapMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.helper.widget.Flow) self).mFlow;
        ((api.androidx.constraintlayout.core.widgets.Flow) o0).setWrapMode(arg1);
        ((api.android.view.View) self).requestLayout();
        return;
    }
}
