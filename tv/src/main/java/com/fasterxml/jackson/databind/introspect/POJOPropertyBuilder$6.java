package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonProperty$Access;

/** POJOPropertyBuilder.java */
class POJOPropertyBuilder$6 {
    private POJOPropertyBuilder$6() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonProperty$Access;

    static {
        int[] caseByOrdinal = new int[JsonProperty$Access.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonProperty$Access = caseByOrdinal;

        try {
            caseByOrdinal[JsonProperty$Access.READ_ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonProperty$Access[JsonProperty$Access.READ_WRITE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonProperty$Access[JsonProperty$Access.WRITE_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonProperty$Access[JsonProperty$Access.AUTO.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
