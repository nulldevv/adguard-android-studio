package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.VirtualLayout */
public final class VirtualLayout {
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure; */
    public Object mMeasure;
    public int mMeasuredHeight;
    public int mMeasuredWidth;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer; */
    public Object mMeasurer;
    public boolean mNeedsCallFromSolver;
    public int mPaddingBottom;
    public int mPaddingEnd;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingStart;
    public int mPaddingTop;
    public int mResolvedPaddingLeft;
    public int mResolvedPaddingRight;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingTop = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingBottom = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingLeft = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingRight = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingStart = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingEnd = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingLeft = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingRight = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mNeedsCallFromSolver = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasuredWidth = i0;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasuredHeight = i0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasurer = o0;
        return;
    }

    /** applyRtl(Z)V */
    public static void applyRtl(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingStart;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingEnd;
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingEnd;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingLeft = arg1;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingRight = i0;
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingLeft = i0;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingEnd;
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingRight = arg1;
                case 5:
                    return;
            }
        }
    }

    /** captureWidgets()V */
    public static void captureWidgets(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o1 = ((Object[]) o1)[i0];
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i2 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setInVirtualLayout(i2);
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** contains(Ljava/util/HashSet;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.java.util.HashSet) arg1).contains(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** getMeasuredHeight()I */
    public static int getMeasuredHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasuredHeight;
        return i0;
    }

    /** getMeasuredWidth()I */
    public static int getMeasuredWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasuredWidth;
        return i0;
    }

    /** getPaddingBottom()I */
    public static int getPaddingBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingBottom;
        return i0;
    }

    /** getPaddingLeft()I */
    public static int getPaddingLeft(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingLeft;
        return i0;
    }

    /** getPaddingRight()I */
    public static int getPaddingRight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingRight;
        return i0;
    }

    /** getPaddingTop()I */
    public static int getPaddingTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingTop;
        return i0;
    }

    /** measure(IIII)V */
    public static void measure(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** measure(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;ILandroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;I)V */
    public static void measure$2(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasurer;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).getMeasurer();
                    ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasurer = o0;
                    block = 0; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalBehavior = arg2;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalBehavior = arg4;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalDimension = arg3;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalDimension = arg5;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasurer;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) arg2).measure(arg1, o0);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setWidth(iA2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHeight(iA2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredHasBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHasBaseline(iA2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    iA2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg2).measuredBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setBaselineDistance(iA2);
                    return;
            }
        }
    }

    /** measureChildren()Z */
    public static int measureChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o0).getMeasurer();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i2 = i1;
                case 6:
                    i3 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    i4 = 1;
                    if (i2 >= i3) { block = 22; continue; }
                case 7:
                    o3 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 21; continue;
                case 9:
                    i5 = (o3 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getDimensionBehaviour(i1);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getDimensionBehaviour(i4);
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o5 != o7) { block = 16; continue; }
                case 12:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintDefaultWidth;
                    if (i8 == i4) { block = 16; continue; }
                case 13:
                    if (o6 != o7) { block = 16; continue; }
                case 14:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintDefaultHeight;
                    if (i8 == i4) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    if (o5 != o7) { block = 18; continue; }
                case 17:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                case 18:
                    if (o6 != o7) { block = 20; continue; }
                case 19:
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                case 20:
                    o4 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).horizontalBehavior = o5;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).verticalBehavior = o6;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).horizontalDimension = i5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).verticalDimension = i5;
                    o4 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) o0).measure(o3, o4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).measuredWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setWidth(i4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).measuredHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setHeight(i4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasure;
                    i4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o4).measuredBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setBaselineDistance(i4);
                case 21:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 22:
                    return i4;
            }
        }
    }

    /** needSolverPass()Z */
    public static int needSolverPass(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mNeedsCallFromSolver;
        return i0;
    }

    /** needsCallbackFromSolver(Z)V */
    public static void needsCallbackFromSolver(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mNeedsCallFromSolver = arg1;
        return;
    }

    /** setMeasure(II)V */
    public static void setMeasure(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasuredWidth = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mMeasuredHeight = arg2;
        return;
    }

    /** setPadding(I)V */
    public static void setPadding(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingLeft = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingTop = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingRight = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingBottom = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingStart = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingEnd = arg1;
        return;
    }

    /** setPaddingBottom(I)V */
    public static void setPaddingBottom(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingBottom = arg1;
        return;
    }

    /** setPaddingEnd(I)V */
    public static void setPaddingEnd(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingEnd = arg1;
        return;
    }

    /** setPaddingLeft(I)V */
    public static void setPaddingLeft(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingLeft = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingLeft = arg1;
        return;
    }

    /** setPaddingRight(I)V */
    public static void setPaddingRight(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingRight = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingRight = arg1;
        return;
    }

    /** setPaddingStart(I)V */
    public static void setPaddingStart(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingStart = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingLeft = arg1;
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mResolvedPaddingRight = arg1;
        return;
    }

    /** setPaddingTop(I)V */
    public static void setPaddingTop(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).mPaddingTop = arg1;
        return;
    }

    /** updateConstraints(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void updateConstraints(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.VirtualLayout) self).captureWidgets();
        return;
    }
}
