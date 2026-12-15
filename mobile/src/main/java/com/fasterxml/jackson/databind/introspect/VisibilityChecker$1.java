package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.PropertyAccessor;

/** VisibilityChecker.java */
class VisibilityChecker$1 {
    private VisibilityChecker$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;

    static {
        int[] caseByOrdinal = new int[PropertyAccessor.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor = caseByOrdinal;

        try {
            caseByOrdinal[PropertyAccessor.GETTER.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.SETTER.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.CREATOR.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.FIELD.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.IS_GETTER.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.ALL.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
