package ch.qos.logback.core.subst;

class Parser$1 {
    private Parser$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$subst$Token$Type;

    static {
        int[] caseByOrdinal = new int[Token$Type.values().length];
        $SwitchMap$ch$qos$logback$core$subst$Token$Type = caseByOrdinal;

        try {
            caseByOrdinal[Token$Type.LITERAL.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$subst$Token$Type[Token$Type.CURLY_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$subst$Token$Type[Token$Type.START.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
