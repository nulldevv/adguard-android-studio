package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.Barrier */
public final class Barrier {
    public static final int BOTTOM = 3;
    public static final int END = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int START = 5;
    public static final int TOP = 2;
    /** Landroidx/constraintlayout/core/widgets/Barrier; */
    public Object mBarrier;
    public int mIndicatedType;
    public int mResolvedType;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1);
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2);
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2, arg3);
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        return;
    }

    /** updateType(Landroidx/constraintlayout/core/widgets/ConstraintWidget;IZ)V */
    public static void updateType(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.Barrier) self).mResolvedType = arg2;
                    arg2 = 0;
                    oA2 = null;
                    i0 = 6;
                    i1 = 1;
                    i2 = 5;
                    if (arg3 == 0) { block = 5; continue; }
                case 1:
                    arg3 = ((api.androidx.constraintlayout.widget.Barrier) self).mIndicatedType;
                    if (arg3 != i2) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.widget.Barrier) self).mResolvedType = i1;
                    block = 9; continue;
                case 3:
                    if (arg3 != i0) { block = 9; continue; }
                case 4:
                    ((api.androidx.constraintlayout.widget.Barrier) self).mResolvedType = arg2;
                    block = 9; continue;
                case 5:
                    arg3 = ((api.androidx.constraintlayout.widget.Barrier) self).mIndicatedType;
                    if (arg3 != i2) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.widget.Barrier) self).mResolvedType = arg2;
                    block = 9; continue;
                case 7:
                    if (arg3 != i0) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.widget.Barrier) self).mResolvedType = i1;
                case 9:
                    arg2 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    arg2 = ((api.androidx.constraintlayout.widget.Barrier) self).mResolvedType;
                    ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).setBarrierType(arg2);
                case 11:
                    return;
            }
        }
    }

    /** allowsGoneWidget()Z */
    public static int allowsGoneWidget(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getAllowsGoneWidget();
        return i0;
    }

    /** getAllowsGoneWidget()Z */
    public static int getAllowsGoneWidget(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getAllowsGoneWidget();
        return i0;
    }

    /** getMargin()I */
    public static int getMargin(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getMargin();
        return i0;
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.Barrier) self).mIndicatedType;
        return i0;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$init(arg1);
                    o0 = api.androidx.constraintlayout.core.widgets.Barrier.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o0).$init();
                    ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier = o0;
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 10; continue; }
                case 3:
                    i3 = ((api.android.content.res.TypedArray) arg1).getIndex(i2);
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_barrierDirection;
                    if (i3 != i4) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.widget.Barrier) self).setType(i3);
                    block = 9; continue;
                case 5:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets;
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    o4 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
                    i5 = 1;
                    i3 = ((api.android.content.res.TypedArray) arg1).getBoolean(i3, i5);
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o4).setAllowsGoneWidget(i3);
                    block = 9; continue;
                case 7:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_barrierMargin;
                    if (i3 != i4) { block = 9; continue; }
                case 8:
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i3, i1);
                    o4 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
                    ((api.androidx.constraintlayout.core.widgets.Barrier) o4).setMargin(i3);
                case 9:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 10:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 11:
                    arg1 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mHelperWidget = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).validateParams();
                    return;
            }
        }
    }

    /** loadParameters(Landroidx/constraintlayout/widget/ConstraintSet$Constraint;Landroidx/constraintlayout/core/widgets/HelperWidget;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;Landroid/util/SparseArray;)V */
    public static void loadParameters(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$loadParameters(arg1, arg2, arg3, arg4);
                    iA3 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getParent();
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg2).isRtl();
                    arg4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    iA4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg4).mBarrierDirection;
                    ((api.androidx.constraintlayout.widget.Barrier) self).updateType(arg3, iA4, iA2);
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    iA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg2).mBarrierAllowsGoneWidgets;
                    ((api.androidx.constraintlayout.core.widgets.Barrier) arg3).setAllowsGoneWidget(iA2);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) arg1).layout;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Layout) arg1).mBarrierMargin;
                    ((api.androidx.constraintlayout.core.widgets.Barrier) arg3).setMargin(iA1);
                case 2:
                    return;
            }
        }
    }

    /** resolveRtl(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Z)V */
    public static void resolveRtl(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.Barrier) self).mIndicatedType;
        ((api.androidx.constraintlayout.widget.Barrier) self).updateType(arg1, i0, arg2);
        return;
    }

    /** setAllowsGoneWidget(Z)V */
    public static void setAllowsGoneWidget(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
        ((api.androidx.constraintlayout.core.widgets.Barrier) o0).setAllowsGoneWidget(arg1);
        return;
    }

    /** setDpMargin(I)V */
    public static void setDpMargin(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).getResources();
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        i0 = 0x3f000000;
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i0));
        arg1 = (int) Float.intBitsToFloat(arg1);
        o0 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
        ((api.androidx.constraintlayout.core.widgets.Barrier) o0).setMargin(arg1);
        return;
    }

    /** setMargin(I)V */
    public static void setMargin(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.Barrier) self).mBarrier;
        ((api.androidx.constraintlayout.core.widgets.Barrier) o0).setMargin(arg1);
        return;
    }

    /** setType(I)V */
    public static void setType(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.Barrier) self).mIndicatedType = arg1;
        return;
    }
}
