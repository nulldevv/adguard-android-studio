package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** Direct.java (androidx.constraintlayout.core.widgets.analyzer.Direct) */
public final class Direct {
    public static final boolean APPLY_MATCH_PARENT = false;
    public static final boolean DEBUG = false;
    public static final boolean EARLY_TERMINATION = true;
    public static int hcount;
    /** Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure; */
    public static Object measure;
    public static int vcount;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
        ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o0).$init();
        api.androidx.constraintlayout.core.widgets.analyzer.Direct.measure = o0;
        i0 = 0;
        o0 = null;
        api.androidx.constraintlayout.core.widgets.analyzer.Direct.hcount = i0;
        api.androidx.constraintlayout.core.widgets.analyzer.Direct.vcount = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** canMeasure(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;)Z */
    public static int canMeasure(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHorizontalDimensionBehaviour();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getVerticalDimensionBehaviour();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getParent();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getParent();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHorizontalDimensionBehaviour();
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getVerticalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                case 7:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (oA0 == o1) { block = 19; continue; }
                case 8:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isResolvedHorizontally();
                    if (i5 != 0) { block = 19; continue; }
                case 9:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (oA0 == o5) { block = 19; continue; }
                case 10:
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (oA0 != o5) { block = 14; continue; }
                case 11:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultWidth;
                    if (i6 != 0) { block = 14; continue; }
                case 12:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i2));
                    if (i6 != 0) { block = 14; continue; }
                case 13:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).hasDanglingDimension(i3);
                    if (i6 != 0) { block = 19; continue; }
                case 14:
                    if (oA0 != o5) { block = 18; continue; }
                case 15:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultWidth;
                    if (i5 != i4) { block = 18; continue; }
                case 16:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getWidth();
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).hasResolvedTargets(i3, i5);
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i5 = i3;
                    block = 20; continue;
                case 19:
                    i5 = i4;
                case 20:
                    if (o0 == o1) { block = 32; continue; }
                case 21:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isResolvedVertically();
                    if (i1 != 0) { block = 32; continue; }
                case 22:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (o0 == o1) { block = 32; continue; }
                case 23:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o1) { block = 27; continue; }
                case 24:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultHeight;
                    if (i0 != 0) { block = 27; continue; }
                case 25:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).hasDanglingDimension(i4);
                    if (i0 != 0) { block = 32; continue; }
                case 27:
                    if (oA0 != o1) { block = 31; continue; }
                case 28:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mMatchConstraintDefaultHeight;
                    if (arg1 != i4) { block = 31; continue; }
                case 29:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHeight();
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).hasResolvedTargets(i4, arg1);
                    if (arg1 == 0) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    arg1 = i3;
                    block = 33; continue;
                case 32:
                    arg1 = i4;
                case 33:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).mDimensionRatio);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2));
                    if (iA1 <= 0) { block = 37; continue; }
                case 34:
                    if (i5 != 0) { block = 36; continue; }
                case 35:
                    if (arg1 == 0) { block = 37; continue; }
                case 36:
                    return i4;
                case 37:
                    if (i5 == 0) { block = 40; continue; }
                case 38:
                    if (arg1 == 0) { block = 40; continue; }
                case 39:
                    i3 = i4;
                case 40:
                    return i3;
            }
        }
    }

    /** horizontalSolvingPass(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Z)V */
    public static void horizontalSolvingPass(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg3;
                    i2 = arg4;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isHorizontalSolvingPassDone();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.hcount;
                    i4 = 1;
                    i3 = i3 + i4;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.hcount = i3;
                    i3 = (o0 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i3 != 0) { block = 6; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isMeasureRequested();
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    i3 = arg1 + 1;
                    i5 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i3, o0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o5).$init();
                    i6 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i3, o0, o1, o5, i6);
                case 6:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o3);
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getAnchor(o5);
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getFinalValue();
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).getFinalValue();
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getDependents();
                    i9 = 0;
                    o9 = null;
                    i10 = 8;
                    if (o8 == null) { block = 45; continue; }
                case 7:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).hasFinalValue();
                    if (i8 == 0) { block = 45; continue; }
                case 8:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getDependents();
                    o3 = ((api.java.util.HashSet) o3).iterator();
                case 9:
                    i8 = ((api.java.util.Iterator) o3).hasNext();
                    if (i8 == 0) { block = 45; continue; }
                case 10:
                    o8 = ((api.java.util.Iterator) o3).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mOwner;
                    i12 = arg1 + 1;
                    i13 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i12, o11);
                    i14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).isMeasureRequested();
                    if (i14 == 0) { block = 13; continue; }
                case 11:
                    if (i13 == 0) { block = 13; continue; }
                case 12:
                    o14 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o14).$init();
                    i15 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i12, o11, o1, o14, i15);
                case 13:
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getHorizontalDimensionBehaviour();
                    o15 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o14 != o15) { block = 32; continue; }
                case 14:
                    if (i13 == 0) { block = 16; continue; }
                case 15:
                    block = 32; continue;
                case 16:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getHorizontalDimensionBehaviour();
                    if (o13 != o15) { block = 9; continue; }
                case 17:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mMatchConstraintMaxWidth;
                    if (i13 < 0) { block = 9; continue; }
                case 18:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mMatchConstraintMinWidth;
                    if (i13 < 0) { block = 9; continue; }
                case 19:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getVisibility();
                    if (i13 == i10) { block = 22; continue; }
                case 20:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mMatchConstraintDefaultWidth;
                    if (i13 != 0) { block = 9; continue; }
                case 21:
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getDimensionRatio());
                    i13 = bridge.Runtime.cmpl(Float.intBitsToFloat(i13), Float.intBitsToFloat(i9));
                    if (i13 != 0) { block = 9; continue; }
                case 22:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).isInHorizontalChain();
                    if (i13 != 0) { block = 9; continue; }
                case 23:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).isInVirtualLayout();
                    if (i13 != 0) { block = 9; continue; }
                case 24:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mLeft;
                    if (o8 != o13) { block = 27; continue; }
                case 25:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mRight;
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).mTarget;
                    if (o13 == null) { block = 27; continue; }
                case 26:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).hasFinalValue();
                    if (i13 != 0) { block = 30; continue; }
                case 27:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mRight;
                    if (o8 != o13) { block = 9; continue; }
                case 28:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mLeft;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mTarget;
                    if (o8 == null) { block = 9; continue; }
                case 29:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).hasFinalValue();
                    if (i8 == 0) { block = 9; continue; }
                case 30:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).isInHorizontalChain();
                    if (i8 != 0) { block = 9; continue; }
                case 31:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveHorizontalMatchConstraint(i12, o0, o1, o11, i2);
                    block = 9; continue;
                case 32:
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).isMeasureRequested();
                    if (i13 == 0) { block = 34; continue; }
                case 33:
                    block = 9; continue;
                case 34:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mLeft;
                    if (o8 != o13) { block = 37; continue; }
                case 35:
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mRight;
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o14).mTarget;
                    if (o14 != null) { block = 37; continue; }
                case 36:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).getMargin();
                    i8 = i8 + i6;
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getWidth();
                    i13 = i13 + i8;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).setFinalHorizontal(i8, i13);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i12, o11, o1, i2);
                    block = 9; continue;
                case 37:
                    o14 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mRight;
                    if (o8 != o14) { block = 40; continue; }
                case 38:
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).mTarget;
                    if (o15 != null) { block = 40; continue; }
                case 39:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o14).getMargin();
                    i8 = i6 - i8;
                    i13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).getWidth();
                    i13 = i8 - i13;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).setFinalHorizontal(i13, i8);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i12, o11, o1, i2);
                    block = 9; continue;
                case 40:
                    if (o8 != o13) { block = 9; continue; }
                case 41:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o14).mTarget;
                    if (o8 == null) { block = 9; continue; }
                case 42:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).hasFinalValue();
                    if (i8 == 0) { block = 9; continue; }
                case 43:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).isInHorizontalChain();
                    if (i8 != 0) { block = 9; continue; }
                case 44:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveHorizontalCenterConstraints(i12, o1, o11, i2);
                    block = 9; continue;
                case 45:
                    i3 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i3 == 0) { block = 47; continue; }
                case 46:
                    return;
                case 47:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).getDependents();
                    if (o3 == null) { block = 87; continue; }
                case 48:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).hasFinalValue();
                    if (i3 == 0) { block = 87; continue; }
                case 49:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).getDependents();
                    o3 = ((api.java.util.HashSet) o3).iterator();
                case 50:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 87; continue; }
                case 51:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i8 = arg1 + 1;
                    i11 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i8, o6);
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).isMeasureRequested();
                    if (i12 == 0) { block = 54; continue; }
                case 52:
                    if (i11 == 0) { block = 54; continue; }
                case 53:
                    o12 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o12).$init();
                    i13 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i8, o6, o1, o12, i13);
                case 54:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mLeft;
                    if (o5 != o12) { block = 57; continue; }
                case 55:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).mTarget;
                    if (o12 == null) { block = 57; continue; }
                case 56:
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).hasFinalValue();
                    if (i12 != 0) { block = 60; continue; }
                case 57:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    if (o5 != o12) { block = 61; continue; }
                case 58:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mLeft;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).mTarget;
                    if (o12 == null) { block = 61; continue; }
                case 59:
                    i12 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o12).hasFinalValue();
                    if (i12 == 0) { block = 61; continue; }
                case 60:
                    i12 = i4;
                    block = 62; continue;
                case 61:
                    i12 = 0;
                    o12 = null;
                case 62:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getHorizontalDimensionBehaviour();
                    o14 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o13 != o14) { block = 76; continue; }
                case 63:
                    if (i11 == 0) { block = 65; continue; }
                case 64:
                    block = 76; continue;
                case 65:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getHorizontalDimensionBehaviour();
                    if (o5 != o14) { block = 50; continue; }
                case 66:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mMatchConstraintMaxWidth;
                    if (i5 < 0) { block = 50; continue; }
                case 67:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mMatchConstraintMinWidth;
                    if (i5 < 0) { block = 50; continue; }
                case 68:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getVisibility();
                    if (i5 == i10) { block = 71; continue; }
                case 69:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mMatchConstraintDefaultWidth;
                    if (i5 != 0) { block = 50; continue; }
                case 70:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getDimensionRatio());
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i9));
                    if (i5 != 0) { block = 50; continue; }
                case 71:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).isInHorizontalChain();
                    if (i5 != 0) { block = 50; continue; }
                case 72:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).isInVirtualLayout();
                    if (i5 != 0) { block = 50; continue; }
                case 73:
                    if (i12 == 0) { block = 50; continue; }
                case 74:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).isInHorizontalChain();
                    if (i5 != 0) { block = 50; continue; }
                case 75:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveHorizontalMatchConstraint(i8, o0, o1, o6, i2);
                    block = 50; continue;
                case 76:
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).isMeasureRequested();
                    if (i11 == 0) { block = 78; continue; }
                case 77:
                    block = 50; continue;
                case 78:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mLeft;
                    if (o5 != o11) { block = 81; continue; }
                case 79:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).mTarget;
                    if (o13 != null) { block = 81; continue; }
                case 80:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).getMargin();
                    i5 = i5 + i7;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getWidth();
                    i11 = i11 + i5;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setFinalHorizontal(i5, i11);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i8, o6, o1, i2);
                    block = 50; continue;
                case 81:
                    o13 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    if (o5 != o13) { block = 84; continue; }
                case 82:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mTarget;
                    if (o5 != null) { block = 84; continue; }
                case 83:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o13).getMargin();
                    i5 = i7 - i5;
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getWidth();
                    i11 = i5 - i11;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).setFinalHorizontal(i11, i5);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i8, o6, o1, i2);
                    block = 50; continue;
                case 84:
                    if (i12 == 0) { block = 50; continue; }
                case 85:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).isInHorizontalChain();
                    if (i5 != 0) { block = 50; continue; }
                case 86:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveHorizontalCenterConstraints(i8, o1, o6, i2);
                    block = 50; continue;
                case 87:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).markHorizontalSolvingPassDone();
                    return;
            }
        }
    }

    /** ls(I)Ljava/lang/String; */
    public static Object ls(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg1) { block = 3; continue; }
                case 2:
                    o2 = "  ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "+-(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ") ";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
            }
        }
    }

    /** solveBarrier(ILandroidx/constraintlayout/core/widgets/Barrier;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;IZ)V */
    public static void solveBarrier(int arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg2).allSolved();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg4 != 0) { block = 3; continue; }
                case 2:
                    arg1 = arg1 + 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(arg1, arg2, arg3, arg5);
                    block = 4; continue;
                case 3:
                    arg1 = arg1 + 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(arg1, arg2, arg3);
                case 4:
                    return;
            }
        }
    }

    /** solveChain(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/LinearSystem;IILandroidx/constraintlayout/core/widgets/ChainHead;ZZZ)Z */
    public static int solveChain(Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o13 = null, o16 = null, o17 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg8 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg3 != 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedHorizontally();
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedVertically();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).isRtl();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ChainHead) arg5).getFirst();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ChainHead) arg5).getLast();
                    o4 = ((api.androidx.constraintlayout.core.widgets.ChainHead) arg5).getFirstVisibleWidget();
                    o5 = ((api.androidx.constraintlayout.core.widgets.ChainHead) arg5).getLastVisibleWidget();
                    o6 = ((api.androidx.constraintlayout.core.widgets.ChainHead) arg5).getHead();
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o7 = ((Object[]) o7)[arg4];
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mListAnchors;
                    i8 = arg4 + 1;
                    o3 = ((Object[]) o3)[i8];
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o9 == null) { block = 92; continue; }
                case 8:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    if (o10 != null) { block = 10; continue; }
                case 9:
                    block = 92; continue;
                case 10:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).hasFinalValue();
                    if (i9 == 0) { block = 92; continue; }
                case 11:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).hasFinalValue();
                    if (i9 != 0) { block = 13; continue; }
                case 12:
                    block = 92; continue;
                case 13:
                    if (o4 == null) { block = 92; continue; }
                case 14:
                    if (o5 != null) { block = 16; continue; }
                case 15:
                    block = 92; continue;
                case 16:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).getFinalValue();
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mListAnchors;
                    o9 = ((Object[]) o9)[arg4];
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).getMargin();
                    i7 = i7 + i9;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mTarget;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getFinalValue();
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mListAnchors;
                    o9 = ((Object[]) o9)[i8];
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).getMargin();
                    i3 = i3 - i9;
                    i9 = i3 - i7;
                    if (i9 > 0) { block = 18; continue; }
                case 17:
                    return i0;
                case 18:
                    o10 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o10).$init();
                    i11 = i0;
                    i12 = i11;
                    i14 = i12;
                    i15 = i14;
                    o13 = o2;
                case 19:
                    i17 = 0;
                    o17 = null;
                    i0 = 1;
                    if (i11 != 0) { block = 42; continue; }
                case 20:
                    i18 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i0, o13);
                    if (i18 != 0) { block = 22; continue; }
                case 21:
                    i16 = 0;
                    o16 = null;
                    return i16;
                case 22:
                    i16 = 0;
                    o16 = null;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListDimensionBehaviors;
                    o0 = ((Object[]) o0)[arg3];
                    o18 = o2;
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o2) { block = 24; continue; }
                case 23:
                    return i16;
                case 24:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).isMeasureRequested();
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    i2 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    i19 = i11;
                    i11 = 1;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i11, o13, o0, o10, i2);
                    block = 27; continue;
                case 26:
                    i19 = i11;
                case 27:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    i15 = i15 + i0;
                    if (arg3 != 0) { block = 30; continue; }
                case 28:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getWidth();
                case 29:
                    i15 = i15 + i0;
                    block = 31; continue;
                case 30:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getHeight();
                    block = 29; continue;
                case 31:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o0 = ((Object[]) o0)[i8];
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    i15 = i15 + i0;
                    i14 = i14 + 1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).getVisibility();
                    i2 = 8;
                    if (i0 == i2) { block = 33; continue; }
                case 32:
                    i12 = i12 + 1;
                case 33:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o0 = ((Object[]) o0)[i8];
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 == null) { block = 38; continue; }
                case 34:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o2 = ((Object[]) o2)[arg4];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 == null) { block = 38; continue; }
                case 35:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mOwner;
                    if (o2 == o13) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    o17 = o0;
                case 38:
                    if (o17 == null) { block = 40; continue; }
                case 39:
                    o13 = o17;
                    i11 = i19;
                    block = 41; continue;
                case 40:
                    i11 = 1;
                case 41:
                    o2 = o18;
                    block = 19; continue;
                case 42:
                    o18 = o2;
                    if (i12 != 0) { block = 44; continue; }
                case 43:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 44:
                    i0 = 0;
                    o0 = null;
                    if (i12 == i14) { block = 46; continue; }
                case 45:
                    return i0;
                case 46:
                    if (i9 >= i15) { block = 48; continue; }
                case 47:
                    return i0;
                case 48:
                    i9 = i9 - i15;
                    i0 = 2;
                    if (arg6 == 0) { block = 51; continue; }
                case 49:
                    i2 = i12 + 1;
                    i9 = i9 / i2;
                case 50:
                    i2 = 1;
                    block = 54; continue;
                case 51:
                    if (arg7 == 0) { block = 50; continue; }
                case 52:
                    if (i12 <= i0) { block = 50; continue; }
                case 53:
                    i9 = i9 / i12;
                    i2 = 1;
                    i9 = i9 - i2;
                case 54:
                    if (i12 != i2) { block = 62; continue; }
                case 55:
                    if (arg3 != 0) { block = 57; continue; }
                case 56:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getHorizontalBiasPercent());
                    block = 58; continue;
                case 57:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getVerticalBiasPercent());
                case 58:
                    i2 = 0x3f000000;
                    i3 = Float.floatToRawIntBits((float) i7);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits((float) i9);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i3);
                    if (arg3 != 0) { block = 60; continue; }
                case 59:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getWidth();
                    i2 = i2 + i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setFinalHorizontal(i0, i2);
                    block = 61; continue;
                case 60:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getHeight();
                    i2 = i2 + i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setFinalVertical(i0, i2);
                case 61:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    i2 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o4, o0, i1);
                    return i2;
                case 62:
                    if (arg6 == 0) { block = 83; continue; }
                case 63:
                    i7 = i7 + i9;
                    o0 = o18;
                    i3 = 0;
                    o3 = null;
                case 64:
                    if (i3 != 0) { block = 91; continue; }
                case 65:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVisibility();
                    i5 = 8;
                    if (i4 != i5) { block = 70; continue; }
                case 66:
                    if (arg3 != 0) { block = 68; continue; }
                case 67:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setFinalHorizontal(i7, i7);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o0, o4, i1);
                    block = 69; continue;
                case 68:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setFinalVertical(i7, i7);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i2, o0, o4);
                case 69:
                    o2 = arg2;
                    i4 = 0;
                    o4 = null;
                    block = 75; continue;
                case 70:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o2 = ((Object[]) o2)[arg4];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i7 = i7 + i2;
                    if (arg3 != 0) { block = 73; continue; }
                case 71:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                    i2 = i2 + i7;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setFinalHorizontal(i7, i2);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    i4 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i4, o0, o2, i1);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                case 72:
                    i7 = i7 + i2;
                    block = 74; continue;
                case 73:
                    i4 = 1;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHeight();
                    i2 = i2 + i7;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setFinalVertical(i7, i2);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i4, o0, o2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getHeight();
                    block = 72; continue;
                case 74:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o2 = ((Object[]) o2)[i8];
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i7 = i7 + i2;
                    i7 = i7 + i9;
                    block = 69; continue;
                case 75:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).addToSolver(o2, i4);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o4 = ((Object[]) o4)[i8];
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mTarget;
                    if (o4 == null) { block = 78; continue; }
                case 76:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mOwner;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mListAnchors;
                    o6 = ((Object[]) o6)[arg4];
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 78; continue; }
                case 77:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mOwner;
                    if (o6 == o0) { block = 79; continue; }
                case 78:
                    o4 = o17;
                case 79:
                    if (o4 == null) { block = 81; continue; }
                case 80:
                    o0 = o4;
                    block = 82; continue;
                case 81:
                    i3 = 1;
                case 82:
                    i2 = 1;
                    block = 64; continue;
                case 83:
                    if (arg7 == 0) { block = 90; continue; }
                case 84:
                    if (i12 != i0) { block = 89; continue; }
                case 85:
                    if (arg3 != 0) { block = 87; continue; }
                case 86:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getWidth();
                    i0 = i0 + i7;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setFinalHorizontal(i7, i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getWidth();
                    i0 = i3 - i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).setFinalHorizontal(i0, i3);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    i2 = 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o4, o0, i1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o5, o0, i1);
                    block = 88; continue;
                case 87:
                    i2 = 1;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getHeight();
                    i0 = i0 + i7;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setFinalVertical(i7, i0);
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).getHeight();
                    i0 = i3 - i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).setFinalVertical(i0, i3);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i2, o4, o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).getMeasurer();
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i2, o5, o0);
                case 88:
                    return i2;
                case 89:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 90:
                    i2 = 1;
                case 91:
                    return i2;
                case 92:
                    return i0;
            }
        }
    }

    /** solveHorizontalCenterConstraints(ILandroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Z)V */
    public static void solveHorizontalCenterConstraints(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getHorizontalBiasPercent());
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mLeft;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mRight;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mLeft;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i3 = i3 + i1;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mRight;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    i4 = i2 - i4;
                    i5 = 0x3f000000;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i0 = i5;
                    block = 3; continue;
                case 2:
                    i1 = i3;
                    i2 = i4;
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getWidth();
                    i4 = i2 - i1;
                    i4 = i4 - i3;
                    if (i1 <= i2) { block = 5; continue; }
                case 4:
                    i4 = i1 - i2;
                    i4 = i4 - i3;
                case 5:
                    if (i4 <= 0) { block = 8; continue; }
                case 6:
                    i4 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i5));
                case 7:
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 9; continue;
                case 8:
                    i4 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    block = 7; continue;
                case 9:
                    i0 = i0 + i1;
                    i4 = i0 + i3;
                    if (i1 <= i2) { block = 11; continue; }
                case 10:
                    i4 = i0 - i3;
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).setFinalHorizontal(i0, i4);
                    arg1 = arg1 + 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(arg1, arg3, arg2, arg4);
                    return;
            }
        }
    }

    /** solveHorizontalMatchConstraint(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Z)V */
    public static void solveHorizontalMatchConstraint(int arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getHorizontalBiasPercent());
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mLeft;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mLeft;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i1 = i1 + i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mRight;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mRight;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i2 = i2 - i3;
                    if (i2 < i1) { block = 12; continue; }
                case 1:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getWidth();
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getVisibility();
                    i5 = 8;
                    i6 = 0x3f000000;
                    if (i4 == i5) { block = 11; continue; }
                case 2:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mMatchConstraintDefaultWidth;
                    i5 = 2;
                    if (i4 != i5) { block = 7; continue; }
                case 3:
                    i3 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getWidth();
                    block = 6; continue;
                case 5:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getParent();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getWidth();
                case 6:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getHorizontalBiasPercent());
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(iA1));
                    i3 = (int) Float.intBitsToFloat(i3);
                    block = 9; continue;
                case 7:
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    i3 = i2 - i1;
                case 9:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mMatchConstraintMinWidth;
                    i3 = api.java.lang.Math.max(iA1, i3);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mMatchConstraintMaxWidth;
                    if (iA1 <= 0) { block = 11; continue; }
                case 10:
                    i3 = api.java.lang.Math.min(iA1, i3);
                case 11:
                    i2 = i2 - i1;
                    i2 = i2 - i3;
                    iA1 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i6));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    i1 = i1 + iA1;
                    i3 = i3 + i1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).setFinalHorizontal(i1, i3);
                    arg1 = arg1 + 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(arg1, arg4, arg3, arg5);
                case 12:
                    return;
            }
        }
    }

    /** solveVerticalCenterConstraints(ILandroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void solveVerticalCenterConstraints(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getVerticalBiasPercent());
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mTop;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mBottom;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mTop;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i3 = i3 + i1;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).mBottom;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    i4 = i2 - i4;
                    i5 = 0x3f000000;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i0 = i5;
                    block = 3; continue;
                case 2:
                    i1 = i3;
                    i2 = i4;
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).getHeight();
                    i4 = i2 - i1;
                    i4 = i4 - i3;
                    if (i1 <= i2) { block = 5; continue; }
                case 4:
                    i4 = i1 - i2;
                    i4 = i4 - i3;
                case 5:
                    if (i4 <= 0) { block = 8; continue; }
                case 6:
                    i4 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i5));
                case 7:
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 9; continue;
                case 8:
                    i4 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    block = 7; continue;
                case 9:
                    i4 = i1 + i0;
                    i5 = i4 + i3;
                    if (i1 <= i2) { block = 11; continue; }
                case 10:
                    i4 = i1 - i0;
                    i5 = i4 - i3;
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg3).setFinalVertical(i4, i5);
                    arg1 = arg1 + 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(arg1, arg3, arg2);
                    return;
            }
        }
    }

    /** solveVerticalMatchConstraint(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void solveVerticalMatchConstraint(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getVerticalBiasPercent());
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mTop;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getFinalValue();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mTop;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getMargin();
                    i1 = i1 + i2;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mBottom;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mBottom;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i2 = i2 - i3;
                    if (i2 < i1) { block = 12; continue; }
                case 1:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getHeight();
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).getVisibility();
                    i5 = 8;
                    i6 = 0x3f000000;
                    if (i4 == i5) { block = 11; continue; }
                case 2:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mMatchConstraintDefaultHeight;
                    i5 = 2;
                    if (i4 != i5) { block = 7; continue; }
                case 3:
                    i3 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHeight();
                    block = 6; continue;
                case 5:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getParent();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getHeight();
                case 6:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i6));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(iA1));
                    i3 = (int) Float.intBitsToFloat(i3);
                    block = 9; continue;
                case 7:
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    i3 = i2 - i1;
                case 9:
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mMatchConstraintMinHeight;
                    i3 = api.java.lang.Math.max(iA1, i3);
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).mMatchConstraintMaxHeight;
                    if (iA1 <= 0) { block = 11; continue; }
                case 10:
                    i3 = api.java.lang.Math.min(iA1, i3);
                case 11:
                    i2 = i2 - i1;
                    i2 = i2 - i3;
                    iA1 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i6));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    i1 = i1 + iA1;
                    i3 = i3 + i1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg4).setFinalVertical(i1, i3);
                    arg1 = arg1 + 1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(arg1, arg4, arg3);
                case 12:
                    return;
            }
        }
    }

    /** solvingPass(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;)V */
    public static void solvingPass(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHorizontalDimensionBehaviour();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVerticalDimensionBehaviour();
                    i2 = 0;
                    o2 = null;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.hcount = i2;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.vcount = i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).resetFinalResolution();
                    o3 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    i4 = ((api.java.util.ArrayList) o3).size();
                    i5 = i2;
                case 1:
                    if (i5 >= i4) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.ArrayList) o3).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).resetFinalResolution();
                    i5 = i5 + 1;
                    block = 1; continue;
                case 3:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).isRtl();
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o0 != o6) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setFinalHorizontal(i2, i0);
                    block = 6; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setFinalLeft(i2);
                case 6:
                    i0 = i2;
                    i6 = i0;
                    i7 = i6;
                case 7:
                    i8 = 0x3f000000;
                    i9 = -1;
                    i10 = 1;
                    if (i0 >= i4) { block = 22; continue; }
                case 8:
                    o11 = ((api.java.util.ArrayList) o3).get(i0);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i12 == 0) { block = 18; continue; }
                case 9:
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i12 = ((api.androidx.constraintlayout.core.widgets.Guideline) o11).getOrientation();
                    if (i12 != i10) { block = 21; continue; }
                case 10:
                    i6 = ((api.androidx.constraintlayout.core.widgets.Guideline) o11).getRelativeBegin();
                    if (i6 == i9) { block = 12; continue; }
                case 11:
                    i6 = ((api.androidx.constraintlayout.core.widgets.Guideline) o11).getRelativeBegin();
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o11).setFinalValue(i6);
                    block = 17; continue;
                case 12:
                    i6 = ((api.androidx.constraintlayout.core.widgets.Guideline) o11).getRelativeEnd();
                    if (i6 == i9) { block = 15; continue; }
                case 13:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedHorizontally();
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i8 = ((api.androidx.constraintlayout.core.widgets.Guideline) o11).getRelativeEnd();
                    i6 = i6 - i8;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o11).setFinalValue(i6);
                    block = 17; continue;
                case 15:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedHorizontally();
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) o11).getRelativePercent());
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
                    i9 = Float.floatToRawIntBits((float) i9);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i8));
                    i6 = (int) Float.intBitsToFloat(i6);
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o11).setFinalValue(i6);
                case 17:
                    i6 = i10;
                    block = 21; continue;
                case 18:
                    i8 = (o11 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i8 == 0) { block = 21; continue; }
                case 19:
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i8 = ((api.androidx.constraintlayout.core.widgets.Barrier) o11).getOrientation();
                    if (i8 != 0) { block = 21; continue; }
                case 20:
                    i7 = i10;
                case 21:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 22:
                    if (i6 == 0) { block = 29; continue; }
                case 23:
                    i0 = i2;
                case 24:
                    if (i0 >= i4) { block = 29; continue; }
                case 25:
                    o6 = ((api.java.util.ArrayList) o3).get(i0);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i11 = (o6 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i11 == 0) { block = 28; continue; }
                case 26:
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i11 = ((api.androidx.constraintlayout.core.widgets.Guideline) o6).getOrientation();
                    if (i11 != i10) { block = 28; continue; }
                case 27:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o6, arg2, i5);
                case 28:
                    i0 = i0 + 1;
                    block = 24; continue;
                case 29:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, arg1, arg2, i5);
                    if (i7 == 0) { block = 36; continue; }
                case 30:
                    i0 = i2;
                case 31:
                    if (i0 >= i4) { block = 36; continue; }
                case 32:
                    o6 = ((api.java.util.ArrayList) o3).get(i0);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i7 = (o6 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i7 == 0) { block = 35; continue; }
                case 33:
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) o6).getOrientation();
                    if (i7 != 0) { block = 35; continue; }
                case 34:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveBarrier(i2, o6, arg2, i2, i5);
                case 35:
                    i0 = i0 + 1;
                    block = 31; continue;
                case 36:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o1 != o0) { block = 38; continue; }
                case 37:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setFinalVertical(i2, i0);
                    block = 39; continue;
                case 38:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setFinalTop(i2);
                case 39:
                    i0 = i2;
                    i1 = i0;
                    i6 = i1;
                case 40:
                    if (i0 >= i4) { block = 55; continue; }
                case 41:
                    o7 = ((api.java.util.ArrayList) o3).get(i0);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i11 = (o7 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i11 == 0) { block = 51; continue; }
                case 42:
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i11 = ((api.androidx.constraintlayout.core.widgets.Guideline) o7).getOrientation();
                    if (i11 != 0) { block = 54; continue; }
                case 43:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) o7).getRelativeBegin();
                    if (i1 == i9) { block = 45; continue; }
                case 44:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) o7).getRelativeBegin();
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o7).setFinalValue(i1);
                    block = 50; continue;
                case 45:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) o7).getRelativeEnd();
                    if (i1 == i9) { block = 48; continue; }
                case 46:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedVertically();
                    if (i1 == 0) { block = 48; continue; }
                case 47:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i11 = ((api.androidx.constraintlayout.core.widgets.Guideline) o7).getRelativeEnd();
                    i1 = i1 - i11;
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o7).setFinalValue(i1);
                    block = 50; continue;
                case 48:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).isResolvedVertically();
                    if (i1 == 0) { block = 50; continue; }
                case 49:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.Guideline) o7).getRelativePercent());
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
                    i11 = Float.floatToRawIntBits((float) i11);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i11));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i8));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.core.widgets.Guideline) o7).setFinalValue(i1);
                case 50:
                    i1 = i10;
                    block = 54; continue;
                case 51:
                    i11 = (o7 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i11 == 0) { block = 54; continue; }
                case 52:
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) o7).getOrientation();
                    if (i7 != i10) { block = 54; continue; }
                case 53:
                    i6 = i10;
                case 54:
                    i0 = i0 + 1;
                    block = 40; continue;
                case 55:
                    if (i1 == 0) { block = 62; continue; }
                case 56:
                    i0 = i2;
                case 57:
                    if (i0 >= i4) { block = 62; continue; }
                case 58:
                    o1 = ((api.java.util.ArrayList) o3).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i7 = (o1 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i7 == 0) { block = 61; continue; }
                case 59:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i7 = ((api.androidx.constraintlayout.core.widgets.Guideline) o1).getOrientation();
                    if (i7 != 0) { block = 61; continue; }
                case 60:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i10, o1, arg2);
                case 61:
                    i0 = i0 + 1;
                    block = 57; continue;
                case 62:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i2, arg1, arg2);
                    if (i6 == 0) { block = 69; continue; }
                case 63:
                    iA0 = i2;
                case 64:
                    if (iA0 >= i4) { block = 69; continue; }
                case 65:
                    o0 = ((api.java.util.ArrayList) o3).get(iA0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Barrier ? 1 : 0);
                    if (i1 == 0) { block = 68; continue; }
                case 66:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.Barrier.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.Barrier) o0).getOrientation();
                    if (i1 != i10) { block = 68; continue; }
                case 67:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveBarrier(i2, o0, arg2, i10, i5);
                case 68:
                    iA0 = iA0 + 1;
                    block = 64; continue;
                case 69:
                    iA0 = i2;
                case 70:
                    if (iA0 >= i4) { block = 79; continue; }
                case 71:
                    o0 = ((api.java.util.ArrayList) o3).get(iA0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).isMeasureRequested();
                    if (i1 == 0) { block = 78; continue; }
                case 72:
                    i1 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i2, o0);
                    if (i1 == 0) { block = 78; continue; }
                case 73:
                    o1 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.measure;
                    i6 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i2, o0, arg2, o1, i6);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i1 == 0) { block = 77; continue; }
                case 74:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.Guideline.class);
                    i1 = ((api.androidx.constraintlayout.core.widgets.Guideline) o1).getOrientation();
                    if (i1 != 0) { block = 76; continue; }
                case 75:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i2, o0, arg2);
                    block = 78; continue;
                case 76:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o0, arg2, i5);
                    block = 78; continue;
                case 77:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.horizontalSolvingPass(i2, o0, arg2, i5);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i2, o0, arg2);
                case 78:
                    iA0 = iA0 + 1;
                    block = 70; continue;
                case 79:
                    return;
            }
        }
    }

    /** verticalSolvingPass(ILandroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;)V */
    public static void verticalSolvingPass(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isVerticalSolvingPassDone();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.vcount;
                    i1 = 1;
                    i0 = i0 + i1;
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.vcount = i0;
                    i0 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).isMeasureRequested();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = arg1 + 1;
                    i2 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i0, arg2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o2).$init();
                    i3 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i0, arg2, arg3, o2, i3);
                case 6:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(o0);
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(o2);
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getFinalValue();
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getDependents();
                    i6 = 0;
                    o6 = null;
                    i7 = 8;
                    if (o5 == null) { block = 44; continue; }
                case 7:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasFinalValue();
                    if (i5 == 0) { block = 44; continue; }
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getDependents();
                    o0 = ((api.java.util.HashSet) o0).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 44; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    i9 = arg1 + 1;
                    i10 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i9, o8);
                    i11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).isMeasureRequested();
                    if (i11 == 0) { block = 13; continue; }
                case 11:
                    if (i10 == 0) { block = 13; continue; }
                case 12:
                    o11 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o11).$init();
                    i12 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i9, o8, arg3, o11, i12);
                case 13:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getVerticalDimensionBehaviour();
                    o12 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o11 != o12) { block = 32; continue; }
                case 14:
                    if (i10 == 0) { block = 16; continue; }
                case 15:
                    block = 32; continue;
                case 16:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getVerticalDimensionBehaviour();
                    if (o10 != o12) { block = 9; continue; }
                case 17:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mMatchConstraintMaxHeight;
                    if (i10 < 0) { block = 9; continue; }
                case 18:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mMatchConstraintMinHeight;
                    if (i10 < 0) { block = 9; continue; }
                case 19:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getVisibility();
                    if (i10 == i7) { block = 22; continue; }
                case 20:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mMatchConstraintDefaultHeight;
                    if (i10 != 0) { block = 9; continue; }
                case 21:
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getDimensionRatio());
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(i6));
                    if (i10 != 0) { block = 9; continue; }
                case 22:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).isInVerticalChain();
                    if (i10 != 0) { block = 9; continue; }
                case 23:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).isInVirtualLayout();
                    if (i10 != 0) { block = 9; continue; }
                case 24:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    if (o5 != o10) { block = 27; continue; }
                case 25:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).mTarget;
                    if (o10 == null) { block = 27; continue; }
                case 26:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).hasFinalValue();
                    if (i10 != 0) { block = 30; continue; }
                case 27:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    if (o5 != o10) { block = 9; continue; }
                case 28:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 == null) { block = 9; continue; }
                case 29:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).hasFinalValue();
                    if (i5 == 0) { block = 9; continue; }
                case 30:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).isInVerticalChain();
                    if (i5 != 0) { block = 9; continue; }
                case 31:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveVerticalMatchConstraint(i9, arg2, arg3, o8);
                    block = 9; continue;
                case 32:
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).isMeasureRequested();
                    if (i10 == 0) { block = 34; continue; }
                case 33:
                    block = 9; continue;
                case 34:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mTop;
                    if (o5 != o10) { block = 37; continue; }
                case 35:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mTarget;
                    if (o11 != null) { block = 37; continue; }
                case 36:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i5 = i5 + i3;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getHeight();
                    i10 = i10 + i5;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).setFinalVertical(i5, i10);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i9, o8, arg3);
                    block = 9; continue;
                case 37:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mBottom;
                    if (o5 != o11) { block = 40; continue; }
                case 38:
                    o12 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mTarget;
                    if (o12 != null) { block = 40; continue; }
                case 39:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).getMargin();
                    i5 = i3 - i5;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getHeight();
                    i10 = i5 - i10;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).setFinalVertical(i10, i5);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i9, o8, arg3);
                    block = 9; continue;
                case 40:
                    if (o5 != o10) { block = 9; continue; }
                case 41:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mTarget;
                    if (o5 == null) { block = 9; continue; }
                case 42:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).hasFinalValue();
                    if (i5 == 0) { block = 9; continue; }
                case 43:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveVerticalCenterConstraints(i9, arg3, o8);
                    block = 9; continue;
                case 44:
                    i0 = (arg2 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    return;
                case 46:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getDependents();
                    if (o0 == null) { block = 86; continue; }
                case 47:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).hasFinalValue();
                    if (i0 == 0) { block = 86; continue; }
                case 48:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getDependents();
                    o0 = ((api.java.util.HashSet) o0).iterator();
                case 49:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 86; continue; }
                case 50:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mOwner;
                    i5 = arg1 + 1;
                    i8 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i5, o3);
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isMeasureRequested();
                    if (i9 == 0) { block = 53; continue; }
                case 51:
                    if (i8 == 0) { block = 53; continue; }
                case 52:
                    o9 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o9).$init();
                    i10 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i5, o3, arg3, o9, i10);
                case 53:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mTop;
                    if (o2 != o9) { block = 56; continue; }
                case 54:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mBottom;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).mTarget;
                    if (o9 == null) { block = 56; continue; }
                case 55:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).hasFinalValue();
                    if (i9 != 0) { block = 59; continue; }
                case 56:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mBottom;
                    if (o2 != o9) { block = 60; continue; }
                case 57:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mTop;
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).mTarget;
                    if (o9 == null) { block = 60; continue; }
                case 58:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o9).hasFinalValue();
                    if (i9 == 0) { block = 60; continue; }
                case 59:
                    i9 = i1;
                    block = 61; continue;
                case 60:
                    i9 = 0;
                    o9 = null;
                case 61:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalDimensionBehaviour();
                    o11 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o10 != o11) { block = 75; continue; }
                case 62:
                    if (i8 == 0) { block = 64; continue; }
                case 63:
                    block = 75; continue;
                case 64:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVerticalDimensionBehaviour();
                    if (o2 != o11) { block = 49; continue; }
                case 65:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintMaxHeight;
                    if (i2 < 0) { block = 49; continue; }
                case 66:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintMinHeight;
                    if (i2 < 0) { block = 49; continue; }
                case 67:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getVisibility();
                    if (i2 == i7) { block = 70; continue; }
                case 68:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mMatchConstraintDefaultHeight;
                    if (i2 != 0) { block = 49; continue; }
                case 69:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getDimensionRatio());
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6));
                    if (i2 != 0) { block = 49; continue; }
                case 70:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isInVerticalChain();
                    if (i2 != 0) { block = 49; continue; }
                case 71:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isInVirtualLayout();
                    if (i2 != 0) { block = 49; continue; }
                case 72:
                    if (i9 == 0) { block = 49; continue; }
                case 73:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isInVerticalChain();
                    if (i2 != 0) { block = 49; continue; }
                case 74:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveVerticalMatchConstraint(i5, arg2, arg3, o3);
                    block = 49; continue;
                case 75:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isMeasureRequested();
                    if (i8 == 0) { block = 77; continue; }
                case 76:
                    block = 49; continue;
                case 77:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mTop;
                    if (o2 != o8) { block = 80; continue; }
                case 78:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mBottom;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).mTarget;
                    if (o10 != null) { block = 80; continue; }
                case 79:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).getMargin();
                    i2 = i2 + i4;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHeight();
                    i8 = i8 + i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setFinalVertical(i2, i8);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i5, o3, arg3);
                    block = 49; continue;
                case 80:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).mBottom;
                    if (o2 != o10) { block = 83; continue; }
                case 81:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mTarget;
                    if (o2 != null) { block = 83; continue; }
                case 82:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i2 = i4 - i2;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getHeight();
                    i8 = i2 - i8;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).setFinalVertical(i8, i2);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i5, o3, arg3);
                    block = 49; continue;
                case 83:
                    if (i9 == 0) { block = 49; continue; }
                case 84:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).isInVerticalChain();
                    if (i2 != 0) { block = 49; continue; }
                case 85:
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.solveVerticalCenterConstraints(i5, arg3, o3);
                    block = 49; continue;
                case 86:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(o0);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getDependents();
                    if (o2 == null) { block = 99; continue; }
                case 87:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).hasFinalValue();
                    if (i2 == 0) { block = 99; continue; }
                case 88:
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getFinalValue();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getDependents();
                    o0 = ((api.java.util.HashSet) o0).iterator();
                case 89:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 99; continue; }
                case 90:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mOwner;
                    i5 = arg1 + 1;
                    i6 = api.androidx.constraintlayout.core.widgets.analyzer.Direct.canMeasure(i5, o4);
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).isMeasureRequested();
                    if (i7 == 0) { block = 93; continue; }
                case 91:
                    if (i6 == 0) { block = 93; continue; }
                case 92:
                    o7 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.$allocate();
                    ((api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure) o7).$init();
                    i8 = api.androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure.SELF_DIMENSIONS;
                    api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer.measure(i5, o4, arg3, o7, i8);
                case 93:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getVerticalDimensionBehaviour();
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o7 != o8) { block = 95; continue; }
                case 94:
                    if (i6 == 0) { block = 89; continue; }
                case 95:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).isMeasureRequested();
                    if (i6 == 0) { block = 97; continue; }
                case 96:
                    block = 89; continue;
                case 97:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).mBaseline;
                    if (o3 != o6) { block = 89; continue; }
                case 98:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i3 = i3 + i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).setFinalBaseline(i3);
                    api.androidx.constraintlayout.core.widgets.analyzer.Direct.verticalSolvingPass(i5, o4, arg3);
                    block = 89; continue;
                case 99:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).markVerticalSolvingPassDone();
                    return;
            }
        }
    }
}
