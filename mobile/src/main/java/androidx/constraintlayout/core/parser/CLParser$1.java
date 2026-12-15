package androidx.constraintlayout.core.parser;

import androidx.constraintlayout.core.parser.CLParser$TYPE;

/** CLParser.java */
class CLParser$1 {
    private CLParser$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE;

    static {
        int[] caseByOrdinal = new int[CLParser$TYPE.values().length];
        $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE = caseByOrdinal;

        try {
            caseByOrdinal[CLParser$TYPE.OBJECT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[CLParser$TYPE.ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[CLParser$TYPE.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[CLParser$TYPE.NUMBER.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[CLParser$TYPE.KEY.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[CLParser$TYPE.TOKEN.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
