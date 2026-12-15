package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonInclude$Include;

/** ReferenceTypeSerializer.java */
class ReferenceTypeSerializer$1 {
    private ReferenceTypeSerializer$1() {}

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
            $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include[JsonInclude$Include.ALWAYS.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
