package com.fasterxml.jackson.databind.deser;

/** DataFormatReaders.java */
public class DataFormatReaders$AccessorForReader extends com.fasterxml.jackson.core.format.InputAccessor$Std {
    public DataFormatReaders$AccessorForReader(java.io.InputStream inputStream, byte[] array) {
        super(inputStream, array);
    }

    public DataFormatReaders$AccessorForReader(byte[] array) {
        super(array);
    }

    public DataFormatReaders$AccessorForReader(byte[] array, int value, int value2) {
        super(array, value, value2);
    }

    public com.fasterxml.jackson.databind.deser.DataFormatReaders$Match createMatcher(com.fasterxml.jackson.databind.ObjectReader objectReader, com.fasterxml.jackson.core.format.MatchStrength matchStrength) {
        java.io.InputStream inputStream = this._in;
        byte[] array = this._buffer;
        int value = this._bufferedStart;
        int value2 = this._bufferedEnd;
        int value3 = (value2 - value);
        com.fasterxml.jackson.databind.deser.DataFormatReaders$Match match = new com.fasterxml.jackson.databind.deser.DataFormatReaders$Match(inputStream, array, value, value3, objectReader, matchStrength);
        return match;
    }
}
