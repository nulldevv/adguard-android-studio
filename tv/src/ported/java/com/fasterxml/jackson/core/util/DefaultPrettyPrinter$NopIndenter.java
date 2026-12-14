package com.fasterxml.jackson.core.util;

/** DefaultPrettyPrinter.java */
public class DefaultPrettyPrinter$NopIndenter implements com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter, java.io.Serializable {
    public static final com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter instance;

    static {
        com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter nopIndenter = new com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter();
        instance = nopIndenter;
    }

    public DefaultPrettyPrinter$NopIndenter() {}

    public boolean isInline() {
        return true;
    }

    public void writeIndentation(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, int value) {

    }
}
