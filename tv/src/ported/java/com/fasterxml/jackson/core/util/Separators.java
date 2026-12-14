package com.fasterxml.jackson.core.util;

/** Separators.java */
public class Separators implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final char arrayValueSeparator;
    private final char objectEntrySeparator;
    private final char objectFieldValueSeparator;

    public Separators() {
        this((char) 58, (char) 44, (char) 44);
    }

    public Separators(char value, char value2, char value3) {
        this.objectFieldValueSeparator = value;
        this.objectEntrySeparator = value2;
        this.arrayValueSeparator = value3;
    }

    public static com.fasterxml.jackson.core.util.Separators createDefaultInstance() {
        return new com.fasterxml.jackson.core.util.Separators();
    }

    public char getArrayValueSeparator() {
        return this.arrayValueSeparator;
    }

    public char getObjectEntrySeparator() {
        return this.objectEntrySeparator;
    }

    public char getObjectFieldValueSeparator() {
        return this.objectFieldValueSeparator;
    }

    public com.fasterxml.jackson.core.util.Separators withArrayValueSeparator(char value) {
        char value2 = this.arrayValueSeparator;
        if ((int) value2 != (int) value) {
            char value3 = this.objectFieldValueSeparator;
            char value4 = this.objectEntrySeparator;
            return new com.fasterxml.jackson.core.util.Separators(value3, value4, value);
        }
        return this;
    }

    public com.fasterxml.jackson.core.util.Separators withObjectEntrySeparator(char value) {
        char value2 = this.objectEntrySeparator;
        if ((int) value2 != (int) value) {
            char value3 = this.objectFieldValueSeparator;
            char value4 = this.arrayValueSeparator;
            return new com.fasterxml.jackson.core.util.Separators(value3, value, value4);
        }
        return this;
    }

    public com.fasterxml.jackson.core.util.Separators withObjectFieldValueSeparator(char value) {
        char value2 = this.objectFieldValueSeparator;
        if ((int) value2 != (int) value) {
            char value3 = this.objectEntrySeparator;
            char value4 = this.arrayValueSeparator;
            return new com.fasterxml.jackson.core.util.Separators(value, value3, value4);
        }
        return this;
    }
}
