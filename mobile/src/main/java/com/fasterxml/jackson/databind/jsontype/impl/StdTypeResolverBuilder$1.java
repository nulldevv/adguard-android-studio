package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo$As;
import com.fasterxml.jackson.annotation.JsonTypeInfo$Id;

/** StdTypeResolverBuilder.java */
class StdTypeResolverBuilder$1 {
    private StdTypeResolverBuilder$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;

    static {
        int[] caseByOrdinal = new int[JsonTypeInfo$Id.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id = caseByOrdinal;

        try {
            caseByOrdinal[JsonTypeInfo$Id.DEDUCTION.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id[JsonTypeInfo$Id.CLASS.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id[JsonTypeInfo$Id.MINIMAL_CLASS.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id[JsonTypeInfo$Id.NAME.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id[JsonTypeInfo$Id.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id[JsonTypeInfo$Id.CUSTOM.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        caseByOrdinal = new int[JsonTypeInfo$As.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As = caseByOrdinal;

        try {
            caseByOrdinal[JsonTypeInfo$As.WRAPPER_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.PROPERTY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.WRAPPER_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.EXTERNAL_PROPERTY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.EXISTING_PROPERTY.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }
    }
}
