package ch.qos.logback.core.pattern.parser;

import ch.qos.logback.core.pattern.parser.TokenStream$TokenizerState;

class TokenStream$1 {
    private TokenStream$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState;

    static {
        int[] caseByOrdinal = new int[TokenStream$TokenizerState.values().length];
        $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState = caseByOrdinal;

        try {
            caseByOrdinal[TokenStream$TokenizerState.LITERAL_STATE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenStream$TokenizerState.FORMAT_MODIFIER_STATE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenStream$TokenizerState.OPTION_STATE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenStream$TokenizerState.KEYWORD_STATE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$pattern$parser$TokenStream$TokenizerState[TokenStream$TokenizerState.RIGHT_PARENTHESIS_STATE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
