package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.node.JsonNodeType;

/** JsonNode.java */
class JsonNode$1 {
    private JsonNode$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$node$JsonNodeType;

    static {
        int[] caseByOrdinal = new int[JsonNodeType.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$node$JsonNodeType = caseByOrdinal;

        try {
            caseByOrdinal[JsonNodeType.ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$node$JsonNodeType[JsonNodeType.OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$node$JsonNodeType[JsonNodeType.MISSING.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
