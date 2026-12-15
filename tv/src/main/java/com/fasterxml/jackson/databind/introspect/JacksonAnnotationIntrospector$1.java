package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.annotation.JsonSerialize$Inclusion;

/** JacksonAnnotationIntrospector.java */
class JacksonAnnotationIntrospector$1 {
    private JacksonAnnotationIntrospector$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion;

    static {
        int[] caseByOrdinal = new int[JsonSerialize$Inclusion.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion = caseByOrdinal;

        try {
            caseByOrdinal[JsonSerialize$Inclusion.ALWAYS.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion[JsonSerialize$Inclusion.NON_NULL.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion[JsonSerialize$Inclusion.NON_DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion[JsonSerialize$Inclusion.NON_EMPTY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion[JsonSerialize$Inclusion.DEFAULT_INCLUSION.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
