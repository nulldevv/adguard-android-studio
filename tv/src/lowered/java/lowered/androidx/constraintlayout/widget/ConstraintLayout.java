package lowered.androidx.constraintlayout.widget;

/** ConstraintLayout.java (androidx.constraintlayout.widget.ConstraintLayout) */
public final class ConstraintLayout {
    public static final boolean DEBUG = false;
    public static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    public static final boolean MEASURE = false;
    public static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    public static final String TAG = "ConstraintLayout";
    public static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.0";
    /** Landroidx/constraintlayout/widget/SharedValues; */
    public static Object sSharedValues;
    /** Landroid/util/SparseArray; */
    public Object mChildrenByIds;
    /** Ljava/util/ArrayList; */
    public Object mConstraintHelpers;
    /** Landroidx/constraintlayout/widget/ConstraintLayoutStates; */
    public Object mConstraintLayoutSpec;
    /** Landroidx/constraintlayout/widget/ConstraintSet; */
    public Object mConstraintSet;
    public int mConstraintSetId;
    /** Landroidx/constraintlayout/widget/ConstraintsChangedListener; */
    public Object mConstraintsChangedListener;
    /** Ljava/util/HashMap; */
    public Object mDesignIds;
    public boolean mDirtyHierarchy;
    public int mLastMeasureHeight;
    public int mLastMeasureHeightMode;
    public int mLastMeasureHeightSize;
    public int mLastMeasureWidth;
    public int mLastMeasureWidthMode;
    public int mLastMeasureWidthSize;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public Object mLayoutWidget;
    public int mMaxHeight;
    public int mMaxWidth;
    /** Landroidx/constraintlayout/widget/ConstraintLayout$Measurer; */
    public Object mMeasurer;
    /** Landroidx/constraintlayout/core/Metrics; */
    public Object mMetrics;
    public int mMinHeight;
    public int mMinWidth;
    public int mOnMeasureHeightMeasureSpec;
    public int mOnMeasureWidthMeasureSpec;
    public int mOptimizationLevel;
    /** Landroid/util/SparseArray; */
    public Object mTempMapIdToWidget;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1);
        arg1 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        i0 = 4;
        ((api.java.util.ArrayList) arg1).$init(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers = arg1;
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight = iA1;
        i0 = 0x7fffffff;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight = i0;
        i0 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i0;
        i0 = 257;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
        i1 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId = i1;
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds = o2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidth = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeight = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthSize = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightSize = i1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthMode = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightMode = iA1;
        o1 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget = o1;
        o1 = api.androidx.constraintlayout.widget.ConstraintLayout$Measurer.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o1).$init(self, self);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer = o1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureWidthMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureHeightMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).init(o0, iA1, iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2);
        arg1 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        i0 = 4;
        ((api.java.util.ArrayList) arg1).$init(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers = arg1;
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight = iA1;
        i0 = 0x7fffffff;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight = i0;
        i0 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i0;
        i0 = 257;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId = i0;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds = o1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthMode = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightMode = iA1;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget = o0;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$Measurer.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).$init(self, self);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureWidthMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureHeightMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).init(arg2, iA1, iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        arg1 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        i0 = 4;
        ((api.java.util.ArrayList) arg1).$init(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers = arg1;
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight = iA1;
        i0 = 0x7fffffff;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight = i0;
        i0 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i0;
        i0 = 257;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId = i0;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds = o1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthMode = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightMode = iA1;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget = o0;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$Measurer.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).$init(self, self);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureWidthMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureHeightMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).init(arg2, arg3, iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3, arg4);
        arg1 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        i0 = 4;
        ((api.java.util.ArrayList) arg1).$init(i0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers = arg1;
        arg1 = api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.$allocate();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight = iA1;
        i0 = 0x7fffffff;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight = i0;
        i0 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i0;
        i0 = 257;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId = i0;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds = o1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthMode = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightMode = iA1;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget = o0;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$Measurer.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).$init(self, self);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer = o0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureWidthMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureHeightMeasureSpec = iA1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).init(arg2, arg3, arg4);
        return;
    }

    /** access$000(Landroidx/constraintlayout/widget/ConstraintLayout;)I */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mOptimizationLevel;
        return iA0;
    }

    /** access$100(Landroidx/constraintlayout/widget/ConstraintLayout;)Ljava/util/ArrayList; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mConstraintHelpers;
        return arg1;
    }

    /** getPaddingWidth()I */
    public static int getPaddingWidth(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                    i1 = 0;
                    o1 = null;
                    i0 = api.java.lang.Math.max(i1, i0);
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i2 = api.java.lang.Math.max(i1, i2);
                    i0 = i0 + i2;
                    i2 = ((api.android.view.View) self).getPaddingStart();
                    i2 = api.java.lang.Math.max(i1, i2);
                    i3 = ((api.android.view.View) self).getPaddingEnd();
                    i1 = api.java.lang.Math.max(i1, i3);
                    i2 = i2 + i1;
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                case 2:
                    return i0;
            }
        }
    }

    /** getSharedValues()Landroidx/constraintlayout/widget/SharedValues; */
    public static Object getSharedValues() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintLayout.sSharedValues;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.widget.SharedValues.$allocate();
                    ((api.androidx.constraintlayout.widget.SharedValues) o0).$init();
                    api.androidx.constraintlayout.widget.ConstraintLayout.sSharedValues = o0;
                case 2:
                    o0 = api.androidx.constraintlayout.widget.ConstraintLayout.sSharedValues;
                    return o0;
            }
        }
    }

    /** getTargetWidget(I)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getTargetWidget(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    return oA1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
                    o0 = ((api.android.util.SparseArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 != null) { block = 7; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).findViewById(arg1);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    if (o0 == self) { block = 7; continue; }
                case 5:
                    oA1 = ((api.android.view.View) o0).getParent();
                    if (oA1 != self) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).onViewAdded(o0);
                case 7:
                    if (o0 != self) { block = 9; continue; }
                case 8:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    return oA1;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    arg1 = 0;
                    oA1 = null;
                    block = 12; continue;
                case 11:
                    oA1 = ((api.android.view.View) o0).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) oA1).widget;
                case 12:
                    return oA1;
            }
        }
    }

    /** init(Landroid/util/AttributeSet;II)V */
    public static void init(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setCompanionWidget(self);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).setMeasurer(o1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
                    i1 = ((api.android.view.View) self).getId();
                    ((api.android.util.SparseArray) o0).put(i1, self);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o0;
                    if (arg1 == null) { block = 26; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o1).obtainStyledAttributes(arg1, o2, arg2, arg3);
                    arg2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    arg3 = 0;
                    oA3 = null;
                    i1 = arg3;
                case 2:
                    if (i1 >= arg2) { block = 25; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_minWidth;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth;
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth = i2;
                    block = 24; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_minHeight;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight;
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight = i2;
                    block = 24; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_maxWidth;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth;
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth = i2;
                    block = 24; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_maxHeight;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight;
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelOffset(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight = i2;
                    block = 24; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_layout_optimizationLevel;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel = i2;
                    block = 24; continue;
                case 13:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_layoutDescription;
                    if (i2 != i3) { block = 18; continue; }
                case 14:
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i2, arg3);
                    if (i2 == 0) { block = 24; continue; }
                case 15:
                    try {
                        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).parseLayoutDescription(i2);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 24; continue;
                case 17:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
                    block = 24; continue;
                case 18:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_constraintSet;
                    if (i2 != i3) { block = 24; continue; }
                case 19:
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i2, arg3);
                case 20:
                    try {
                        o3 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                        ((api.androidx.constraintlayout.widget.ConstraintSet) o3).$init();
                        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o3;
                        o4 = ((api.android.view.View) self).getContext();
                        ((api.androidx.constraintlayout.widget.ConstraintSet) o3).load(o4, i2);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 23; continue;
                case 22:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o0;
                case 23:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId = i2;
                case 24:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 25:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 26:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).setOptimizationLevel(arg2);
                    return;
            }
        }
    }

    /** markHierarchyDirty()V */
    public static void markHierarchyDirty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i0;
        i0 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidth = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeight = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthSize = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightSize = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidthMode = i0;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeightMode = i0;
        return;
    }

    /** setChildrenConstraints()V */
    public static void setChildrenConstraints(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = ((api.android.view.View) self).isInEditMode();
                    i7 = ((api.android.view.ViewGroup) self).getChildCount();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= i7) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getViewWidget(o2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).reset();
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    i1 = -1;
                    if (i6 == 0) { block = 14; continue; }
                case 7:
                    i2 = i0;
                case 8:
                    if (i2 >= i7) { block = 14; continue; }
                case 9:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                case 10:
                    try {
                        o4 = ((api.android.view.View) self).getResources();
                        i5 = ((api.android.view.View) o3).getId();
                        o4 = ((api.android.content.res.Resources) o4).getResourceName(i5);
                        i5 = ((api.android.view.View) o3).getId();
                        o5 = api.java.lang.Integer.valueOf(i5);
                        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).setDesignInformation(i0, o4, o5);
                        i5 = 47;
                        i5 = ((api.java.lang.String) o4).indexOf(i5);
                        if (i5 == i1) { block = 12; continue; }
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        i5 = i5 + 1;
                        o4 = ((api.java.lang.String) o4).substring(i5);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        i3 = ((api.android.view.View) o3).getId();
                        o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getTargetWidget(i3);
                        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setDebugName(o4);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 14:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId;
                    if (i2 == i1) { block = 21; continue; }
                case 15:
                    i1 = i0;
                case 16:
                    if (i1 >= i7) { block = 21; continue; }
                case 17:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getId();
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSetId;
                    if (i3 != i4) { block = 20; continue; }
                case 18:
                    i3 = (o2 instanceof api.androidx.constraintlayout.widget.Constraints ? 1 : 0);
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.Constraints.class);
                    o2 = ((api.androidx.constraintlayout.widget.Constraints) o2).getConstraintSet();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = o2;
                case 20:
                    i1 = i1 + 1;
                    block = 16; continue;
                case 21:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet;
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    i2 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o1).applyToInternal(self, i2);
                case 23:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).removeAllChildren();
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= 0) { block = 27; continue; }
                case 24:
                    i2 = i0;
                case 25:
                    if (i2 >= i1) { block = 27; continue; }
                case 26:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o3).updatePreLayout(self);
                    i2 = i2 + 1;
                    block = 25; continue;
                case 27:
                    i1 = i0;
                case 28:
                    if (i1 >= i7) { block = 32; continue; }
                case 29:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = (o2 instanceof api.androidx.constraintlayout.widget.Placeholder ? 1 : 0);
                    if (i3 == 0) { block = 31; continue; }
                case 30:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.widget.Placeholder.class);
                    ((api.androidx.constraintlayout.widget.Placeholder) o2).updatePreLayout(self);
                case 31:
                    i1 = i1 + 1;
                    block = 28; continue;
                case 32:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget;
                    ((api.android.util.SparseArray) o1).clear();
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget;
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    ((api.android.util.SparseArray) o1).put(i0, o2);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget;
                    i2 = ((api.android.view.View) self).getId();
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    ((api.android.util.SparseArray) o1).put(i2, o3);
                    i1 = i0;
                case 33:
                    if (i1 >= i7) { block = 35; continue; }
                case 34:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getViewWidget(o2);
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget;
                    i2 = ((api.android.view.View) o2).getId();
                    ((api.android.util.SparseArray) o4).put(i2, o3);
                    i1 = i1 + 1;
                    block = 33; continue;
                case 35:
                    i8 = i0;
                case 36:
                    if (i8 >= i7) { block = 41; continue; }
                case 37:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i8);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getViewWidget(o2);
                    if (o3 != null) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    o0 = ((api.android.view.View) o2).getLayoutParams();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o0).add(o3);
                    o5 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mTempMapIdToWidget;
                    o0 = self;
                    i1 = i6;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).applyConstraintsFromLayoutParams(i1, o2, o3, o4, o5);
                case 40:
                    i8 = i8 + 1;
                    block = 36; continue;
                case 41:
                    return;
            }
        }
    }

    /** setWidgetBaseline(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;Landroid/util/SparseArray;ILandroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;)V */
    public static void setWidgetBaseline(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
                    o0 = ((api.android.util.SparseArray) o0).get(arg4);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    arg3 = ((api.android.util.SparseArray) arg3).get(arg4);
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (arg3 == null) { block = 6; continue; }
                case 1:
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    oA4 = ((api.android.view.View) o0).getLayoutParams();
                    arg4 = (oA4 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (arg4 == 0) { block = 6; continue; }
                case 3:
                    arg4 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).needsBaseline = arg4;
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    if (arg5 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).needsBaseline = arg4;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setHasBaseline(arg4);
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(o1);
                    arg3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getAnchor(arg5);
                    iA5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).baselineMargin;
                    iA2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg2).goneBaselineMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).connect(arg3, iA5, iA2, arg4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHasBaseline(arg4);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).reset();
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).reset();
                case 6:
                    return;
            }
        }
    }

    /** updateHierarchy()Z */
    public static int updateHierarchy(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i3 = ((api.android.view.View) o3).isLayoutRequested();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).setChildrenConstraints();
                case 7:
                    return i1;
            }
        }
    }

    /** applyConstraintsFromLayoutParams(ZLandroid/view/View;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;Landroid/util/SparseArray;)V */
    public static void applyConstraintsFromLayoutParams(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg4).validate();
                    i9 = 0;
                    o9 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).helped = i9;
                    i1 = ((api.android.view.View) arg2).getVisibility();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVisibility(i1);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).isInPlaceholder;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setInPlaceholder(i1);
                    i1 = 8;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVisibility(i1);
                case 2:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setCompanionWidget(o0);
                    i1 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintHelper ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    o10 = self;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o10).mLayoutWidget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).isRtl();
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o0).resolveRtl(o6, i1);
                    block = 5; continue;
                case 4:
                    o10 = self;
                case 5:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).isGuideline;
                    i11 = -1;
                    if (i0 == 0) { block = 12; continue; }
                case 6:
                    o0 = o6;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedGuideBegin;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedGuideEnd;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedGuidePercent);
                    i4 = -1082130432;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o0).setGuidePercent(Float.intBitsToFloat(i3));
                    block = 72; continue;
                case 8:
                    if (i1 == i11) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o0).setGuideBegin(i1);
                    block = 72; continue;
                case 10:
                    if (i2 == i11) { block = 72; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o0).setGuideEnd(i2);
                    block = 72; continue;
                case 12:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedLeftToLeft;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedLeftToRight;
                    i12 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedRightToLeft;
                    i13 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedRightToRight;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolveGoneLeftMargin;
                    i14 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolveGoneRightMargin;
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).resolvedHorizontalBias);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).circleConstraint;
                    if (i2 == i11) { block = 15; continue; }
                case 13:
                    o0 = ((api.android.util.SparseArray) o8).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o0 == null) { block = 49; continue; }
                case 14:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).circleAngle);
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).circleRadius;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).connectCircularConstraint(o0, Float.intBitsToFloat(i1), i2);
                    block = 49; continue;
                case 15:
                    if (i0 == i11) { block = 18; continue; }
                case 16:
                    o0 = ((api.android.util.SparseArray) o8).get(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 21; continue; }
                case 17:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).leftMargin;
                    o0 = arg3;
                    o1 = o3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                    block = 21; continue;
                case 18:
                    if (i1 == i11) { block = 21; continue; }
                case 19:
                    o0 = ((api.android.util.SparseArray) o8).get(i1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).leftMargin;
                    o0 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                case 21:
                    if (i12 == i11) { block = 24; continue; }
                case 22:
                    o0 = ((api.android.util.SparseArray) o8).get(i12);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 27; continue; }
                case 23:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).rightMargin;
                    o0 = arg3;
                    i5 = i14;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                    block = 27; continue;
                case 24:
                    if (i13 == i11) { block = 27; continue; }
                case 25:
                    o0 = ((api.android.util.SparseArray) o8).get(i13);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 27; continue; }
                case 26:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).rightMargin;
                    o0 = arg3;
                    o1 = o3;
                    i5 = i14;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                case 27:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).topToTop;
                    if (i0 == i11) { block = 30; continue; }
                case 28:
                    o0 = ((api.android.util.SparseArray) o8).get(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 33; continue; }
                case 29:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).goneTopMargin;
                    o0 = arg3;
                    o1 = o3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                    block = 33; continue;
                case 30:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).topToBottom;
                    if (i0 == i11) { block = 33; continue; }
                case 31:
                    o0 = ((api.android.util.SparseArray) o8).get(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 33; continue; }
                case 32:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).goneTopMargin;
                    o0 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                case 33:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).bottomToTop;
                    if (i0 == i11) { block = 36; continue; }
                case 34:
                    o0 = ((api.android.util.SparseArray) o8).get(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 39; continue; }
                case 35:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).goneBottomMargin;
                    o0 = arg3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                    block = 39; continue;
                case 36:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).bottomToBottom;
                    if (i0 == i11) { block = 39; continue; }
                case 37:
                    o0 = ((api.android.util.SparseArray) o8).get(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    if (o2 == null) { block = 39; continue; }
                case 38:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).goneBottomMargin;
                    o0 = arg3;
                    o1 = o3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                case 39:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).baselineToBaseline;
                    if (i4 == i11) { block = 41; continue; }
                case 40:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    o0 = self;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).setWidgetBaseline(o1, o2, o3, i4, o5);
                    block = 45; continue;
                case 41:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).baselineToTop;
                    if (i4 == i11) { block = 43; continue; }
                case 42:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o0 = self;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).setWidgetBaseline(o1, o2, o3, i4, o5);
                    block = 45; continue;
                case 43:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).baselineToBottom;
                    if (i4 == i11) { block = 45; continue; }
                case 44:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o0 = self;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = arg5;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).setWidgetBaseline(o1, o2, o3, i4, o5);
                case 45:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i0));
                    if (i1 < 0) { block = 47; continue; }
                case 46:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalBiasPercent(Float.intBitsToFloat(i15));
                case 47:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).verticalBias);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 49; continue; }
                case 48:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalBiasPercent(Float.intBitsToFloat(i1));
                case 49:
                    if (arg1 == 0) { block = 53; continue; }
                case 50:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).editorAbsoluteX;
                    if (i0 != i11) { block = 52; continue; }
                case 51:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).editorAbsoluteY;
                    if (i1 == i11) { block = 53; continue; }
                case 52:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).editorAbsoluteY;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setOrigin(i0, i1);
                case 53:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).horizontalDimensionFixed;
                    i1 = -2;
                    if (i0 != 0) { block = 60; continue; }
                case 54:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).width;
                    if (i0 != i11) { block = 59; continue; }
                case 55:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).constrainedWidth;
                    if (i0 == 0) { block = 57; continue; }
                case 56:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalDimensionBehaviour(o0);
                    block = 58; continue;
                case 57:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalDimensionBehaviour(o0);
                case 58:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getAnchor(o0);
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).leftMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mMargin = i2;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getAnchor(o0);
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).rightMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mMargin = i2;
                    block = 62; continue;
                case 59:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalDimensionBehaviour(o0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setWidth(i9);
                    block = 62; continue;
                case 60:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalDimensionBehaviour(o0);
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).width;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setWidth(i0);
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).width;
                    if (i0 != i1) { block = 62; continue; }
                case 61:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalDimensionBehaviour(o0);
                case 62:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).verticalDimensionFixed;
                    if (i0 != 0) { block = 69; continue; }
                case 63:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).height;
                    if (i0 != i11) { block = 68; continue; }
                case 64:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).constrainedHeight;
                    if (i0 == 0) { block = 66; continue; }
                case 65:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalDimensionBehaviour(o0);
                    block = 67; continue;
                case 66:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalDimensionBehaviour(o0);
                case 67:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getAnchor(o0);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).topMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mMargin = i1;
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getAnchor(o0);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).bottomMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mMargin = i1;
                    block = 71; continue;
                case 68:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalDimensionBehaviour(o0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHeight(i9);
                    block = 71; continue;
                case 69:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalDimensionBehaviour(o0);
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).height;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHeight(i0);
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o7).height;
                    if (i0 != i1) { block = 71; continue; }
                case 70:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalDimensionBehaviour(o0);
                case 71:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).dimensionRatio;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setDimensionRatio(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).horizontalWeight);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalWeight(Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).verticalWeight);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalWeight(Float.intBitsToFloat(i0));
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).horizontalChainStyle;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalChainStyle(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).verticalChainStyle;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalChainStyle(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).wrapBehaviorInParent;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setWrapBehaviorInParent(i0);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintDefaultWidth;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintMinWidth;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintMaxWidth;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintPercentWidth);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setHorizontalMatchStyle(i0, i1, i2, Float.intBitsToFloat(i3));
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintDefaultHeight;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintMinHeight;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintMaxHeight;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o7).matchConstraintPercentHeight);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setVerticalMatchStyle(i0, i1, i2, Float.intBitsToFloat(i3));
                case 72:
                    return;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).mConstraintHelpers;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    i3 = i2;
                case 3:
                    if (i3 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).mConstraintHelpers;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o4).updatePreDraw(o0);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    ((api.android.view.ViewGroup) self).$parent$dispatchDraw(arg1);
                    i1 = ((api.android.view.View) self).isInEditMode();
                    if (i1 == 0) { block = 15; continue; }
                case 6:
                    i1 = ((api.android.view.View) self).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i3 = ((api.android.view.View) self).getHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = ((api.android.view.ViewGroup) self).getChildCount();
                    i5 = i2;
                case 7:
                    if (i5 >= i4) { block = 15; continue; }
                case 8:
                    o6 = ((api.android.view.ViewGroup) o0).getChildAt(i5);
                    i7 = ((api.android.view.View) o6).getVisibility();
                    i8 = 8;
                    if (i7 != i8) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o6 = ((api.android.view.View) o6).getTag();
                    if (o6 == null) { block = 14; continue; }
                case 11:
                    i7 = (o6 instanceof api.java.lang.String ? 1 : 0);
                    if (i7 == 0) { block = 14; continue; }
                case 12:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = ",";
                    o6 = ((api.java.lang.String) o6).split(o7);
                    i7 = java.lang.reflect.Array.getLength(o6);
                    i8 = 4;
                    if (i7 != i8) { block = 14; continue; }
                case 13:
                    o7 = ((Object[]) o6)[i2];
                    i7 = api.java.lang.Integer.parseInt(o7);
                    i8 = 1;
                    o8 = ((Object[]) o6)[i8];
                    i8 = api.java.lang.Integer.parseInt(o8);
                    i9 = 2;
                    o9 = ((Object[]) o6)[i9];
                    i9 = api.java.lang.Integer.parseInt(o9);
                    i10 = 3;
                    o6 = ((Object[]) o6)[i10];
                    i6 = api.java.lang.Integer.parseInt(o6);
                    i7 = Float.floatToRawIntBits((float) i7);
                    i10 = 0x44870000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i10));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i1));
                    i7 = (int) Float.intBitsToFloat(i7);
                    i8 = Float.floatToRawIntBits((float) i8);
                    i11 = 0x44f00000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i11));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i3));
                    i8 = (int) Float.intBitsToFloat(i8);
                    i9 = Float.floatToRawIntBits((float) i9);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i10));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i1));
                    i9 = (int) Float.intBitsToFloat(i9);
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i11));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i3));
                    i6 = (int) Float.intBitsToFloat(i6);
                    o15 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o15).$init();
                    i10 = -65536;
                    ((api.android.graphics.Paint) o15).setColor(i10);
                    i14 = Float.floatToRawIntBits((float) i7);
                    i13 = Float.floatToRawIntBits((float) i8);
                    i7 = i7 + i9;
                    i7 = Float.floatToRawIntBits((float) i7);
                    o10 = arg1;
                    i11 = i14;
                    i12 = i13;
                    i9 = i13;
                    i13 = i7;
                    i16 = i14;
                    i14 = i9;
                    o17 = o15;
                    ((api.android.graphics.Canvas) o10).drawLine(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15);
                    i8 = i8 + i6;
                    i6 = Float.floatToRawIntBits((float) i8);
                    i11 = i7;
                    i12 = i9;
                    i14 = i6;
                    ((api.android.graphics.Canvas) o10).drawLine(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15);
                    i12 = i6;
                    i13 = i16;
                    ((api.android.graphics.Canvas) o10).drawLine(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15);
                    i11 = i16;
                    i14 = i9;
                    ((api.android.graphics.Canvas) o10).drawLine(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15);
                    i8 = -16711936;
                    ((api.android.graphics.Paint) o15).setColor(i8);
                    i12 = i9;
                    i13 = i7;
                    i14 = i6;
                    o8 = o15;
                    ((api.android.graphics.Canvas) o10).drawLine(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15);
                    i12 = i6;
                    i14 = i9;
                    ((api.android.graphics.Canvas) o10).drawLine(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15);
                case 14:
                    i5 = i5 + 1;
                    block = 7; continue;
                case 15:
                    return;
            }
        }
    }

    /** fillMetrics(Landroidx/constraintlayout/core/Metrics;)V */
    public static void fillMetrics(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMetrics = arg1;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).fillMetrics(arg1);
        return;
    }

    /** forceLayout()V */
    public static void forceLayout(Object self) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).markHierarchyDirty();
        ((api.android.view.View) self).$parent$forceLayout();
        return;
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).$init(arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** getDesignInformation(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object getDesignInformation(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 5; continue; }
                case 1:
                    arg1 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds;
                    if (oA1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.java.util.HashMap) oA1).containsKey(arg2);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds;
                    oA1 = ((api.java.util.HashMap) oA1).get(arg2);
                    return oA1;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getMaxHeight()I */
    public static int getMaxHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight;
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth;
        return i0;
    }

    /** getMinHeight()I */
    public static int getMinHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight;
        return i0;
    }

    /** getMinWidth()I */
    public static int getMinWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth;
        return i0;
    }

    /** getOptimizationLevel()I */
    public static int getOptimizationLevel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).getOptimizationLevel();
        return i0;
    }

    /** getViewById(I)Landroid/view/View; */
    public static Object getViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
        oA1 = ((api.android.util.SparseArray) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
        return oA1;
    }

    /** getViewWidget(Landroid/view/View;)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getViewWidget(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    return arg1;
                case 2:
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
                    return arg1;
                case 5:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).generateLayoutParams$2(o0);
                    ((api.android.view.View) arg1).setLayoutParams(o0);
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
                    return arg1;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isRtl()Z */
    public static int isRtl(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.android.content.Context) o0).getApplicationInfo();
                    i0 = ((api.android.content.pm.ApplicationInfo) o0).flags;
                    i1 = 0x400000;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = 1;
                    if (i1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** loadLayoutDescription(I)V */
    public static void loadLayoutDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    try {
                        o1 = api.androidx.constraintlayout.widget.ConstraintLayoutStates.$allocate();
                        o2 = ((api.android.view.View) self).getContext();
                        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) o1).$init(o2, self, arg1);
                        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o1;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
                case 5:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) self).getChildCount();
                    arg2 = ((api.android.view.View) self).isInEditMode();
                    arg3 = 0;
                    oA3 = null;
                    arg4 = arg3;
                case 1:
                    if (arg4 >= arg1) { block = 14; continue; }
                case 2:
                    oA5 = ((api.android.view.ViewGroup) self).getChildAt(arg4);
                    o0 = ((api.android.view.View) oA5).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget;
                    i2 = ((api.android.view.View) oA5).getVisibility();
                    i3 = 8;
                    if (i2 != i3) { block = 8; continue; }
                case 3:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).isGuideline;
                    if (i2 != 0) { block = 8; continue; }
                case 4:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).isHelper;
                    if (i2 != 0) { block = 8; continue; }
                case 5:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).isVirtualGroup;
                    if (i2 != 0) { block = 8; continue; }
                case 6:
                    if (arg2 != 0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).isInPlaceholder;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getX();
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getY();
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getWidth();
                    i3 = i3 + i0;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHeight();
                    i1 = i1 + i2;
                    ((api.android.view.View) oA5).layout(i0, i2, i3, i1);
                    i4 = (oA5 instanceof api.androidx.constraintlayout.widget.Placeholder ? 1 : 0);
                    if (i4 == 0) { block = 13; continue; }
                case 11:
                    oA5 = bridge.Runtime.cast(oA5, api.androidx.constraintlayout.widget.Placeholder.class);
                    oA5 = ((api.androidx.constraintlayout.widget.Placeholder) oA5).getContent();
                    if (oA5 == null) { block = 13; continue; }
                case 12:
                    ((api.android.view.View) oA5).setVisibility(arg3);
                    ((api.android.view.View) oA5).layout(i0, i2, i3, i1);
                case 13:
                    arg4 = arg4 + 1;
                    block = 1; continue;
                case 14:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    if (arg1 <= 0) { block = 17; continue; }
                case 15:
                    if (arg3 >= arg1) { block = 17; continue; }
                case 16:
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
                    oA2 = ((api.java.util.ArrayList) oA2).get(arg3);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) oA2).updatePostLayout(self);
                    arg3 = arg3 + 1;
                    block = 15; continue;
                case 17:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureWidthMeasureSpec;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureHeightMeasureSpec;
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = i1;
                case 4:
                    if (i2 >= i0) { block = 8; continue; }
                case 5:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i3 = ((api.android.view.View) o3).isLayoutRequested();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i0;
                    block = 8; continue;
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureWidthMeasureSpec = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOnMeasureHeightMeasureSpec = arg2;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).isRtl();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).setRtl(i2);
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy;
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i1;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).updateHierarchy();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).updateHierarchy();
                case 11:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).resolveSystem(o0, i1, arg1, arg2);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHeight();
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).isWidthMeasuredTooSmall();
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).isHeightMeasuredTooSmall();
                    o1 = self;
                    i2 = arg1;
                    i3 = arg2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o1).resolveMeasuredDimension(i2, i3, i4, i5, i6, i7);
                    return;
            }
        }
    }

    /** onViewAdded(Landroid/view/View;)V */
    public static void onViewAdded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onViewAdded(arg1);
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getViewWidget(arg1);
                    i1 = (arg1 instanceof api.androidx.constraintlayout.widget.Guideline ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i0 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o1 = api.androidx.constraintlayout.core.widgets.Guideline.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o1).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget = o1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).isGuideline = i2;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).orientation;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o1).setOrientation(i0);
                case 3:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.widget.ConstraintHelper ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintHelper.class);
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) o0).validateParams();
                    o1 = ((api.android.view.View) arg1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o1).isHelper = i2;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
                    i1 = ((api.java.util.ArrayList) o1).contains(o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
                    ((api.java.util.ArrayList) o1).add(o0);
                case 6:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
                    i1 = ((api.android.view.View) arg1).getId();
                    ((api.android.util.SparseArray) o0).put(i1, arg1);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = i2;
                    return;
            }
        }
    }

    /** onViewRemoved(Landroid/view/View;)V */
    public static void onViewRemoved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        ((api.android.view.ViewGroup) self).$parent$onViewRemoved(arg1);
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
        i1 = ((api.android.view.View) arg1).getId();
        ((api.android.util.SparseArray) o0).remove(i1);
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getViewWidget(arg1);
        o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
        ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).remove(o0);
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintHelpers;
        ((api.java.util.ArrayList) o0).remove(arg1);
        iA1 = 1;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy = iA1;
        return;
    }

    /** parseLayoutDescription(I)V */
    public static void parseLayoutDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.constraintlayout.widget.ConstraintLayoutStates.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) o0).$init(o1, self, arg1);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = o0;
        return;
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).markHierarchyDirty();
        ((api.android.view.View) self).$parent$requestLayout();
        return;
    }

    /** resolveMeasuredDimension(IIIIZZ)V */
    public static void resolveMeasuredDimension(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingHeight;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingWidth;
                    arg3 = arg3 + i0;
                    arg4 = arg4 + i1;
                    i0 = 0;
                    o0 = null;
                    arg1 = api.android.view.View.resolveSizeAndState(arg3, arg1, i0);
                    arg2 = api.android.view.View.resolveSizeAndState(arg4, arg2, i0);
                    arg3 = 0xffffff;
                    arg1 = arg1 & arg3;
                    arg2 = arg2 & arg3;
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth;
                    arg1 = api.java.lang.Math.min(arg3, arg1);
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight;
                    arg2 = api.java.lang.Math.min(arg3, arg2);
                    arg3 = 0x1000000;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 | arg3;
                case 2:
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = arg2 | arg3;
                case 4:
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureWidth = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLastMeasureHeight = arg2;
                    return;
            }
        }
    }

    /** resolveSystem(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void resolveSystem(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o7 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i9 = api.android.view.View$MeasureSpec.getMode(arg3);
                    i0 = api.android.view.View$MeasureSpec.getSize(arg3);
                    i11 = api.android.view.View$MeasureSpec.getMode(arg4);
                    i1 = api.android.view.View$MeasureSpec.getSize(arg4);
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i3 = 0;
                    o3 = null;
                    i19 = api.java.lang.Math.max(i3, i2);
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i16 = api.java.lang.Math.max(i3, i2);
                    i2 = i19 + i16;
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getPaddingWidth();
                    o12 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o6).mMeasurer;
                    i13 = arg3;
                    i14 = arg4;
                    i15 = i19;
                    i17 = i4;
                    i18 = i2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o12).captureLayoutInfo(i13, i14, i15, i16, i17, i18);
                    i5 = ((api.android.view.View) self).getPaddingStart();
                    i5 = api.java.lang.Math.max(i3, i5);
                    i7 = ((api.android.view.View) self).getPaddingEnd();
                    i7 = api.java.lang.Math.max(i3, i7);
                    if (i5 > 0) { block = 4; continue; }
                case 1:
                    if (i7 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i5 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = api.java.lang.Math.max(i3, i5);
                    i15 = i3;
                    block = 7; continue;
                case 4:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).isRtl();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i15 = i7;
                    block = 7; continue;
                case 6:
                    i15 = i5;
                case 7:
                    i10 = i0 - i4;
                    i12 = i1 - i2;
                    o0 = self;
                    o1 = arg1;
                    i2 = i9;
                    i3 = i10;
                    i4 = i11;
                    i5 = i12;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).setSelfDimensionBehaviour(o1, i2, i3, i4, i5);
                    i13 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o6).mLastMeasureWidth;
                    i14 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o6).mLastMeasureHeight;
                    o7 = arg1;
                    i8 = arg2;
                    i16 = i19;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o7).measure(i8, i9, i10, i11, i12, i13, i14, i15, i16);
                    return;
            }
        }
    }

    /** setConstraintSet(Landroidx/constraintlayout/widget/ConstraintSet;)V */
    public static void setConstraintSet(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintSet = arg1;
        return;
    }

    /** setDesignInformation(ILjava/lang/Object;Ljava/lang/Object;)V */
    public static void setDesignInformation(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 8; continue; }
                case 1:
                    arg1 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (arg1 == 0) { block = 8; continue; }
                case 2:
                    arg1 = (arg3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (arg1 == 0) { block = 8; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds;
                    if (oA1 != null) { block = 5; continue; }
                case 4:
                    oA1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) oA1).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds = oA1;
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    oA1 = "/";
                    arg1 = ((api.java.lang.String) arg2).indexOf(oA1);
                    i0 = -1;
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    arg1 = arg1 + 1;
                    arg2 = ((api.java.lang.String) arg2).substring(arg1);
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    ((api.java.lang.Integer) arg3).intValue();
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDesignIds;
                    ((api.java.util.HashMap) oA1).put(arg2, arg3);
                case 8:
                    return;
            }
        }
    }

    /** setId(I)V */
    public static void setId(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
        i1 = ((api.android.view.View) self).getId();
        ((api.android.util.SparseArray) o0).remove(i1);
        ((api.android.view.View) self).$parent$setId(arg1);
        oA1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mChildrenByIds;
        i0 = ((api.android.view.View) self).getId();
        ((api.android.util.SparseArray) oA1).put(i0, self);
        return;
    }

    /** setMaxHeight(I)V */
    public static void setMaxHeight(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).requestLayout();
                    return;
            }
        }
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).requestLayout();
                    return;
            }
        }
    }

    /** setMinHeight(I)V */
    public static void setMinHeight(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).requestLayout();
                    return;
            }
        }
    }

    /** setMinWidth(I)V */
    public static void setMinWidth(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth = arg1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).requestLayout();
                    return;
            }
        }
    }

    /** setOnConstraintsChanged(Landroidx/constraintlayout/widget/ConstraintsChangedListener;)V */
    public static void setOnConstraintsChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintsChangedListener = arg1;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) o0).setOnConstraintsChanged(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setOptimizationLevel(I)V */
    public static void setOptimizationLevel(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mOptimizationLevel = arg1;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).setOptimizationLevel(arg1);
        return;
    }

    /** setSelfDimensionBehaviour(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;IIII)V */
    public static void setSelfDimensionBehaviour(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMeasurer;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingHeight;
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout$Measurer) o0).paddingWidth;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    i4 = 0x40000000;
                    i5 = -2147483648;
                    i6 = 0;
                    o6 = null;
                    if (arg2 == i5) { block = 8; continue; }
                case 1:
                    if (arg2 == 0) { block = 6; continue; }
                case 2:
                    if (arg2 == i4) { block = 5; continue; }
                case 3:
                    oA2 = o2;
                case 4:
                    arg3 = i6;
                    block = 10; continue;
                case 5:
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth;
                    arg2 = arg2 - i0;
                    arg3 = api.java.lang.Math.min(arg2, arg3);
                    oA2 = o2;
                    block = 10; continue;
                case 6:
                    oA2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (i3 != 0) { block = 4; continue; }
                case 7:
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth;
                    arg3 = api.java.lang.Math.max(i6, arg3);
                    block = 10; continue;
                case 8:
                    oA2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth;
                    arg3 = api.java.lang.Math.max(i6, arg3);
                case 10:
                    if (arg4 == i5) { block = 17; continue; }
                case 11:
                    if (arg4 == 0) { block = 15; continue; }
                case 12:
                    if (arg4 == i4) { block = 14; continue; }
                case 13:
                    arg5 = i6;
                    block = 19; continue;
                case 14:
                    arg4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight;
                    arg4 = arg4 - i1;
                    arg5 = api.java.lang.Math.min(arg4, arg5);
                    block = 19; continue;
                case 15:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (i3 != 0) { block = 13; continue; }
                case 16:
                    arg4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight;
                    arg5 = api.java.lang.Math.max(i6, arg4);
                    block = 19; continue;
                case 17:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (i3 != 0) { block = 19; continue; }
                case 18:
                    arg4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight;
                    arg5 = api.java.lang.Math.max(i6, arg4);
                case 19:
                    arg4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    if (arg3 != arg4) { block = 21; continue; }
                case 20:
                    arg4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    if (arg5 == arg4) { block = 22; continue; }
                case 21:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).invalidateMeasures();
                case 22:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setX(i6);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setY(i6);
                    arg4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxWidth;
                    arg4 = arg4 - i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMaxWidth(arg4);
                    arg4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMaxHeight;
                    arg4 = arg4 - i1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMaxHeight(arg4);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinWidth(i6);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinHeight(i6);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHorizontalDimensionBehaviour(oA2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setWidth(arg3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setVerticalDimensionBehaviour(o2);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHeight(arg5);
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinWidth;
                    arg2 = arg2 - i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinWidth(arg2);
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mMinHeight;
                    arg2 = arg2 - i1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinHeight(arg2);
                    return;
            }
        }
    }

    /** setState(III)V */
    public static void setState(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) o0).updateConstraints(arg1, Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
                case 2:
                    return;
            }
        }
    }

    /** shouldDelayChildPressedState()Z */
    public static int shouldDelayChildPressedState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
