package lowered.androidx.constraintlayout.core.widgets;

/** Barrier.java (androidx.constraintlayout.core.widgets.Barrier) */
public final class Barrier {
    public static final int BOTTOM = 3;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int TOP = 2;
    public static final boolean USE_RELAX_GONE = false;
    public static final boolean USE_RESOLUTION = true;
    public boolean mAllowsGoneWidget;
    public int mBarrierType;
    public int mMargin;
    public boolean resolved;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType = i0;
        i1 = 1;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget = i1;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin = i0;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved = i0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType = i0;
        i1 = 1;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget = i1;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin = i0;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setDebugName(arg1);
        return;
    }

    /** addToSolver(Landroidx/constraintlayout/core/LinearSystem;Z)V */
    public static void addToSolver(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    i1 = 0;
                    o1 = null;
                    ((Object[]) oA2)[i1] = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i2 = 2;
                    ((Object[]) oA2)[i2] = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    i3 = 1;
                    ((Object[]) oA2)[i3] = o0;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    i4 = 3;
                    ((Object[]) oA2)[i4] = o0;
                    arg2 = i1;
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mListAnchors;
                    i5 = java.lang.reflect.Array.getLength(o0);
                    if (arg2 >= i5) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) o0)[arg2];
                    o5 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable = o5;
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (arg2 < 0) { block = 83; continue; }
                case 4:
                    i5 = 4;
                    if (arg2 >= i5) { block = 83; continue; }
                case 5:
                    oA2 = ((Object[]) o0)[arg2];
                    i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved;
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.Barrier) self).allSolved();
                case 7:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved;
                    if (i0 == 0) { block = 16; continue; }
                case 8:
                    ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved = i1;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (arg2 == 0) { block = 14; continue; }
                case 9:
                    if (arg2 != i3) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    if (arg2 == i2) { block = 13; continue; }
                case 12:
                    if (arg2 != i4) { block = 15; continue; }
                case 13:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, i0);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mY;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, i0);
                    block = 15; continue;
                case 14:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, i0);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mX;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, i0);
                case 15:
                    return;
                case 16:
                    i0 = i1;
                case 17:
                    i6 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i0 >= i6) { block = 34; continue; }
                case 18:
                    o6 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o6 = ((Object[]) o6)[i0];
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
                    if (i7 != 0) { block = 21; continue; }
                case 19:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).allowedInBarrier();
                    if (i7 != 0) { block = 21; continue; }
                case 20:
                    block = 33; continue;
                case 21:
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i7 == 0) { block = 23; continue; }
                case 22:
                    if (i7 != i3) { block = 27; continue; }
                case 23:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getHorizontalDimensionBehaviour();
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o7 != o8) { block = 27; continue; }
                case 24:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mLeft;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o7 == null) { block = 27; continue; }
                case 25:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mRight;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o7 == null) { block = 27; continue; }
                case 26:
                    i0 = i3;
                    block = 35; continue;
                case 27:
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i7 == i2) { block = 29; continue; }
                case 28:
                    if (i7 != i4) { block = 33; continue; }
                case 29:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).getVerticalDimensionBehaviour();
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o7 != o8) { block = 33; continue; }
                case 30:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mTop;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o7 == null) { block = 33; continue; }
                case 31:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mBottom;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o6 == null) { block = 33; continue; }
                case 32:
                    block = 26; continue;
                case 33:
                    i0 = i0 + 1;
                    block = 17; continue;
                case 34:
                    i0 = i1;
                case 35:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).hasCenteredDependents();
                    if (i6 != 0) { block = 39; continue; }
                case 36:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).hasCenteredDependents();
                    if (i6 == 0) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    i6 = i1;
                    block = 40; continue;
                case 39:
                    i6 = i3;
                case 40:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).hasCenteredDependents();
                    if (i7 != 0) { block = 44; continue; }
                case 41:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).hasCenteredDependents();
                    if (i7 == 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    i7 = i1;
                    block = 45; continue;
                case 44:
                    i7 = i3;
                case 45:
                    if (i0 != 0) { block = 55; continue; }
                case 46:
                    i8 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i8 != 0) { block = 48; continue; }
                case 47:
                    if (i6 != 0) { block = 54; continue; }
                case 48:
                    if (i8 != i2) { block = 50; continue; }
                case 49:
                    if (i7 != 0) { block = 54; continue; }
                case 50:
                    if (i8 != i3) { block = 52; continue; }
                case 51:
                    if (i6 != 0) { block = 54; continue; }
                case 52:
                    if (i8 != i4) { block = 55; continue; }
                case 53:
                    if (i7 == 0) { block = 55; continue; }
                case 54:
                    i6 = i3;
                    block = 56; continue;
                case 55:
                    i6 = i1;
                case 56:
                    if (i6 != 0) { block = 58; continue; }
                case 57:
                    i6 = i5;
                    block = 59; continue;
                case 58:
                    i6 = 5;
                case 59:
                    i7 = i1;
                case 60:
                    i8 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i7 >= i8) { block = 75; continue; }
                case 61:
                    o8 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o8 = ((Object[]) o8)[i7];
                    i9 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
                    if (i9 != 0) { block = 64; continue; }
                case 62:
                    i9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).allowedInBarrier();
                    if (i9 != 0) { block = 64; continue; }
                case 63:
                    block = 74; continue;
                case 64:
                    o9 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    i10 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    o9 = ((Object[]) o9)[i10];
                    o9 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createObjectVariable(o9);
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    i10 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    o8 = ((Object[]) o8)[i10];
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mSolverVariable = o9;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mTarget;
                    if (o11 == null) { block = 67; continue; }
                case 65:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mOwner;
                    if (o11 != self) { block = 67; continue; }
                case 66:
                    i8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mMargin;
                    block = 68; continue;
                case 67:
                    i8 = i1;
                case 68:
                    if (i10 == 0) { block = 72; continue; }
                case 69:
                    if (i10 != i2) { block = 71; continue; }
                case 70:
                    block = 72; continue;
                case 71:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin;
                    i11 = i11 + i8;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addGreaterBarrier(o10, o9, i11, i0);
                    block = 73; continue;
                case 72:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin;
                    i11 = i11 - i8;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addLowerBarrier(o10, o9, i11, i0);
                case 73:
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    i11 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin;
                    i11 = i11 + i8;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(o10, o9, i11, i6);
                case 74:
                    i7 = i7 + 1;
                    block = 60; continue;
                case 75:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    i0 = 8;
                    if (arg2 != 0) { block = 77; continue; }
                case 76:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o2, i1, i0);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i5);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i1);
                    block = 83; continue;
                case 77:
                    if (arg2 != i3) { block = 79; continue; }
                case 78:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mRight;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o2, i1, i0);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i5);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mLeft;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i1);
                    block = 83; continue;
                case 79:
                    if (arg2 != i2) { block = 81; continue; }
                case 80:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o2, i1, i0);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i5);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i1);
                    block = 83; continue;
                case 81:
                    if (arg2 != i4) { block = 83; continue; }
                case 82:
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mBottom;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o2, i1, i0);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i5);
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mTop;
                    oA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) oA2).mSolverVariable;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).addEquality(oA2, o0, i1, i1);
                case 83:
                    return;
            }
        }
    }

    /** allSolved()Z */
    public static int allSolved(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i3 = i0;
                    i2 = i1;
                case 1:
                    i4 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    i5 = 3;
                    i6 = 2;
                    if (i2 >= i4) { block = 14; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o4 = ((Object[]) o4)[i2];
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
                    if (i7 != 0) { block = 5; continue; }
                case 3:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).allowedInBarrier();
                    if (i7 != 0) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i7 == 0) { block = 7; continue; }
                case 6:
                    if (i7 != i0) { block = 9; continue; }
                case 7:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).isResolvedHorizontally();
                    if (i7 != 0) { block = 9; continue; }
                case 8:
                    i3 = i1;
                    block = 13; continue;
                case 9:
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i7 == i6) { block = 11; continue; }
                case 10:
                    if (i7 != i5) { block = 13; continue; }
                case 11:
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).isResolvedVertically();
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    block = 8; continue;
                case 13:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 14:
                    if (i3 == 0) { block = 46; continue; }
                case 15:
                    if (i4 <= 0) { block = 46; continue; }
                case 16:
                    i2 = i1;
                    i3 = i2;
                case 17:
                    i4 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i1 >= i4) { block = 40; continue; }
                case 18:
                    o4 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o4 = ((Object[]) o4)[i1];
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
                    if (i7 != 0) { block = 21; continue; }
                case 19:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).allowedInBarrier();
                    if (i7 != 0) { block = 21; continue; }
                case 20:
                    block = 39; continue;
                case 21:
                    if (i3 != 0) { block = 31; continue; }
                case 22:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    block = 30; continue;
                case 24:
                    if (i3 != i0) { block = 26; continue; }
                case 25:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    block = 30; continue;
                case 26:
                    if (i3 != i6) { block = 28; continue; }
                case 27:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                    block = 30; continue;
                case 28:
                    if (i3 != i5) { block = 30; continue; }
                case 29:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o2);
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getFinalValue();
                case 30:
                    i3 = i0;
                case 31:
                    i7 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i7 != 0) { block = 33; continue; }
                case 32:
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o7);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getFinalValue();
                    i2 = api.java.lang.Math.min(i2, i4);
                    block = 39; continue;
                case 33:
                    if (i7 != i0) { block = 35; continue; }
                case 34:
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o7);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getFinalValue();
                    i2 = api.java.lang.Math.max(i2, i4);
                    block = 39; continue;
                case 35:
                    if (i7 != i6) { block = 37; continue; }
                case 36:
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o7);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getFinalValue();
                    i2 = api.java.lang.Math.min(i2, i4);
                    block = 39; continue;
                case 37:
                    if (i7 != i5) { block = 39; continue; }
                case 38:
                    o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o4).getAnchor(o7);
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getFinalValue();
                    i2 = api.java.lang.Math.max(i2, i4);
                case 39:
                    i1 = i1 + 1;
                    block = 17; continue;
                case 40:
                    i1 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin;
                    i2 = i2 + i1;
                    i1 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i1 == 0) { block = 44; continue; }
                case 41:
                    if (i1 != i0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setFinalVertical(i2, i2);
                    block = 45; continue;
                case 44:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).setFinalHorizontal(i2, i2);
                case 45:
                    ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved = i0;
                    return i0;
                case 46:
                    return i1;
            }
        }
    }

    /** allowedInBarrier()Z */
    public static int allowedInBarrier(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** allowsGoneWidget()Z */
    public static int allowsGoneWidget(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
        return i0;
    }

    /** copy(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/util/HashMap;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).$parent$copy(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.Barrier.class);
        iA2 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).mBarrierType;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType = iA2;
        iA2 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).mAllowsGoneWidget;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget = iA2;
        iA1 = ((api.androidx.constraintlayout.core.widgets.Barrier) arg1).mMargin;
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin = iA1;
        return;
    }

    /** getAllowsGoneWidget()Z */
    public static int getAllowsGoneWidget(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
        return i0;
    }

    /** getBarrierType()I */
    public static int getBarrierType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
        return i0;
    }

    /** getMargin()I */
    public static int getMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin;
        return i0;
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i2 = 2;
                    if (i0 == i2) { block = 5; continue; }
                case 3:
                    i2 = 3;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    i0 = -1;
                    return i0;
                case 5:
                    return i1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isResolvedHorizontally()Z */
    public static int isResolvedHorizontally(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved;
        return i0;
    }

    /** isResolvedVertically()Z */
    public static int isResolvedVertically(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).resolved;
        return i0;
    }

    /** markWidgets()V */
    public static void markWidgets(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i1 >= i2) { block = 13; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o2 = ((Object[]) o2)[i1];
                    i3 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget;
                    if (i3 != 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).allowedInBarrier();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i3 = ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType;
                    i4 = 1;
                    if (i3 == 0) { block = 11; continue; }
                case 6:
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i5 = 2;
                    if (i3 == i5) { block = 10; continue; }
                case 9:
                    i5 = 3;
                    if (i3 != i5) { block = 12; continue; }
                case 10:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).setInBarrier(i4, i4);
                    block = 12; continue;
                case 11:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).setInBarrier(i0, i4);
                case 12:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 13:
                    return;
            }
        }
    }

    /** setAllowsGoneWidget(Z)V */
    public static void setAllowsGoneWidget(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mAllowsGoneWidget = arg1;
        return;
    }

    /** setBarrierType(I)V */
    public static void setBarrierType(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mBarrierType = arg1;
        return;
    }

    /** setMargin(I)V */
    public static void setMargin(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.Barrier) self).mMargin = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[Barrier] ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) self).getDebugName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " {";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgetsCount;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.widgets.HelperWidget) self).mWidgets;
                    o2 = ((Object[]) o2)[i1];
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 4:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getDebugName();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "}";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
