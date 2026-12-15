package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility;

/** JsonAutoDetect.java */
class JsonAutoDetect$1 {
    private JsonAutoDetect$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;

    static {
        int[] caseByOrdinal = new int[PropertyAccessor.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor = caseByOrdinal;

        try {
            caseByOrdinal[PropertyAccessor.CREATOR.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.FIELD.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.GETTER.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.IS_GETTER.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.SETTER.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor[PropertyAccessor.ALL.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        caseByOrdinal = new int[JsonAutoDetect$Visibility.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility = caseByOrdinal;

        try {
            caseByOrdinal[JsonAutoDetect$Visibility.ANY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility[JsonAutoDetect$Visibility.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility[JsonAutoDetect$Visibility.NON_PRIVATE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility[JsonAutoDetect$Visibility.PROTECTED_AND_PUBLIC.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility[JsonAutoDetect$Visibility.PUBLIC_ONLY.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }
    }
}
