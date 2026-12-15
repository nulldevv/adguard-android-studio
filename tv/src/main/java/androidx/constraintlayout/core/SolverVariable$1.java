package androidx.constraintlayout.core;

/** SolverVariable.java */
class SolverVariable$1 {
    private SolverVariable$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$SolverVariable$Type;

    static {
        int[] caseByOrdinal = new int[SolverVariable$Type.values().length];
        $SwitchMap$androidx$constraintlayout$core$SolverVariable$Type = caseByOrdinal;

        try {
            caseByOrdinal[SolverVariable$Type.UNRESTRICTED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$SolverVariable$Type[SolverVariable$Type.CONSTANT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$SolverVariable$Type[SolverVariable$Type.SLACK.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$SolverVariable$Type[SolverVariable$Type.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$SolverVariable$Type[SolverVariable$Type.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
