package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.util.AggregationType;

class NestedComplexPropertyIA$1 {
    private NestedComplexPropertyIA$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$util$AggregationType;

    static {
        int[] caseByOrdinal = new int[AggregationType.values().length];
        $SwitchMap$ch$qos$logback$core$util$AggregationType = caseByOrdinal;

        try {
            caseByOrdinal[AggregationType.NOT_FOUND.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$util$AggregationType[AggregationType.AS_BASIC_PROPERTY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$util$AggregationType[AggregationType.AS_BASIC_PROPERTY_COLLECTION.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$util$AggregationType[AggregationType.AS_COMPLEX_PROPERTY_COLLECTION.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$util$AggregationType[AggregationType.AS_COMPLEX_PROPERTY.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
