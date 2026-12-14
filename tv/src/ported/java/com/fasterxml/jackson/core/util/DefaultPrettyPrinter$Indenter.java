package com.fasterxml.jackson.core.util;

/** DefaultPrettyPrinter.java */
public interface DefaultPrettyPrinter$Indenter {
    boolean isInline();

    void writeIndentation(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, int value);
}
