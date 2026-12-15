package androidx.constraintlayout.core.parser;

/** CLToken.java */
class CLToken$1 {
    private CLToken$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type;

    static {
        int[] caseByOrdinal = new int[CLToken$Type.values().length];
        $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type = caseByOrdinal;

        try {
            caseByOrdinal[CLToken$Type.TRUE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[CLToken$Type.FALSE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[CLToken$Type.NULL.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[CLToken$Type.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
