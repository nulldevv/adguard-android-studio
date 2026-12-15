package ch.qos.logback.core.subst;

class Tokenizer$1 {
    private Tokenizer$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState;

    static {
        int[] caseByOrdinal = new int[Tokenizer$TokenizerState.values().length];
        $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState = caseByOrdinal;

        try {
            caseByOrdinal[Tokenizer$TokenizerState.LITERAL_STATE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[Tokenizer$TokenizerState.START_STATE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$subst$Tokenizer$TokenizerState[Tokenizer$TokenizerState.DEFAULT_VAL_STATE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
