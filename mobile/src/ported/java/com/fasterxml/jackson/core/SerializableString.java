package com.fasterxml.jackson.core;

/** SerializableString.java */
public interface SerializableString {
    int appendQuoted(char[] array, int value);

    int appendQuotedUTF8(byte[] array, int value);

    int appendUnquoted(char[] array, int value);

    int appendUnquotedUTF8(byte[] array, int value);

    char[] asQuotedChars();

    byte[] asQuotedUTF8();

    byte[] asUnquotedUTF8();

    int charLength();

    String getValue();

    int putQuotedUTF8(java.nio.ByteBuffer byteBuffer);

    int putUnquotedUTF8(java.nio.ByteBuffer byteBuffer);

    int writeQuotedUTF8(java.io.OutputStream outputStream);

    int writeUnquotedUTF8(java.io.OutputStream outputStream);
}
