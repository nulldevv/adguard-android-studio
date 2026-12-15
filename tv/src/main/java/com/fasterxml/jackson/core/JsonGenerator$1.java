package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.type.WritableTypeId$Inclusion;

/** JsonGenerator.java */
class JsonGenerator$1 {
    private JsonGenerator$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion;

    static {
        int[] caseByOrdinal = new int[WritableTypeId$Inclusion.values().length];
        $SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion = caseByOrdinal;

        try {
            caseByOrdinal[WritableTypeId$Inclusion.PARENT_PROPERTY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion[WritableTypeId$Inclusion.PAYLOAD_PROPERTY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion[WritableTypeId$Inclusion.METADATA_PROPERTY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion[WritableTypeId$Inclusion.WRAPPER_OBJECT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion[WritableTypeId$Inclusion.WRAPPER_ARRAY.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
