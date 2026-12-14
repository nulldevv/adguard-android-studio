package androidx.constraintlayout.core.widgets;

/** Optimizer.java */
public class Optimizer {
    static final int FLAG_CHAIN_DANGLING = 1;
    static final int FLAG_RECOMPUTE_BOUNDS = 2;
    static final int FLAG_USE_OPTIMIZE = 0;
    public static final int OPTIMIZATION_BARRIER = 2;
    public static final int OPTIMIZATION_CACHE_MEASURES = 256;
    public static final int OPTIMIZATION_CHAIN = 4;
    public static final int OPTIMIZATION_DEPENDENCY_ORDERING = 512;
    public static final int OPTIMIZATION_DIMENSIONS = 8;
    public static final int OPTIMIZATION_DIRECT = 1;
    public static final int OPTIMIZATION_GRAPH = 64;
    public static final int OPTIMIZATION_GRAPH_WRAP = 128;
    public static final int OPTIMIZATION_GROUPING = 1024;
    public static final int OPTIMIZATION_GROUPS = 32;
    public static final int OPTIMIZATION_NONE = 0;
    public static final int OPTIMIZATION_RATIO = 16;
    public static final int OPTIMIZATION_STANDARD = 257;
    static boolean[] flags;

    static {
        boolean[] array = new boolean[3];
        flags = array;
    }

    public Optimizer() {}

    public static void checkMatchParent(androidx.constraintlayout.core.widgets.ConstraintWidgetContainer constraintWidgetContainer, androidx.constraintlayout.core.LinearSystem linearSystem, androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget) {
        constraintWidget.mHorizontalResolution = -1;
        constraintWidget.mVerticalResolution = -1;
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).mListDimensionBehaviors;
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour = array[0];
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour2 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array2 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).mListDimensionBehaviors;
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour3 = array2[1];
            if (dimensionBehaviour3 == dimensionBehaviour2) {
                return;
            }
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array3 = constraintWidget.mListDimensionBehaviors;
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour4 = array3[1];
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour5 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour4 != dimensionBehaviour5) {
                return;
            }
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor = constraintWidget.mTop;
            int value = constraintAnchor.mMargin;
            int value2 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).getHeight();
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor2 = constraintWidget.mBottom;
            int value3 = constraintAnchor2.mMargin;
            int value4 = (value2 - value3);
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            androidx.constraintlayout.core.SolverVariable solverVariable = linearSystem.createObjectVariable((Object) constraintAnchor3);
            constraintAnchor3.mSolverVariable = solverVariable;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor4 = constraintWidget.mBottom;
            androidx.constraintlayout.core.SolverVariable solverVariable2 = linearSystem.createObjectVariable((Object) constraintAnchor4);
            constraintAnchor4.mSolverVariable = solverVariable2;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor5 = constraintWidget.mTop;
            androidx.constraintlayout.core.SolverVariable solverVariable3 = constraintAnchor5.mSolverVariable;
            linearSystem.addEquality(solverVariable3, value);
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor6 = constraintWidget.mBottom;
            androidx.constraintlayout.core.SolverVariable solverVariable4 = constraintAnchor6.mSolverVariable;
            linearSystem.addEquality(solverVariable4, value4);
            int value5 = constraintWidget.mBaselineDistance;
            if (value5 > 0) {
                androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor7 = constraintWidget.mBaseline;
                androidx.constraintlayout.core.SolverVariable solverVariable5 = linearSystem.createObjectVariable((Object) constraintAnchor7);
                constraintAnchor7.mSolverVariable = solverVariable5;
                androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor8 = constraintWidget.mBaseline;
                androidx.constraintlayout.core.SolverVariable solverVariable6 = constraintAnchor8.mSolverVariable;
                int value6 = constraintWidget.mBaselineDistance;
                int value7 = (value6 + value);
                linearSystem.addEquality(solverVariable6, value7);
                constraintWidget.mVerticalResolution = 2;
                constraintWidget.setVerticalDimension(value, value4);
                return;
            }
            int value8 = constraintWidget.getVisibility();
            if (value8 != 8) {
                constraintWidget.mVerticalResolution = 2;
                constraintWidget.setVerticalDimension(value, value4);
                return;
            }
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor9 = constraintWidget.mBaseline;
            androidx.constraintlayout.core.SolverVariable solverVariable7 = linearSystem.createObjectVariable((Object) constraintAnchor9);
            constraintAnchor9.mSolverVariable = solverVariable7;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor10 = constraintWidget.mBaseline;
            androidx.constraintlayout.core.SolverVariable solverVariable8 = constraintAnchor10.mSolverVariable;
            int value9 = constraintWidget.mBaselineDistance;
            int value10 = (value9 + value);
            linearSystem.addEquality(solverVariable8, value10);
            constraintWidget.mVerticalResolution = 2;
            constraintWidget.setVerticalDimension(value, value4);
            return;
        }
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array4 = constraintWidget.mListDimensionBehaviors;
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour6 = array4[0];
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour7 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        if (dimensionBehaviour6 != dimensionBehaviour7) {
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array5 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).mListDimensionBehaviors;
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour8 = array5[1];
            if (dimensionBehaviour8 == dimensionBehaviour2) {
                return;
            }
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array6 = constraintWidget.mListDimensionBehaviors;
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour9 = array6[1];
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour10 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour9 != dimensionBehaviour10) {
                return;
            }
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor11 = constraintWidget.mTop;
            int value11 = constraintAnchor11.mMargin;
            int value12 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).getHeight();
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor12 = constraintWidget.mBottom;
            int value13 = constraintAnchor12.mMargin;
            int value14 = (value12 - value13);
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor13 = constraintWidget.mTop;
            androidx.constraintlayout.core.SolverVariable solverVariable9 = linearSystem.createObjectVariable((Object) constraintAnchor13);
            constraintAnchor13.mSolverVariable = solverVariable9;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor14 = constraintWidget.mBottom;
            androidx.constraintlayout.core.SolverVariable solverVariable10 = linearSystem.createObjectVariable((Object) constraintAnchor14);
            constraintAnchor14.mSolverVariable = solverVariable10;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor15 = constraintWidget.mTop;
            androidx.constraintlayout.core.SolverVariable solverVariable11 = constraintAnchor15.mSolverVariable;
            linearSystem.addEquality(solverVariable11, value11);
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor16 = constraintWidget.mBottom;
            androidx.constraintlayout.core.SolverVariable solverVariable12 = constraintAnchor16.mSolverVariable;
            linearSystem.addEquality(solverVariable12, value14);
            int value15 = constraintWidget.mBaselineDistance;
            if (value15 > 0) {
                androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor17 = constraintWidget.mBaseline;
                androidx.constraintlayout.core.SolverVariable solverVariable13 = linearSystem.createObjectVariable((Object) constraintAnchor17);
                constraintAnchor17.mSolverVariable = solverVariable13;
                androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor18 = constraintWidget.mBaseline;
                androidx.constraintlayout.core.SolverVariable solverVariable14 = constraintAnchor18.mSolverVariable;
                int value16 = constraintWidget.mBaselineDistance;
                int value17 = (value16 + value11);
                linearSystem.addEquality(solverVariable14, value17);
                constraintWidget.mVerticalResolution = 2;
                constraintWidget.setVerticalDimension(value11, value14);
                return;
            }
            int value18 = constraintWidget.getVisibility();
            if (value18 != 8) {
                constraintWidget.mVerticalResolution = 2;
                constraintWidget.setVerticalDimension(value11, value14);
                return;
            }
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor19 = constraintWidget.mBaseline;
            androidx.constraintlayout.core.SolverVariable solverVariable15 = linearSystem.createObjectVariable((Object) constraintAnchor19);
            constraintAnchor19.mSolverVariable = solverVariable15;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor20 = constraintWidget.mBaseline;
            androidx.constraintlayout.core.SolverVariable solverVariable16 = constraintAnchor20.mSolverVariable;
            int value19 = constraintWidget.mBaselineDistance;
            int value20 = (value19 + value11);
            linearSystem.addEquality(solverVariable16, value20);
            constraintWidget.mVerticalResolution = 2;
            constraintWidget.setVerticalDimension(value11, value14);
            return;
        }
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor21 = constraintWidget.mLeft;
        int value21 = constraintAnchor21.mMargin;
        int value22 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).getWidth();
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor22 = constraintWidget.mRight;
        int value23 = constraintAnchor22.mMargin;
        int value24 = (value22 - value23);
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor23 = constraintWidget.mLeft;
        androidx.constraintlayout.core.SolverVariable solverVariable17 = linearSystem.createObjectVariable((Object) constraintAnchor23);
        constraintAnchor23.mSolverVariable = solverVariable17;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor24 = constraintWidget.mRight;
        androidx.constraintlayout.core.SolverVariable solverVariable18 = linearSystem.createObjectVariable((Object) constraintAnchor24);
        constraintAnchor24.mSolverVariable = solverVariable18;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor25 = constraintWidget.mLeft;
        androidx.constraintlayout.core.SolverVariable solverVariable19 = constraintAnchor25.mSolverVariable;
        linearSystem.addEquality(solverVariable19, value21);
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor26 = constraintWidget.mRight;
        androidx.constraintlayout.core.SolverVariable solverVariable20 = constraintAnchor26.mSolverVariable;
        linearSystem.addEquality(solverVariable20, value24);
        constraintWidget.mHorizontalResolution = 2;
        constraintWidget.setHorizontalDimension(value21, value24);
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array7 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).mListDimensionBehaviors;
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour11 = array7[1];
        if (dimensionBehaviour11 == dimensionBehaviour2) {
            return;
        }
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] array8 = constraintWidget.mListDimensionBehaviors;
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour12 = array8[1];
        androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour dimensionBehaviour13 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        if (dimensionBehaviour12 != dimensionBehaviour13) {
            return;
        }
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor27 = constraintWidget.mTop;
        int value25 = constraintAnchor27.mMargin;
        int value26 = ((androidx.constraintlayout.core.widgets.ConstraintWidget) constraintWidgetContainer).getHeight();
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor28 = constraintWidget.mBottom;
        int value27 = constraintAnchor28.mMargin;
        int value28 = (value26 - value27);
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor29 = constraintWidget.mTop;
        androidx.constraintlayout.core.SolverVariable solverVariable21 = linearSystem.createObjectVariable((Object) constraintAnchor29);
        constraintAnchor29.mSolverVariable = solverVariable21;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor30 = constraintWidget.mBottom;
        androidx.constraintlayout.core.SolverVariable solverVariable22 = linearSystem.createObjectVariable((Object) constraintAnchor30);
        constraintAnchor30.mSolverVariable = solverVariable22;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor31 = constraintWidget.mTop;
        androidx.constraintlayout.core.SolverVariable solverVariable23 = constraintAnchor31.mSolverVariable;
        linearSystem.addEquality(solverVariable23, value25);
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor32 = constraintWidget.mBottom;
        androidx.constraintlayout.core.SolverVariable solverVariable24 = constraintAnchor32.mSolverVariable;
        linearSystem.addEquality(solverVariable24, value28);
        int value29 = constraintWidget.mBaselineDistance;
        if (value29 > 0) {
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor33 = constraintWidget.mBaseline;
            androidx.constraintlayout.core.SolverVariable solverVariable25 = linearSystem.createObjectVariable((Object) constraintAnchor33);
            constraintAnchor33.mSolverVariable = solverVariable25;
            androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor34 = constraintWidget.mBaseline;
            androidx.constraintlayout.core.SolverVariable solverVariable26 = constraintAnchor34.mSolverVariable;
            int value30 = constraintWidget.mBaselineDistance;
            int value31 = (value30 + value25);
            linearSystem.addEquality(solverVariable26, value31);
            constraintWidget.mVerticalResolution = 2;
            constraintWidget.setVerticalDimension(value25, value28);
            return;
        }
        int value32 = constraintWidget.getVisibility();
        if (value32 != 8) {
            constraintWidget.mVerticalResolution = 2;
            constraintWidget.setVerticalDimension(value25, value28);
            return;
        }
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor35 = constraintWidget.mBaseline;
        androidx.constraintlayout.core.SolverVariable solverVariable27 = linearSystem.createObjectVariable((Object) constraintAnchor35);
        constraintAnchor35.mSolverVariable = solverVariable27;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor36 = constraintWidget.mBaseline;
        androidx.constraintlayout.core.SolverVariable solverVariable28 = constraintAnchor36.mSolverVariable;
        int value33 = constraintWidget.mBaselineDistance;
        int value34 = (value33 + value25);
        linearSystem.addEquality(solverVariable28, value34);
        constraintWidget.mVerticalResolution = 2;
        constraintWidget.setVerticalDimension(value25, value28);
    }

    public static final boolean enabled(int value, int value2) {
        int value3 = (value & value2);
        if (value3 != value2) {
            return false;
        }
        return true;
    }
}
