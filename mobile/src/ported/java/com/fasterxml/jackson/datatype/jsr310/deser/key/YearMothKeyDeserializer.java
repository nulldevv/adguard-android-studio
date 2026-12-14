package com.fasterxml.jackson.datatype.jsr310.deser.key;

/** YearMothKeyDeserializer.java */
public class YearMothKeyDeserializer extends com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer {
    public static final com.fasterxml.jackson.datatype.jsr310.deser.key.YearMothKeyDeserializer INSTANCE;

    static {
        com.fasterxml.jackson.datatype.jsr310.deser.key.YearMothKeyDeserializer yearMothKeyDeserializer = new com.fasterxml.jackson.datatype.jsr310.deser.key.YearMothKeyDeserializer();
        INSTANCE = yearMothKeyDeserializer;
    }

    private YearMothKeyDeserializer() {
        super();
    }
}
