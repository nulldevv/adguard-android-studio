package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** BasicMeasure.java (androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) */
public final class BasicMeasure {
    public static final int AT_MOST = -2147483648;
    public static final boolean DEBUG = false;
    public static final int EXACTLY = 1073741824;
    public static final int FIXED = -3;
    public static final int MATCH_PARENT = -1;
    public static final int MODE_SHIFT = 30;
    public static final int UNSPECIFIED = 0;
    public static final int WRAP_CONTENT = -2;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public Object constraintWidgetContainer;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure; */
    public Object mMeasure;
    /** Ljava/util/ArrayList; */
    public Object mVariableDimensionsWidgets;

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mVariableDimensionsWidgets = o0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).$init();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure = o0;
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).constraintWidgetContainer = arg1;
        return;
    }

    /** measure(Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)Z */
    public static int measure(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHorizontalDimensionBehaviour();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalBehavior = o1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getVerticalDimensionBehaviour();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalBehavior = o1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalDimension = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalDimension = i1;
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).measuredNeedsSolverPass = i1;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).measureStrategy = arg3;
                    oA3 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalBehavior;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i3 = 1;
                    if (oA3 != o2) { block = 2; continue; }
                case 1:
                    arg3 = i3;
                    block = 3; continue;
                case 2:
                    arg3 = i1;
                case 3:
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalBehavior;
                    if (o4 != o2) { block = 5; continue; }
                case 4:
                    i2 = i3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i4 = 0;
                    o4 = null;
                    if (arg3 == 0) { block = 9; continue; }
                case 7:
                    arg3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i4));
                    if (arg3 <= 0) { block = 9; continue; }
                case 8:
                    arg3 = i3;
                    block = 10; continue;
                case 9:
                    arg3 = i1;
                case 10:
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 <= 0) { block = 13; continue; }
                case 12:
                    i2 = i3;
                    block = 14; continue;
                case 13:
                    i2 = i1;
                case 14:
                    i4 = 4;
                    if (arg3 == 0) { block = 17; continue; }
                case 15:
                    oA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mResolvedMatchConstraintDefault;
                    arg3 = ((int[]) oA3)[i1];
                    if (arg3 != i4) { block = 17; continue; }
                case 16:
                    oA3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).horizontalBehavior = oA3;
                case 17:
                    if (i2 == 0) { block = 20; continue; }
                case 18:
                    oA3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mResolvedMatchConstraintDefault;
                    arg3 = ((int[]) oA3)[i3];
                    if (arg3 != i4) { block = 20; continue; }
                case 19:
                    oA3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).verticalBehavior = oA3;
                case 20:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) arg1).measure(arg2, o0);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg1).measuredWidth;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setWidth(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg1).measuredHeight;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHeight(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg1).measuredHasBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setHasBaseline(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg1).measuredBaseline;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).setBaselineDistance(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mMeasure;
                    iA2 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg1).measureStrategy = iA2;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) arg1).measuredNeedsSolverPass;
                    return iA1;
            }
        }
    }

    /** measureChildren(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void measureChildren(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).mChildren;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 64;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).optimizeFor(i1);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i0) { block = 44; continue; }
                case 2:
                    o5 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).mChildren;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i6 == 0) { block = 4; continue; }
                case 3:
                    block = 43; continue;
                case 4:
                    i6 = (o5 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    block = 43; continue;
                case 6:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).isInVirtualLayout();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 43; continue;
                case 8:
                    if (i1 == 0) { block = 14; continue; }
                case 9:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).horizontalRun;
                    if (o6 == null) { block = 14; continue; }
                case 10:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).verticalRun;
                    if (o7 == null) { block = 14; continue; }
                case 11:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o6).dimension;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 == 0) { block = 14; continue; }
                case 12:
                    o6 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o7).dimension;
                    i6 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o6).resolved;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 43; continue;
                case 14:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getDimensionBehaviour(i3);
                    i7 = 1;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getDimensionBehaviour(i7);
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o6 != o9) { block = 19; continue; }
                case 15:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mMatchConstraintDefaultWidth;
                    if (i10 == i7) { block = 19; continue; }
                case 16:
                    if (o8 != o9) { block = 19; continue; }
                case 17:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mMatchConstraintDefaultHeight;
                    if (i10 == i7) { block = 19; continue; }
                case 18:
                    i10 = i7;
                    block = 20; continue;
                case 19:
                    i10 = i3;
                case 20:
                    if (i10 != 0) { block = 39; continue; }
                case 21:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).optimizeFor(i7);
                    if (i11 == 0) { block = 39; continue; }
                case 22:
                    i11 = (o5 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i11 != 0) { block = 39; continue; }
                case 23:
                    if (o6 != o9) { block = 28; continue; }
                case 24:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mMatchConstraintDefaultWidth;
                    if (i11 != 0) { block = 28; continue; }
                case 25:
                    if (o8 == o9) { block = 28; continue; }
                case 26:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).isInHorizontalChain();
                    if (i11 != 0) { block = 28; continue; }
                case 27:
                    i10 = i7;
                case 28:
                    if (o8 != o9) { block = 33; continue; }
                case 29:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mMatchConstraintDefaultHeight;
                    if (i11 != 0) { block = 33; continue; }
                case 30:
                    if (o6 == o9) { block = 33; continue; }
                case 31:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).isInHorizontalChain();
                    if (i11 != 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    i7 = i10;
                case 34:
                    if (o6 == o9) { block = 36; continue; }
                case 35:
                    if (o8 != o9) { block = 38; continue; }
                case 36:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mDimensionRatio);
                    i8 = 0;
                    o8 = null;
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i8));
                    if (i6 <= 0) { block = 38; continue; }
                case 37:
                    block = 43; continue;
                case 38:
                    i10 = i7;
                case 39:
                    if (i10 == 0) { block = 41; continue; }
                case 40:
                    block = 43; continue;
                case 41:
                    i6 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).measure(o2, o5, i6);
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).mMetrics;
                    if (o5 == null) { block = 43; continue; }
                case 42:
                    l6 = ((api.androidx.constraintlayout.core.Metrics) o5).measuredWidgets;
                    l8 = 1L;
                    l6 = l6 + l8;
                    ((api.androidx.constraintlayout.core.Metrics) o5).measuredWidgets = l6;
                case 43:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 44:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer) o2).didMeasures();
                    return;
            }
        }
    }

    /** solveLinearSystem(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Ljava/lang/String;III)V */
    public static void solveLinearSystem(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getMinWidth();
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getMinHeight();
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinWidth(i1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinHeight(i1);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setWidth(arg4);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHeight(arg5);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinWidth(iA2);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setMinHeight(i0);
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).constraintWidgetContainer;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).setPass(arg3);
        arg1 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).constraintWidgetContainer;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).layout();
        return;
    }

    /** solverMeasure(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;IIIIIIIII)J */
    public static long solverMeasure(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o20 = null, oA2 = null, oA3 = null, oA4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        long l1 = 0L, l4 = 0L, l7 = 0L, l12 = 0L, l14 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg5;
                    i4 = arg7;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    o6 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    i6 = ((api.java.util.ArrayList) o6).size();
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i9 = 128;
                    i9 = api.androidx.constraintlayout.core.widgets.Optimizer.enabled(i2, i9);
                    i11 = 0;
                    o11 = null;
                    if (i9 != 0) { block = 4; continue; }
                case 1:
                    i12 = 64;
                    i2 = api.androidx.constraintlayout.core.widgets.Optimizer.enabled(i2, i12);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i2 = i11;
                    block = 5; continue;
                case 4:
                    i2 = 1;
                case 5:
                    if (i2 == 0) { block = 31; continue; }
                case 6:
                    i12 = i11;
                case 7:
                    if (i12 >= i6) { block = 31; continue; }
                case 8:
                    o13 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) o1).mChildren;
                    o13 = ((api.java.util.ArrayList) o13).get(i12);
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getHorizontalDimensionBehaviour();
                    o15 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o14 != o15) { block = 10; continue; }
                case 9:
                    i14 = 1;
                    block = 11; continue;
                case 10:
                    i14 = i11;
                case 11:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getVerticalDimensionBehaviour();
                    if (o10 != o15) { block = 13; continue; }
                case 12:
                    i10 = 1;
                    block = 14; continue;
                case 13:
                    i10 = i11;
                case 14:
                    if (i14 == 0) { block = 18; continue; }
                case 15:
                    if (i10 == 0) { block = 18; continue; }
                case 16:
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getDimensionRatio());
                    i14 = 0;
                    o14 = null;
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(i14));
                    if (i10 <= 0) { block = 18; continue; }
                case 17:
                    i10 = 1;
                    block = 19; continue;
                case 18:
                    i10 = i11;
                case 19:
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).isInHorizontalChain();
                    if (i14 == 0) { block = 22; continue; }
                case 20:
                    if (i10 == 0) { block = 22; continue; }
                case 21:
                    i2 = i11;
                    block = 31; continue;
                case 22:
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).isInVerticalChain();
                    if (i14 == 0) { block = 25; continue; }
                case 23:
                    if (i10 == 0) { block = 25; continue; }
                case 24:
                    block = 21; continue;
                case 25:
                    i10 = (o13 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i10 == 0) { block = 27; continue; }
                case 26:
                    block = 21; continue;
                case 27:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).isInHorizontalChain();
                    if (i10 != 0) { block = 21; continue; }
                case 28:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).isInVerticalChain();
                    if (i10 == 0) { block = 30; continue; }
                case 29:
                    block = 21; continue;
                case 30:
                    i12 = i12 + 1;
                    block = 7; continue;
                case 31:
                    l12 = 1L;
                    if (i2 == 0) { block = 34; continue; }
                case 32:
                    o10 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o10 == null) { block = 34; continue; }
                case 33:
                    l14 = ((api.androidx.constraintlayout.core.Metrics) o10).measures;
                    l14 = l14 + l12;
                    ((api.androidx.constraintlayout.core.Metrics) o10).measures = l14;
                case 34:
                    i10 = 0x40000000;
                    if (i3 != i10) { block = 36; continue; }
                case 35:
                    if (i4 == i10) { block = 37; continue; }
                case 36:
                    if (i9 == 0) { block = 38; continue; }
                case 37:
                    i14 = 1;
                    block = 39; continue;
                case 38:
                    i14 = i11;
                case 39:
                    i2 = i2 & i14;
                    i14 = 2;
                    if (i2 == 0) { block = 63; continue; }
                case 40:
                    i15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getMaxWidth();
                    i12 = arg6;
                    i12 = api.java.lang.Math.min(i15, i12);
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getMaxHeight();
                    i15 = arg8;
                    i13 = api.java.lang.Math.min(i13, i15);
                    if (i3 != i10) { block = 43; continue; }
                case 41:
                    i15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    if (i15 == i12) { block = 43; continue; }
                case 42:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setWidth(i12);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).invalidateGraph();
                case 43:
                    if (i4 != i10) { block = 46; continue; }
                case 44:
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    if (i12 == i13) { block = 46; continue; }
                case 45:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setHeight(i13);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).invalidateGraph();
                case 46:
                    if (i3 != i10) { block = 49; continue; }
                case 47:
                    if (i4 != i10) { block = 49; continue; }
                case 48:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).directMeasure(i9);
                    i13 = i14;
                    block = 55; continue;
                case 49:
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).directMeasureSetup(i9);
                    if (i3 != i10) { block = 51; continue; }
                case 50:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).directMeasureWithOrientation(i9, i11);
                    i12 = i12 & i13;
                    i13 = 1;
                    block = 52; continue;
                case 51:
                    i13 = i11;
                case 52:
                    if (i4 != i10) { block = 54; continue; }
                case 53:
                    i15 = 1;
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).directMeasureWithOrientation(i9, i15);
                    i9 = i9 & i12;
                    i13 = i13 + 1;
                    block = 55; continue;
                case 54:
                    i9 = i12;
                case 55:
                    if (i9 == 0) { block = 64; continue; }
                case 56:
                    if (i3 != i10) { block = 58; continue; }
                case 57:
                    i15 = 1;
                    block = 59; continue;
                case 58:
                    i15 = i11;
                case 59:
                    if (i4 != i10) { block = 61; continue; }
                case 60:
                    i3 = 1;
                    block = 62; continue;
                case 61:
                    i3 = i11;
                case 62:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).updateFromRuns(i15, i3);
                    block = 64; continue;
                case 63:
                    i9 = i11;
                    i13 = i9;
                case 64:
                    if (i9 == 0) { block = 66; continue; }
                case 65:
                    if (i13 == i14) { block = 137; continue; }
                case 66:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getOptimizationLevel();
                    if (i6 <= 0) { block = 68; continue; }
                case 67:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).measureChildren(arg1);
                case 68:
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).updateHierarchy(arg1);
                    o4 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).mVariableDimensionsWidgets;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    if (i6 <= 0) { block = 70; continue; }
                case 69:
                    o6 = "First pass";
                    i9 = 0;
                    o9 = null;
                    oA2 = self;
                    oA3 = arg1;
                    oA4 = o6;
                    arg5 = i9;
                    arg6 = i7;
                    arg7 = i8;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) oA2).solveLinearSystem(oA3, oA4, arg5, arg6, arg7);
                case 70:
                    if (i4 <= 0) { block = 135; continue; }
                case 71:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o9 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o6 != o9) { block = 73; continue; }
                case 72:
                    i15 = 1;
                    block = 74; continue;
                case 73:
                    i15 = i11;
                case 74:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    if (o6 != o9) { block = 76; continue; }
                case 75:
                    i6 = 1;
                    block = 77; continue;
                case 76:
                    i6 = i11;
                case 77:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    o10 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).constraintWidgetContainer;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o10).getMinWidth();
                    i9 = api.java.lang.Math.max(i9, i10);
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    o12 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).constraintWidgetContainer;
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).getMinHeight();
                    i10 = api.java.lang.Math.max(i10, i12);
                    i12 = i11;
                    i13 = i12;
                case 78:
                    if (i12 >= i4) { block = 96; continue; }
                case 79:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).mVariableDimensionsWidgets;
                    o11 = ((api.java.util.ArrayList) o11).get(i12);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i14 = (o11 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i14 != 0) { block = 81; continue; }
                case 80:
                    arg8 = i3;
                    i19 = i7;
                    i18 = i8;
                    block = 95; continue;
                case 81:
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getWidth();
                    arg8 = i3;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getHeight();
                    i18 = i8;
                    i8 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.TRY_GIVEN_DIMENSIONS;
                    i8 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).measure(o5, o11, i8);
                    i8 = i8 | i13;
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mMetrics;
                    i19 = i7;
                    arg2 = i8;
                    if (o13 == null) { block = 83; continue; }
                case 82:
                    l7 = ((api.androidx.constraintlayout.core.Metrics) o13).measuredMatchWidgets;
                    l16 = 1L;
                    l7 = l7 + l16;
                    ((api.androidx.constraintlayout.core.Metrics) o13).measuredMatchWidgets = l7;
                case 83:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getWidth();
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getHeight();
                    if (i7 == i14) { block = 88; continue; }
                case 84:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).setWidth(i7);
                    if (i15 == 0) { block = 87; continue; }
                case 85:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getRight();
                    if (i7 <= i9) { block = 87; continue; }
                case 86:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getRight();
                    o13 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getAnchor(o13);
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).getMargin();
                    i7 = i7 + i13;
                    i9 = api.java.lang.Math.max(i9, i7);
                case 87:
                    i7 = 1;
                    block = 89; continue;
                case 88:
                    i7 = arg2;
                case 89:
                    if (i8 == i3) { block = 94; continue; }
                case 90:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).setHeight(i8);
                    if (i6 == 0) { block = 93; continue; }
                case 91:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getBottom();
                    if (i3 <= i10) { block = 93; continue; }
                case 92:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getBottom();
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getAnchor(o7);
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).getMargin();
                    i3 = i3 + i7;
                    i10 = api.java.lang.Math.max(i10, i3);
                case 93:
                    i7 = 1;
                case 94:
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.VirtualLayout.class);
                    i3 = ((api.androidx.constraintlayout.core.widgets.VirtualLayout) o11).needSolverPass();
                    i13 = i7 | i3;
                case 95:
                    i12 = i12 + 1;
                    i3 = arg8;
                    i8 = i18;
                    i7 = i19;
                    i11 = 0;
                    o11 = null;
                    i14 = 2;
                    block = 78; continue;
                case 96:
                    arg8 = i3;
                    i19 = i7;
                    i18 = i8;
                    i3 = i14;
                    i7 = 0;
                    o7 = null;
                case 97:
                    if (i7 >= i3) { block = 134; continue; }
                case 98:
                    i8 = 0;
                    o8 = null;
                case 99:
                    if (i8 >= i4) { block = 132; continue; }
                case 100:
                    o11 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).mVariableDimensionsWidgets;
                    o11 = ((api.java.util.ArrayList) o11).get(i8);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Helper ? 1 : 0);
                    if (i12 == 0) { block = 102; continue; }
                case 101:
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i12 == 0) { block = 111; continue; }
                case 102:
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i12 == 0) { block = 104; continue; }
                case 103:
                    block = 111; continue;
                case 104:
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getVisibility();
                    i14 = 8;
                    if (i12 != i14) { block = 106; continue; }
                case 105:
                    block = 111; continue;
                case 106:
                    if (i2 == 0) { block = 110; continue; }
                case 107:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).horizontalRun;
                    o12 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o12).dimension;
                    i12 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).resolved;
                    if (i12 == 0) { block = 110; continue; }
                case 108:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).verticalRun;
                    o12 = ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun) o12).dimension;
                    i12 = ((api.androidx.constraintlayout.core.widgets.analyzer.DependencyNode) o12).resolved;
                    if (i12 == 0) { block = 110; continue; }
                case 109:
                    block = 111; continue;
                case 110:
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.widgets.VirtualLayout ? 1 : 0);
                    if (i12 == 0) { block = 112; continue; }
                case 111:
                    i21 = i2;
                    i22 = i4;
                    o20 = o5;
                    l16 = 1L;
                    block = 131; continue;
                case 112:
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getWidth();
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getHeight();
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getBaselineDistance();
                    i20 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.TRY_GIVEN_DIMENSIONS;
                    i21 = i2;
                    i2 = 1;
                    if (i7 != i2) { block = 114; continue; }
                case 113:
                    i20 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.USE_GIVEN_DIMENSIONS;
                case 114:
                    i2 = i20;
                    i2 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) o0).measure(o5, o11, i2);
                    i2 = i2 | i13;
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).mMetrics;
                    i22 = i4;
                    o20 = o5;
                    if (o13 == null) { block = 116; continue; }
                case 115:
                    l4 = ((api.androidx.constraintlayout.core.Metrics) o13).measuredMatchWidgets;
                    l16 = 1L;
                    l4 = l4 + l16;
                    ((api.androidx.constraintlayout.core.Metrics) o13).measuredMatchWidgets = l4;
                    block = 117; continue;
                case 116:
                    l16 = 1L;
                case 117:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getWidth();
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getHeight();
                    if (i4 == i12) { block = 122; continue; }
                case 118:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).setWidth(i4);
                    if (i15 == 0) { block = 121; continue; }
                case 119:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getRight();
                    if (i2 <= i9) { block = 121; continue; }
                case 120:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getRight();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getAnchor(o4);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    i2 = i2 + i4;
                    i9 = api.java.lang.Math.max(i9, i2);
                case 121:
                    i2 = 1;
                case 122:
                    if (i5 == i14) { block = 127; continue; }
                case 123:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).setHeight(i5);
                    if (i6 == 0) { block = 126; continue; }
                case 124:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getBottom();
                    if (i2 <= i10) { block = 126; continue; }
                case 125:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getBottom();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getAnchor(o4);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    i2 = i2 + i4;
                    i10 = api.java.lang.Math.max(i10, i2);
                case 126:
                    i2 = 1;
                case 127:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).hasBaseline();
                    if (i4 == 0) { block = 130; continue; }
                case 128:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getBaselineDistance();
                    if (i3 == i4) { block = 130; continue; }
                case 129:
                    i13 = 1;
                    block = 131; continue;
                case 130:
                    i13 = i2;
                case 131:
                    i8 = i8 + 1;
                    o5 = o20;
                    i2 = i21;
                    i4 = i22;
                    i3 = 2;
                    block = 99; continue;
                case 132:
                    i21 = i2;
                    i22 = i4;
                    o20 = o5;
                    l16 = 1L;
                    if (i13 == 0) { block = 134; continue; }
                case 133:
                    i7 = i7 + 1;
                    o2 = "intermediate pass";
                    oA2 = self;
                    oA3 = arg1;
                    oA4 = o2;
                    arg5 = i7;
                    arg6 = i19;
                    arg7 = i18;
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) oA2).solveLinearSystem(oA3, oA4, arg5, arg6, arg7);
                    o5 = o20;
                    i2 = i21;
                    i4 = i22;
                    i3 = 2;
                    i13 = 0;
                    o13 = null;
                    block = 97; continue;
                case 134:
                    i2 = arg8;
                    block = 136; continue;
                case 135:
                    i2 = i3;
                case 136:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) o1).setOptimizationLevel(i2);
                case 137:
                    l1 = 0L;
                    return l1;
            }
        }
    }

    /** updateHierarchy(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void updateHierarchy(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mVariableDimensionsWidgets;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).mChildren;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).mChildren;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getHorizontalDimensionBehaviour();
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 == o4) { block = 4; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getVerticalDimensionBehaviour();
                    if (o3 != o4) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure) self).mVariableDimensionsWidgets;
                    ((api.java.util.ArrayList) o3).add(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).invalidateGraph();
                    return;
            }
        }
    }
}
