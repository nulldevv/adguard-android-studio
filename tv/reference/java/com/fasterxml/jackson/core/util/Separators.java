package com.fasterxml.jackson.core.util;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class Separators implements Serializable {
    private static final long serialVersionUID = 1;
    private final char arrayValueSeparator;
    private final char objectEntrySeparator;
    private final char objectFieldValueSeparator;

    public Separators() {
        this(CoreConstants.COLON_CHAR, CoreConstants.COMMA_CHAR, CoreConstants.COMMA_CHAR);
    }

    public static Separators createDefaultInstance() {
        return new Separators();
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

    public Separators withArrayValueSeparator(char c9) {
        return this.arrayValueSeparator == c9 ? this : new Separators(this.objectFieldValueSeparator, this.objectEntrySeparator, c9);
    }

    public Separators withObjectEntrySeparator(char c9) {
        return this.objectEntrySeparator == c9 ? this : new Separators(this.objectFieldValueSeparator, c9, this.arrayValueSeparator);
    }

    public Separators withObjectFieldValueSeparator(char c9) {
        return this.objectFieldValueSeparator == c9 ? this : new Separators(c9, this.objectEntrySeparator, this.arrayValueSeparator);
    }

    public Separators(char c9, char c10, char c11) {
        this.objectFieldValueSeparator = c9;
        this.objectEntrySeparator = c10;
        this.arrayValueSeparator = c11;
    }
}
