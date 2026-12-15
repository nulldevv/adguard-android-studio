package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonCreator$Mode;
import com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor;

/** BasicDeserializerFactory.java */
class BasicDeserializerFactory$1 {
    private BasicDeserializerFactory$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode;
    static final int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor;

    static {
        int[] caseByOrdinal = new int[ConstructorDetector$SingleArgConstructor.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor = caseByOrdinal;

        try {
            caseByOrdinal[ConstructorDetector$SingleArgConstructor.DELEGATING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor[ConstructorDetector$SingleArgConstructor.PROPERTIES
                .ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor[ConstructorDetector$SingleArgConstructor.REQUIRE_MODE
                .ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor[ConstructorDetector$SingleArgConstructor.HEURISTIC.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        caseByOrdinal = new int[JsonCreator$Mode.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode = caseByOrdinal;

        try {
            caseByOrdinal[JsonCreator$Mode.DELEGATING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode[JsonCreator$Mode.PROPERTIES.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode[JsonCreator$Mode.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }
    }
}
