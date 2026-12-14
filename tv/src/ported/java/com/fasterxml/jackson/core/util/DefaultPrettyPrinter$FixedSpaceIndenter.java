package com.fasterxml.jackson.core.util;

/** DefaultPrettyPrinter.java */
public class DefaultPrettyPrinter$FixedSpaceIndenter extends com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter {
    public static final com.fasterxml.jackson.core.util.DefaultPrettyPrinter$FixedSpaceIndenter instance;

    static {
        com.fasterxml.jackson.core.util.DefaultPrettyPrinter$FixedSpaceIndenter fixedSpaceIndenter = new com.fasterxml.jackson.core.util.DefaultPrettyPrinter$FixedSpaceIndenter();
        instance = fixedSpaceIndenter;
    }

    public DefaultPrettyPrinter$FixedSpaceIndenter() {
        super();
    }

    public boolean isInline() {
        return true;
    }

    public void writeIndentation(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, int value) {
        jsonGenerator.writeRaw((char) 32);
    }
}
