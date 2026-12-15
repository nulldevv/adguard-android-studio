package lowered.androidx.constraintlayout.core.widgets;

/** Chain.java (androidx.constraintlayout.core.widgets.Chain) */
public final class Chain {
    public static boolean DEBUG;
    public static boolean USE_CHAIN_OPTIMIZATION;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** applyChainConstraints(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/LinearSystem;IILandroidx/constraintlayout/core/widgets/ChainHead;)V */
    public static void applyChainConstraints(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o27 = null, o28 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i29 = 0, i30 = 0, i31 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o9 = arg2;
                    i10 = arg3;
                    o1 = arg5;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o1).mFirst;
                    o12 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o1).mLast;
                    o13 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o1).mFirstVisibleWidget;
                    o14 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o1).mLastVisibleWidget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o1).mHead;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ChainHead) o1).mTotalWeight);
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListDimensionBehaviors;
                    o4 = ((Object[]) o4)[i10];
                    o5 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    i15 = 1;
                    if (o4 != o5) { block = 2; continue; }
                case 1:
                    i4 = i15;
                    block = 3; continue;
                case 2:
                    i4 = 0;
                    o4 = null;
                case 3:
                    i5 = 2;
                    if (i10 != 0) { block = 14; continue; }
                case 4:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mHorizontalChainStyle;
                    if (i7 != 0) { block = 6; continue; }
                case 5:
                    i8 = i15;
                    block = 7; continue;
                case 6:
                    i8 = 0;
                    o8 = null;
                case 7:
                    if (i7 != i15) { block = 9; continue; }
                case 8:
                    i16 = i15;
                    block = 10; continue;
                case 9:
                    i16 = 0;
                    o16 = null;
                case 10:
                    if (i7 != i5) { block = 12; continue; }
                case 11:
                    i5 = i15;
                    block = 13; continue;
                case 12:
                    i5 = 0;
                    o5 = null;
                case 13:
                    i17 = i16;
                    i7 = 0;
                    o7 = null;
                    i16 = i8;
                    o8 = o11;
                    block = 22; continue;
                case 14:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mVerticalChainStyle;
                    if (i7 != 0) { block = 16; continue; }
                case 15:
                    i8 = i15;
                    block = 17; continue;
                case 16:
                    i8 = 0;
                    o8 = null;
                case 17:
                    if (i7 != i15) { block = 19; continue; }
                case 18:
                    i16 = i15;
                    block = 20; continue;
                case 19:
                    i16 = 0;
                    o16 = null;
                case 20:
                    if (i7 != i5) { block = 12; continue; }
                case 21:
                    block = 11; continue;
                case 22:
                    i21 = 0;
                    o21 = null;
                    if (i7 != 0) { block = 67; continue; }
                case 23:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    o6 = ((Object[]) o6)[arg4];
                    if (i5 == 0) { block = 25; continue; }
                case 24:
                    i19 = 1;
                    block = 26; continue;
                case 25:
                    i19 = 4;
                case 26:
                    i23 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).getMargin();
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListDimensionBehaviors;
                    o15 = ((Object[]) o15)[i10];
                    i25 = i3;
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o15 != o3) { block = 29; continue; }
                case 27:
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mResolvedMatchConstraintDefault;
                    i15 = ((int[]) o15)[i10];
                    if (i15 != 0) { block = 29; continue; }
                case 28:
                    i26 = i7;
                    i15 = 1;
                    block = 30; continue;
                case 29:
                    i26 = i7;
                    i15 = 0;
                    o15 = null;
                case 30:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o7 == null) { block = 33; continue; }
                case 31:
                    if (o8 == o11) { block = 33; continue; }
                case 32:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).getMargin();
                    i23 = i23 + i7;
                case 33:
                    i7 = i23;
                    if (i5 == 0) { block = 37; continue; }
                case 34:
                    if (o8 == o11) { block = 37; continue; }
                case 35:
                    if (o8 == o13) { block = 37; continue; }
                case 36:
                    o23 = o2;
                    i19 = 8;
                    block = 38; continue;
                case 37:
                    o23 = o2;
                case 38:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    if (o2 == null) { block = 51; continue; }
                case 39:
                    if (o8 != o13) { block = 41; continue; }
                case 40:
                    o27 = o11;
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    i1 = 6;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addGreaterThan(o11, o2, i7, i1);
                    block = 42; continue;
                case 41:
                    o27 = o11;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    i11 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addGreaterThan(o1, o2, i7, i11);
                case 42:
                    if (i15 == 0) { block = 45; continue; }
                case 43:
                    if (i5 != 0) { block = 45; continue; }
                case 44:
                    i19 = 5;
                case 45:
                    if (o8 != o13) { block = 49; continue; }
                case 46:
                    if (i5 == 0) { block = 49; continue; }
                case 47:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).isInBarrier(i10);
                    if (i1 == 0) { block = 49; continue; }
                case 48:
                    i1 = 5;
                    block = 50; continue;
                case 49:
                    i1 = i19;
                case 50:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mSolverVariable;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mTarget;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mSolverVariable;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o2, o6, i7, i1);
                    block = 52; continue;
                case 51:
                    o27 = o11;
                case 52:
                    if (i4 == 0) { block = 58; continue; }
                case 53:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).getVisibility();
                    i2 = 8;
                    if (i1 == i2) { block = 56; continue; }
                case 54:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListDimensionBehaviors;
                    o1 = ((Object[]) o1)[i10];
                    if (o1 != o3) { block = 56; continue; }
                case 55:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    i2 = arg4 + 1;
                    o2 = ((Object[]) o1)[i2];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    o1 = ((Object[]) o1)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    i3 = 0;
                    o3 = null;
                    i6 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addGreaterThan(o2, o1, i3, i6);
                    block = 57; continue;
                case 56:
                    i3 = 0;
                    o3 = null;
                case 57:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    o1 = ((Object[]) o1)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    o2 = ((Object[]) o2)[arg4];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    i6 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addGreaterThan(o1, o2, i3, i6);
                case 58:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    i2 = arg4 + 1;
                    o1 = ((Object[]) o1)[i2];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 == null) { block = 63; continue; }
                case 59:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mOwner;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o2 = ((Object[]) o2)[arg4];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 == null) { block = 63; continue; }
                case 60:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mOwner;
                    if (o2 == o8) { block = 62; continue; }
                case 61:
                    block = 63; continue;
                case 62:
                    o21 = o1;
                case 63:
                    if (o21 == null) { block = 65; continue; }
                case 64:
                    o8 = o21;
                    i7 = i26;
                    block = 66; continue;
                case 65:
                    i7 = 1;
                case 66:
                    o1 = arg5;
                    o2 = o23;
                    i3 = i25;
                    o11 = o27;
                    block = 22; continue;
                case 67:
                    o23 = o2;
                    i25 = i3;
                    o27 = o11;
                    if (o14 == null) { block = 78; continue; }
                case 68:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    i2 = arg4 + 1;
                    o1 = ((Object[]) o1)[i2];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o1 == null) { block = 78; continue; }
                case 69:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    o1 = ((Object[]) o1)[i2];
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListDimensionBehaviors;
                    o3 = ((Object[]) o3)[i10];
                    o6 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o3 != o6) { block = 74; continue; }
                case 70:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mResolvedMatchConstraintDefault;
                    i3 = ((int[]) o3)[i10];
                    if (i3 != 0) { block = 74; continue; }
                case 71:
                    if (i5 != 0) { block = 74; continue; }
                case 72:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mOwner;
                    if (o6 != o0) { block = 74; continue; }
                case 73:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mSolverVariable;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i7 = -i7;
                    i8 = 5;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o6, o3, i7, i8);
                    block = 77; continue;
                case 74:
                    i8 = 5;
                    if (i5 == 0) { block = 77; continue; }
                case 75:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mOwner;
                    if (o6 != o0) { block = 77; continue; }
                case 76:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).mSolverVariable;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i7 = -i7;
                    i11 = 4;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o6, o3, i7, i11);
                case 77:
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    o2 = ((Object[]) o6)[i2];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i1 = -i1;
                    i6 = 6;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addLowerThan(o3, o2, i1, i6);
                    block = 79; continue;
                case 78:
                    i8 = 5;
                case 79:
                    if (i4 == 0) { block = 81; continue; }
                case 80:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mListAnchors;
                    i1 = arg4 + 1;
                    o0 = ((Object[]) o0)[i1];
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    o1 = ((Object[]) o2)[i1];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i3 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addGreaterThan(o0, o2, i1, i3);
                case 81:
                    o0 = arg5;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mWeightedMatchConstraintsWidgets;
                    if (o1 == null) { block = 103; continue; }
                case 82:
                    i2 = ((api.java.util.ArrayList) o1).size();
                    i3 = 1;
                    if (i2 <= i3) { block = 103; continue; }
                case 83:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mHasUndefinedWeights;
                    if (i3 == 0) { block = 86; continue; }
                case 84:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mHasComplexMatchWeights;
                    if (i3 != 0) { block = 86; continue; }
                case 85:
                    i3 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mWidgetsMatchCount;
                    i3 = Float.floatToRawIntBits((float) i3);
                    block = 87; continue;
                case 86:
                    i3 = i25;
                case 87:
                    i4 = 0;
                    o4 = null;
                    i29 = i4;
                    o7 = o21;
                    i6 = 0;
                    o6 = null;
                case 88:
                    if (i6 >= i2) { block = 103; continue; }
                case 89:
                    o11 = ((api.java.util.ArrayList) o1).get(i6);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mWeight;
                    i15 = Float.floatToRawIntBits(((float[]) o15)[i10]);
                    i20 = bridge.Runtime.cmpg(Float.intBitsToFloat(i15), Float.intBitsToFloat(i4));
                    if (i20 >= 0) { block = 94; continue; }
                case 90:
                    i15 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mHasComplexMatchWeights;
                    if (i15 == 0) { block = 92; continue; }
                case 91:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mListAnchors;
                    i15 = arg4 + 1;
                    o15 = ((Object[]) o11)[i15];
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o15).mSolverVariable;
                    o11 = ((Object[]) o11)[arg4];
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mSolverVariable;
                    i4 = 4;
                    i8 = 0;
                    o8 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o15, o11, i8, i4);
                    i4 = i8;
                    block = 97; continue;
                case 92:
                    i4 = 4;
                    i15 = 0x3f800000;
                case 93:
                    i8 = 0;
                    o8 = null;
                    block = 95; continue;
                case 94:
                    i4 = 4;
                    block = 93; continue;
                case 95:
                    i19 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i8));
                    if (i19 != 0) { block = 98; continue; }
                case 96:
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mListAnchors;
                    i15 = arg4 + 1;
                    o15 = ((Object[]) o11)[i15];
                    o15 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o15).mSolverVariable;
                    o11 = ((Object[]) o11)[arg4];
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mSolverVariable;
                    i4 = 0;
                    o4 = null;
                    i8 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o15, o11, i4, i8);
                case 97:
                    o25 = o1;
                    i18 = i2;
                    block = 102; continue;
                case 98:
                    i4 = 0;
                    o4 = null;
                    if (o7 == null) { block = 100; continue; }
                case 99:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mListAnchors;
                    o8 = ((Object[]) o7)[arg4];
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mSolverVariable;
                    i18 = arg4 + 1;
                    o7 = ((Object[]) o7)[i18];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mSolverVariable;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mListAnchors;
                    o25 = o1;
                    o1 = ((Object[]) o4)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    o4 = ((Object[]) o4)[i18];
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mSolverVariable;
                    i18 = i2;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) arg2).createRow();
                    o28 = o2;
                    i30 = i3;
                    i31 = i15;
                    o32 = o8;
                    o33 = o7;
                    o34 = o1;
                    o35 = o4;
                    ((api.androidx.constraintlayout.core.ArrayRow) o28).createRowEqualMatchDimensions(Float.intBitsToFloat(i29), Float.intBitsToFloat(i30), Float.intBitsToFloat(i31), o32, o33, o34, o35);
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addConstraint(o2);
                    block = 101; continue;
                case 100:
                    o25 = o1;
                    i18 = i2;
                case 101:
                    o7 = o11;
                    i29 = i15;
                case 102:
                    i6 = i6 + 1;
                    i2 = i18;
                    o1 = o25;
                    i4 = 0;
                    o4 = null;
                    i8 = 5;
                    block = 88; continue;
                case 103:
                    if (o13 == null) { block = 107; continue; }
                case 104:
                    if (o13 == o14) { block = 106; continue; }
                case 105:
                    if (i5 == 0) { block = 107; continue; }
                case 106:
                    o11 = o27;
                    block = 108; continue;
                case 107:
                    o11 = o27;
                    block = 123; continue;
                case 108:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    i2 = arg4 + 1;
                    o1 = ((Object[]) o1)[i2];
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o0 == null) { block = 110; continue; }
                case 109:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o3 = o0;
                    block = 111; continue;
                case 110:
                    o3 = o21;
                case 111:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o0 == null) { block = 113; continue; }
                case 112:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o5 = o0;
                    block = 114; continue;
                case 113:
                    o5 = o21;
                case 114:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    if (o14 == null) { block = 116; continue; }
                case 115:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    o1 = ((Object[]) o1)[i2];
                case 116:
                    if (o3 == null) { block = 230; continue; }
                case 117:
                    if (o5 == null) { block = 230; continue; }
                case 118:
                    if (i10 != 0) { block = 121; continue; }
                case 119:
                    o2 = o23;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mHorizontalBiasPercent);
                case 120:
                    i4 = i2;
                    block = 122; continue;
                case 121:
                    o2 = o23;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mVerticalBiasPercent);
                    block = 120; continue;
                case 122:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    i10 = 7;
                    o0 = arg2;
                    o1 = o2;
                    o2 = o3;
                    i3 = i6;
                    o6 = o8;
                    i8 = i10;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addCentering(o1, o2, i3, Float.intBitsToFloat(i4), o5, o6, i7, i8);
                    block = 230; continue;
                case 123:
                    if (i16 == 0) { block = 176; continue; }
                case 124:
                    if (o13 == null) { block = 176; continue; }
                case 125:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mWidgetsMatchCount;
                    if (i1 <= 0) { block = 128; continue; }
                case 126:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mWidgetsCount;
                    if (i0 != i1) { block = 128; continue; }
                case 127:
                    i24 = 1;
                    block = 129; continue;
                case 128:
                    i24 = 0;
                    o24 = null;
                case 129:
                    o8 = o13;
                    o15 = o8;
                case 130:
                    if (o15 == null) { block = 230; continue; }
                case 131:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mNextChainWidget;
                    o0 = ((Object[]) o0)[i10];
                    o7 = o0;
                case 132:
                    if (o7 == null) { block = 135; continue; }
                case 133:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).getVisibility();
                    i6 = 8;
                    if (i0 != i6) { block = 136; continue; }
                case 134:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mNextChainWidget;
                    o7 = ((Object[]) o0)[i10];
                    block = 132; continue;
                case 135:
                    i6 = 8;
                case 136:
                    if (o7 != null) { block = 141; continue; }
                case 137:
                    if (o15 != o14) { block = 139; continue; }
                case 138:
                    block = 141; continue;
                case 139:
                    o22 = o7;
                case 140:
                    o18 = o8;
                    i20 = 5;
                    block = 172; continue;
                case 141:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o2 == null) { block = 143; continue; }
                case 142:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    block = 144; continue;
                case 143:
                    o2 = o21;
                case 144:
                    if (o8 == o15) { block = 146; continue; }
                case 145:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    i3 = arg4 + 1;
                    o2 = ((Object[]) o2)[i3];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    block = 150; continue;
                case 146:
                    if (o15 != o13) { block = 150; continue; }
                case 147:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mListAnchors;
                    o2 = ((Object[]) o2)[arg4];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o2 == null) { block = 149; continue; }
                case 148:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    block = 150; continue;
                case 149:
                    o2 = o21;
                case 150:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListAnchors;
                    i4 = arg4 + 1;
                    o3 = ((Object[]) o3)[i4];
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    if (o7 == null) { block = 153; continue; }
                case 151:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mListAnchors;
                    o5 = ((Object[]) o5)[arg4];
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mSolverVariable;
                case 152:
                    arg1 = o7;
                    block = 156; continue;
                case 153:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    o5 = ((Object[]) o5)[i4];
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 == null) { block = 155; continue; }
                case 154:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mSolverVariable;
                    block = 152; continue;
                case 155:
                    arg1 = o7;
                    o6 = o21;
                case 156:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListAnchors;
                    o7 = ((Object[]) o7)[i4];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mSolverVariable;
                    if (o5 == null) { block = 158; continue; }
                case 157:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).getMargin();
                    i3 = i3 + i5;
                case 158:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o8).mListAnchors;
                    o5 = ((Object[]) o5)[i4];
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).getMargin();
                    i0 = i0 + i5;
                    if (o1 == null) { block = 171; continue; }
                case 159:
                    if (o2 == null) { block = 171; continue; }
                case 160:
                    if (o6 == null) { block = 171; continue; }
                case 161:
                    if (o7 == null) { block = 171; continue; }
                case 162:
                    if (o15 != o13) { block = 164; continue; }
                case 163:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                case 164:
                    i5 = i0;
                    if (o15 != o14) { block = 166; continue; }
                case 165:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    o0 = ((Object[]) o0)[i4];
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    i18 = i0;
                    block = 167; continue;
                case 166:
                    i18 = i3;
                case 167:
                    if (i24 == 0) { block = 169; continue; }
                case 168:
                    i19 = 8;
                    block = 170; continue;
                case 169:
                    i19 = 5;
                case 170:
                    i4 = 0x3f000000;
                    o0 = arg2;
                    i3 = i5;
                    o5 = o6;
                    i20 = 5;
                    o6 = o7;
                    o22 = arg1;
                    i7 = i18;
                    o18 = o8;
                    i8 = i19;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addCentering(o1, o2, i3, Float.intBitsToFloat(i4), o5, o6, i7, i8);
                    block = 172; continue;
                case 171:
                    o22 = arg1;
                    block = 140; continue;
                case 172:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).getVisibility();
                    i8 = 8;
                    if (i0 == i8) { block = 174; continue; }
                case 173:
                    block = 175; continue;
                case 174:
                    o15 = o18;
                case 175:
                    o8 = o15;
                    o15 = o22;
                    block = 130; continue;
                case 176:
                    i8 = 8;
                    if (i17 == 0) { block = 230; continue; }
                case 177:
                    if (o13 == null) { block = 230; continue; }
                case 178:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mWidgetsMatchCount;
                    if (i1 <= 0) { block = 181; continue; }
                case 179:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o0).mWidgetsCount;
                    if (i0 != i1) { block = 181; continue; }
                case 180:
                    i24 = 1;
                    block = 182; continue;
                case 181:
                    i24 = 0;
                    o24 = null;
                case 182:
                    o7 = o13;
                    o15 = o7;
                case 183:
                    if (o15 == null) { block = 222; continue; }
                case 184:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mNextChainWidget;
                    o0 = ((Object[]) o0)[i10];
                case 185:
                    if (o0 == null) { block = 188; continue; }
                case 186:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVisibility();
                    if (i1 != i8) { block = 188; continue; }
                case 187:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mNextChainWidget;
                    o0 = ((Object[]) o0)[i10];
                    block = 185; continue;
                case 188:
                    if (o15 == o13) { block = 217; continue; }
                case 189:
                    if (o15 == o14) { block = 217; continue; }
                case 190:
                    if (o0 == null) { block = 217; continue; }
                case 191:
                    if (o0 != o14) { block = 193; continue; }
                case 192:
                    o6 = o21;
                    block = 194; continue;
                case 193:
                    o6 = o0;
                case 194:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mTarget;
                    if (o2 == null) { block = 196; continue; }
                case 195:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                case 196:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mListAnchors;
                    i3 = arg4 + 1;
                    o2 = ((Object[]) o2)[i3];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListAnchors;
                    o4 = ((Object[]) o4)[i3];
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getMargin();
                    if (o6 == null) { block = 201; continue; }
                case 197:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o6).mListAnchors;
                    o5 = ((Object[]) o5)[arg4];
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mSolverVariable;
                    arg1 = o6;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o6 == null) { block = 199; continue; }
                case 198:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o6).mSolverVariable;
                    block = 200; continue;
                case 199:
                    o6 = o21;
                case 200:
                    o36 = o8;
                    o8 = o6;
                    o6 = o36;
                    block = 205; continue;
                case 201:
                    arg1 = o6;
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    o5 = ((Object[]) o5)[arg4];
                    if (o5 == null) { block = 203; continue; }
                case 202:
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mSolverVariable;
                    block = 204; continue;
                case 203:
                    o6 = o21;
                case 204:
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).mListAnchors;
                    o8 = ((Object[]) o8)[i3];
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o8).mSolverVariable;
                case 205:
                    if (o5 == null) { block = 207; continue; }
                case 206:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).getMargin();
                    i4 = i4 + i5;
                case 207:
                    i18 = i4;
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mListAnchors;
                    o3 = ((Object[]) o4)[i3];
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o3).getMargin();
                    i3 = i3 + i0;
                    if (i24 == 0) { block = 209; continue; }
                case 208:
                    i20 = 8;
                    block = 210; continue;
                case 209:
                    i20 = 4;
                case 210:
                    if (o1 == null) { block = 215; continue; }
                case 211:
                    if (o2 == null) { block = 215; continue; }
                case 212:
                    if (o6 == null) { block = 215; continue; }
                case 213:
                    if (o8 == null) { block = 215; continue; }
                case 214:
                    i4 = 0x3f000000;
                    o0 = arg2;
                    i19 = 4;
                    o5 = o6;
                    o22 = arg1;
                    o6 = o8;
                    o23 = o7;
                    i7 = i18;
                    i10 = 8;
                    i8 = i20;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addCentering(o1, o2, i3, Float.intBitsToFloat(i4), o5, o6, i7, i8);
                    block = 216; continue;
                case 215:
                    o22 = arg1;
                    o23 = o7;
                    i10 = 8;
                    i19 = 4;
                case 216:
                    o0 = o22;
                    block = 218; continue;
                case 217:
                    o23 = o7;
                    i10 = i8;
                    i19 = 4;
                case 218:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o15).getVisibility();
                    if (i1 == i10) { block = 220; continue; }
                case 219:
                    o7 = o15;
                    block = 221; continue;
                case 220:
                    o7 = o23;
                case 221:
                    o15 = o0;
                    i8 = i10;
                    i10 = arg3;
                    block = 183; continue;
                case 222:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o0 = ((Object[]) o0)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o11).mListAnchors;
                    o1 = ((Object[]) o1)[arg4];
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    i3 = arg4 + 1;
                    o10 = ((Object[]) o2)[i3];
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    o2 = ((Object[]) o2)[i3];
                    o11 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    i15 = 5;
                    if (o1 == null) { block = 227; continue; }
                case 223:
                    if (o13 == o14) { block = 225; continue; }
                case 224:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o2, o1, i0, i15);
                    block = 227; continue;
                case 225:
                    if (o11 == null) { block = 227; continue; }
                case 226:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mSolverVariable;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).mSolverVariable;
                    o6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mSolverVariable;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i8 = 0x3f000000;
                    o0 = arg2;
                    o1 = o2;
                    o2 = o3;
                    i3 = i4;
                    i4 = i8;
                    i8 = i15;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addCentering(o1, o2, i3, Float.intBitsToFloat(i4), o5, o6, i7, i8);
                case 227:
                    if (o11 == null) { block = 230; continue; }
                case 228:
                    if (o13 == o14) { block = 230; continue; }
                case 229:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).mSolverVariable;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o11).mSolverVariable;
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i2 = -i2;
                    ((api.androidx.constraintlayout.core.LinearSystem) o9).addEquality(o0, o1, i2, i15);
                case 230:
                    if (i16 != 0) { block = 232; continue; }
                case 231:
                    if (i17 == 0) { block = 251; continue; }
                case 232:
                    if (o13 == null) { block = 251; continue; }
                case 233:
                    if (o13 == o14) { block = 251; continue; }
                case 234:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o13).mListAnchors;
                    o1 = ((Object[]) o0)[arg4];
                    if (o14 != null) { block = 236; continue; }
                case 235:
                    o14 = o13;
                case 236:
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    i3 = 1;
                    i3 = arg4 + 1;
                    o2 = ((Object[]) o2)[i3];
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mTarget;
                    if (o4 == null) { block = 238; continue; }
                case 237:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).mSolverVariable;
                    block = 239; continue;
                case 238:
                    o4 = o21;
                case 239:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mTarget;
                    if (o5 == null) { block = 241; continue; }
                case 240:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mSolverVariable;
                    block = 242; continue;
                case 241:
                    o5 = o21;
                case 242:
                    if (o12 == o14) { block = 246; continue; }
                case 243:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o12).mListAnchors;
                    o5 = ((Object[]) o5)[i3];
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 == null) { block = 245; continue; }
                case 244:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mSolverVariable;
                    o21 = o5;
                case 245:
                    o5 = o21;
                case 246:
                    if (o13 != o14) { block = 248; continue; }
                case 247:
                    o2 = ((Object[]) o0)[i3];
                case 248:
                    if (o4 == null) { block = 251; continue; }
                case 249:
                    if (o5 == null) { block = 251; continue; }
                case 250:
                    i6 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o14).mListAnchors;
                    o0 = ((Object[]) o0)[i3];
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mSolverVariable;
                    o8 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).mSolverVariable;
                    i10 = 5;
                    i11 = 0x3f000000;
                    o0 = arg2;
                    o2 = o4;
                    i3 = i6;
                    i4 = i11;
                    o6 = o8;
                    i8 = i10;
                    ((api.androidx.constraintlayout.core.LinearSystem) o0).addCentering(o1, o2, i3, Float.intBitsToFloat(i4), o5, o6, i7, i8);
                case 251:
                    return;
            }
        }
    }

    /** applyChainConstraints(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;Landroidx/constraintlayout/core/LinearSystem;Ljava/util/ArrayList;I)V */
    public static void applyChainConstraints$2(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).mHorizontalChainsSize;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).mHorizontalChainsArray;
                    i3 = i0;
                    block = 3; continue;
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).mVerticalChainsSize;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidgetContainer) arg1).mVerticalChainsArray;
                    i3 = 2;
                case 3:
                    if (i0 >= i1) { block = 8; continue; }
                case 4:
                    o4 = ((Object[]) o2)[i0];
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) o4).define();
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ChainHead) o4).mFirst;
                    i5 = ((api.java.util.ArrayList) arg3).contains(o5);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    api.androidx.constraintlayout.core.widgets.Chain.applyChainConstraints(arg1, arg2, arg4, i3, o4);
                case 7:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }
}
