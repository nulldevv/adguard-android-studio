package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Chain {
    private static final boolean DEBUG = false;
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i9) {
        int i10;
        ChainHead[] chainHeadArr;
        int i11;
        if (i9 == 0) {
            i10 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i11 = 0;
        } else {
            i10 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i11 = 2;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            ChainHead chainHead = chainHeadArr[i12];
            chainHead.define();
            if (arrayList == null || arrayList.contains(chainHead.mFirst)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i9, i11, chainHead);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r8 r16
  0x0033: PHI (r8v39 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v6 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r8 r16
  0x0035: PHI (r8v3 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x034e  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:323:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [androidx.constraintlayout.core.LinearSystem] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [androidx.constraintlayout.core.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i9, int i10, ChainHead chainHead) {
        boolean z9;
        boolean z10;
        boolean z11;
        int i11;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        float f9;
        int size;
        ConstraintAnchor constraintAnchor3;
        int i12;
        int i13 = i9;
        ConstraintWidget constraintWidget = chainHead.mFirst;
        ConstraintWidget constraintWidget2 = chainHead.mLast;
        ConstraintWidget constraintWidget3 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget4 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget5 = chainHead.mHead;
        float f10 = chainHead.mTotalWeight;
        boolean z12 = constraintWidgetContainer.mListDimensionBehaviors[i13] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i13 == 0) {
            int i14 = constraintWidget5.mHorizontalChainStyle;
            z9 = i14 == 0;
            z10 = i14 == 1;
            if (i14 == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            int i15 = constraintWidget5.mVerticalChainStyle;
            z9 = i15 == 0;
            z10 = i15 == 1;
            if (i15 == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        boolean z13 = z10;
        boolean z14 = false;
        boolean z15 = z9;
        ?? r9 = constraintWidget;
        while (true) {
            Object obj = null;
            if (z14) {
                break;
            }
            ConstraintAnchor constraintAnchor4 = r9.mListAnchors[i10];
            int i16 = z11 ? 1 : 4;
            int margin = constraintAnchor4.getMargin();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r9.mListDimensionBehaviors[i13];
            float f11 = f10;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z16 = dimensionBehaviour == dimensionBehaviour2 && r9.mResolvedMatchConstraintDefault[i13] == 0;
            ConstraintAnchor constraintAnchor5 = constraintAnchor4.mTarget;
            if (constraintAnchor5 != null && r9 != constraintWidget) {
                margin += constraintAnchor5.getMargin();
            }
            int i17 = margin;
            if (z11 && r9 != constraintWidget && r9 != constraintWidget3) {
                i16 = 8;
            }
            ConstraintAnchor constraintAnchor6 = constraintAnchor4.mTarget;
            if (constraintAnchor6 != null) {
                if (r9 == constraintWidget3) {
                    linearSystem.addGreaterThan(constraintAnchor4.mSolverVariable, constraintAnchor6.mSolverVariable, i17, 6);
                } else {
                    linearSystem.addGreaterThan(constraintAnchor4.mSolverVariable, constraintAnchor6.mSolverVariable, i17, 8);
                }
                if (z16 && !z11) {
                    i16 = 5;
                }
                linearSystem.addEquality(constraintAnchor4.mSolverVariable, constraintAnchor4.mTarget.mSolverVariable, i17, (r9 == constraintWidget3 && z11 && r9.isInBarrier(i13)) ? 5 : i16);
            } else {
                constraintWidget = constraintWidget;
            }
            if (z12) {
                if (r9.getVisibility() == 8 || r9.mListDimensionBehaviors[i13] != dimensionBehaviour2) {
                    i12 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r9.mListAnchors;
                    i12 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i10 + 1].mSolverVariable, constraintAnchorArr[i10].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r9.mListAnchors[i10].mSolverVariable, constraintWidgetContainer.mListAnchors[i10].mSolverVariable, i12, 8);
            }
            ConstraintAnchor constraintAnchor7 = r9.mListAnchors[i10 + 1].mTarget;
            if (constraintAnchor7 != null) {
                ConstraintWidget constraintWidget6 = constraintAnchor7.mOwner;
                ConstraintAnchor constraintAnchor8 = constraintWidget6.mListAnchors[i10].mTarget;
                if (constraintAnchor8 != null && constraintAnchor8.mOwner == r9) {
                    obj = constraintWidget6;
                }
            }
            if (obj != null) {
                r9 = obj;
                z14 = z14;
            } else {
                z14 = true;
            }
            constraintWidget5 = constraintWidget5;
            f10 = f11;
            constraintWidget = constraintWidget;
            r9 = r9;
        }
        ConstraintWidget constraintWidget7 = constraintWidget5;
        float f12 = f10;
        ConstraintWidget constraintWidget8 = constraintWidget;
        if (constraintWidget4 != null) {
            int i18 = i10 + 1;
            if (constraintWidget2.mListAnchors[i18].mTarget != null) {
                ConstraintAnchor constraintAnchor9 = constraintWidget4.mListAnchors[i18];
                if (constraintWidget4.mListDimensionBehaviors[i13] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget4.mResolvedMatchConstraintDefault[i13] == 0 && !z11) {
                    ConstraintAnchor constraintAnchor10 = constraintAnchor9.mTarget;
                    if (constraintAnchor10.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor9.mSolverVariable, constraintAnchor10.mSolverVariable, -constraintAnchor9.getMargin(), 5);
                    } else if (z11) {
                        constraintAnchor3 = constraintAnchor9.mTarget;
                        if (constraintAnchor3.mOwner == constraintWidgetContainer) {
                            linearSystem.addEquality(constraintAnchor9.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor9.getMargin(), 4);
                        }
                    }
                } else if (z11) {
                    constraintAnchor3 = constraintAnchor9.mTarget;
                    if (constraintAnchor3.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor9.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor9.getMargin(), 4);
                    }
                }
                linearSystem.addLowerThan(constraintAnchor9.mSolverVariable, constraintWidget2.mListAnchors[i18].mTarget.mSolverVariable, -constraintAnchor9.getMargin(), 6);
            }
        }
        if (z12) {
            int i19 = i10 + 1;
            SolverVariable solverVariable4 = constraintWidgetContainer.mListAnchors[i19].mSolverVariable;
            ConstraintAnchor constraintAnchor11 = constraintWidget2.mListAnchors[i19];
            linearSystem.addGreaterThan(solverVariable4, constraintAnchor11.mSolverVariable, constraintAnchor11.getMargin(), 8);
        }
        ArrayList<ConstraintWidget> arrayList = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f13 = (!chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f12 : chainHead.mWidgetsMatchCount;
            float f14 = 0.0f;
            float f15 = 0.0f;
            ConstraintWidget constraintWidget9 = null;
            int i20 = 0;
            while (i20 < size) {
                ConstraintWidget constraintWidget10 = arrayList.get(i20);
                float f16 = constraintWidget10.mWeight[i13];
                if (f16 < f14) {
                    if (chainHead.mHasComplexMatchWeights) {
                        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget10.mListAnchors;
                        linearSystem.addEquality(constraintAnchorArr2[i10 + 1].mSolverVariable, constraintAnchorArr2[i10].mSolverVariable, 0, 4);
                    } else {
                        f16 = 1.0f;
                    }
                    arrayList = arrayList;
                    size = size;
                    i20++;
                    size = size;
                    arrayList = arrayList;
                    f14 = 0.0f;
                }
                if (f16 == 0.0f) {
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget10.mListAnchors;
                    linearSystem.addEquality(constraintAnchorArr3[i10 + 1].mSolverVariable, constraintAnchorArr3[i10].mSolverVariable, 0, 8);
                    arrayList = arrayList;
                    size = size;
                } else {
                    if (constraintWidget9 != null) {
                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget9.mListAnchors;
                        SolverVariable solverVariable5 = constraintAnchorArr4[i10].mSolverVariable;
                        int i21 = i10 + 1;
                        SolverVariable solverVariable6 = constraintAnchorArr4[i21].mSolverVariable;
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget10.mListAnchors;
                        SolverVariable solverVariable7 = constraintAnchorArr5[i10].mSolverVariable;
                        SolverVariable solverVariable8 = constraintAnchorArr5[i21].mSolverVariable;
                        ArrayRow arrayRowCreateRow = linearSystem.createRow();
                        arrayRowCreateRow.createRowEqualMatchDimensions(f15, f13, f16, solverVariable5, solverVariable6, solverVariable7, solverVariable8);
                        linearSystem.addConstraint(arrayRowCreateRow);
                    }
                    constraintWidget9 = constraintWidget10;
                    f15 = f16;
                }
                i20++;
                size = size;
                arrayList = arrayList;
                f14 = 0.0f;
            }
        }
        if (constraintWidget3 != null && (constraintWidget3 == constraintWidget4 || z11)) {
            ConstraintAnchor constraintAnchor12 = constraintWidget8.mListAnchors[i10];
            int i22 = i10 + 1;
            ConstraintAnchor constraintAnchor13 = constraintWidget2.mListAnchors[i22];
            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
            SolverVariable solverVariable9 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
            SolverVariable solverVariable10 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
            ConstraintAnchor constraintAnchor16 = constraintWidget3.mListAnchors[i10];
            if (constraintWidget4 != null) {
                constraintAnchor13 = constraintWidget4.mListAnchors[i22];
            }
            if (solverVariable9 != null && solverVariable10 != null) {
                if (i13 == 0) {
                    f9 = constraintWidget7.mHorizontalBiasPercent;
                } else {
                    f9 = constraintWidget7.mVerticalBiasPercent;
                }
                linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable9, constraintAnchor16.getMargin(), f9, solverVariable10, constraintAnchor13.mSolverVariable, constraintAnchor13.getMargin(), 7);
            }
        } else if (!z15 || constraintWidget3 == null) {
            int i23 = 8;
            if (z13 && constraintWidget3 != null) {
                int i24 = chainHead.mWidgetsMatchCount;
                boolean z17 = i24 > 0 && chainHead.mWidgetsCount == i24;
                ConstraintWidget constraintWidget11 = constraintWidget3;
                ConstraintWidget constraintWidget12 = constraintWidget11;
                while (constraintWidget12 != null) {
                    ConstraintWidget constraintWidget13 = constraintWidget12.mNextChainWidget[i13];
                    while (constraintWidget13 != null && constraintWidget13.getVisibility() == i23) {
                        constraintWidget13 = constraintWidget13.mNextChainWidget[i13];
                    }
                    if (constraintWidget12 == constraintWidget3 || constraintWidget12 == constraintWidget4 || constraintWidget13 == null) {
                        constraintWidget11 = constraintWidget11;
                        i11 = i23;
                    } else {
                        ConstraintWidget constraintWidget14 = constraintWidget13 == constraintWidget4 ? null : constraintWidget13;
                        ConstraintAnchor constraintAnchor17 = constraintWidget12.mListAnchors[i10];
                        SolverVariable solverVariable11 = constraintAnchor17.mSolverVariable;
                        ConstraintAnchor constraintAnchor18 = constraintAnchor17.mTarget;
                        if (constraintAnchor18 != null) {
                            SolverVariable solverVariable12 = constraintAnchor18.mSolverVariable;
                        }
                        int i25 = i10 + 1;
                        SolverVariable solverVariable13 = constraintWidget11.mListAnchors[i25].mSolverVariable;
                        int margin2 = constraintAnchor17.getMargin();
                        int margin3 = constraintWidget12.mListAnchors[i25].getMargin();
                        if (constraintWidget14 != null) {
                            constraintAnchor = constraintWidget14.mListAnchors[i10];
                            SolverVariable solverVariable14 = constraintAnchor.mSolverVariable;
                            ConstraintAnchor constraintAnchor19 = constraintAnchor.mTarget;
                            solverVariable2 = constraintAnchor19 != null ? constraintAnchor19.mSolverVariable : null;
                            solverVariable = solverVariable14;
                        } else {
                            constraintAnchor = constraintWidget4.mListAnchors[i10];
                            solverVariable = constraintAnchor != null ? constraintAnchor.mSolverVariable : null;
                            solverVariable2 = constraintWidget12.mListAnchors[i25].mSolverVariable;
                        }
                        if (constraintAnchor != null) {
                            margin3 += constraintAnchor.getMargin();
                        }
                        int i26 = margin3;
                        int margin4 = constraintWidget11.mListAnchors[i25].getMargin() + margin2;
                        int i27 = z17 ? 8 : 4;
                        if (solverVariable11 == null || solverVariable13 == null || solverVariable == null || solverVariable2 == null) {
                            i11 = 8;
                        } else {
                            i11 = 8;
                            linearSystem.addCentering(solverVariable11, solverVariable13, margin4, 0.5f, solverVariable, solverVariable2, i26, i27);
                        }
                        constraintWidget13 = constraintWidget14;
                    }
                    constraintWidget11 = constraintWidget12.getVisibility() != i11 ? constraintWidget12 : constraintWidget11;
                    constraintWidget12 = constraintWidget13;
                    i23 = i11;
                    i13 = i9;
                }
                ConstraintAnchor constraintAnchor20 = constraintWidget3.mListAnchors[i10];
                ConstraintAnchor constraintAnchor21 = constraintWidget8.mListAnchors[i10].mTarget;
                int i28 = i10 + 1;
                ConstraintAnchor constraintAnchor22 = constraintWidget4.mListAnchors[i28];
                ConstraintAnchor constraintAnchor23 = constraintWidget2.mListAnchors[i28].mTarget;
                if (constraintAnchor21 != null) {
                    if (constraintWidget3 != constraintWidget4) {
                        linearSystem.addEquality(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 5);
                    } else if (constraintAnchor23 != null) {
                        linearSystem.addCentering(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 0.5f, constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, constraintAnchor22.getMargin(), 5);
                    }
                }
                if (constraintAnchor23 != null && constraintWidget3 != constraintWidget4) {
                    linearSystem.addEquality(constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, -constraintAnchor22.getMargin(), 5);
                }
            }
        } else {
            int i29 = chainHead.mWidgetsMatchCount;
            boolean z18 = i29 > 0 && chainHead.mWidgetsCount == i29;
            ConstraintWidget constraintWidget15 = constraintWidget3;
            ConstraintWidget constraintWidget16 = constraintWidget15;
            while (constraintWidget16 != null) {
                ConstraintWidget constraintWidget17 = constraintWidget16.mNextChainWidget[i13];
                while (constraintWidget17 != null && constraintWidget17.getVisibility() == 8) {
                    constraintWidget17 = constraintWidget17.mNextChainWidget[i13];
                }
                if (constraintWidget17 != null || constraintWidget16 == constraintWidget4) {
                    ConstraintAnchor constraintAnchor24 = constraintWidget16.mListAnchors[i10];
                    SolverVariable solverVariable15 = constraintAnchor24.mSolverVariable;
                    ConstraintAnchor constraintAnchor25 = constraintAnchor24.mTarget;
                    SolverVariable solverVariable16 = constraintAnchor25 != null ? constraintAnchor25.mSolverVariable : null;
                    if (constraintWidget15 != constraintWidget16) {
                        solverVariable16 = constraintWidget15.mListAnchors[i10 + 1].mSolverVariable;
                    } else if (constraintWidget16 == constraintWidget3) {
                        ConstraintAnchor constraintAnchor26 = constraintWidget8.mListAnchors[i10].mTarget;
                        solverVariable16 = constraintAnchor26 != null ? constraintAnchor26.mSolverVariable : null;
                    }
                    int margin5 = constraintAnchor24.getMargin();
                    int i30 = i10 + 1;
                    int margin6 = constraintWidget16.mListAnchors[i30].getMargin();
                    if (constraintWidget17 != null) {
                        constraintAnchor2 = constraintWidget17.mListAnchors[i10];
                        solverVariable3 = constraintAnchor2.mSolverVariable;
                    } else {
                        constraintAnchor2 = constraintWidget2.mListAnchors[i30].mTarget;
                        if (constraintAnchor2 != null) {
                            solverVariable3 = constraintAnchor2.mSolverVariable;
                        } else {
                            solverVariable3 = null;
                        }
                        SolverVariable solverVariable17 = constraintWidget16.mListAnchors[i30].mSolverVariable;
                        if (constraintAnchor2 != null) {
                            margin6 += constraintAnchor2.getMargin();
                        }
                        int margin7 = margin5 + constraintWidget15.mListAnchors[i30].getMargin();
                        if (solverVariable15 == null && solverVariable16 != null && solverVariable3 != null && solverVariable17 != null) {
                            if (constraintWidget16 == constraintWidget3) {
                                margin7 = constraintWidget3.mListAnchors[i10].getMargin();
                            }
                            constraintWidget17 = constraintWidget17;
                            linearSystem.addCentering(solverVariable15, solverVariable16, margin7, 0.5f, solverVariable3, solverVariable17, constraintWidget16 == constraintWidget4 ? constraintWidget4.mListAnchors[i30].getMargin() : margin6, z18 ? 8 : 5);
                        }
                        if (constraintWidget16.getVisibility() != 8) {
                            constraintWidget16 = constraintWidget15;
                        }
                        constraintWidget15 = constraintWidget16;
                        constraintWidget16 = constraintWidget17;
                    }
                    SolverVariable solverVariable18 = constraintWidget16.mListAnchors[i30].mSolverVariable;
                    if (constraintAnchor2 != null) {
                        margin6 += constraintAnchor2.getMargin();
                    }
                    int margin8 = margin5 + constraintWidget15.mListAnchors[i30].getMargin();
                    if (solverVariable15 == null) {
                    }
                }
                if (constraintWidget16.getVisibility() != 8) {
                    constraintWidget16 = constraintWidget15;
                }
                constraintWidget15 = constraintWidget16;
                constraintWidget16 = constraintWidget17;
            }
        }
        if ((!z15 && !z13) || constraintWidget3 == null || constraintWidget3 == constraintWidget4) {
            return;
        }
        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget3.mListAnchors;
        ConstraintAnchor constraintAnchor27 = constraintAnchorArr6[i10];
        if (constraintWidget4 == null) {
            constraintWidget4 = constraintWidget3;
        }
        int i31 = i10 + 1;
        ConstraintAnchor constraintAnchor28 = constraintWidget4.mListAnchors[i31];
        ConstraintAnchor constraintAnchor29 = constraintAnchor27.mTarget;
        SolverVariable solverVariable19 = constraintAnchor29 != null ? constraintAnchor29.mSolverVariable : null;
        ConstraintAnchor constraintAnchor30 = constraintAnchor28.mTarget;
        ?? r10 = constraintAnchor30 != null ? constraintAnchor30.mSolverVariable : 0;
        if (constraintWidget2 != constraintWidget4) {
            ConstraintAnchor constraintAnchor31 = constraintWidget2.mListAnchors[i31].mTarget;
            r10 = constraintAnchor31 != null ? constraintAnchor31.mSolverVariable : null;
        }
        if (constraintWidget3 == constraintWidget4) {
            constraintAnchor28 = constraintAnchorArr6[i31];
        }
        if (solverVariable19 == null || r10 == 0) {
            return;
        }
        linearSystem.addCentering(constraintAnchor27.mSolverVariable, solverVariable19, constraintAnchor27.getMargin(), 0.5f, r10, constraintAnchor28.mSolverVariable, constraintWidget4.mListAnchors[i31].getMargin(), 5);
    }
}
