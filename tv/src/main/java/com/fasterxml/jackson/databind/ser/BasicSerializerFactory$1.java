package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonInclude$Include;
import com.fasterxml.jackson.annotation.JsonFormat$Shape;

/** BasicSerializerFactory.java */
class BasicSerializerFactory$1 {
    private BasicSerializerFactory$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;

    static {
        int[] caseByOrdinal = new int[JsonInclude$Include.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include = caseByOrdinal;

        try {
            caseByOrdinal[JsonInclude$Include.NON_DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include[JsonInclude$Include.NON_ABSENT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include[JsonInclude$Include.NON_EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include[JsonInclude$Include.CUSTOM.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include[JsonInclude$Include.NON_NULL.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include[JsonInclude$Include.USE_DEFAULTS.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        caseByOrdinal = new int[JsonFormat$Shape.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape = caseByOrdinal;

        try {
            caseByOrdinal[JsonFormat$Shape.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape[JsonFormat$Shape.OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape[JsonFormat$Shape.ARRAY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }
    }
}
