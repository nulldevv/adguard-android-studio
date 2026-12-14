package com.fasterxml.jackson.databind.deser;

/** DataFormatReaders.java */
public class DataFormatReaders$Match {
    protected final byte[] _bufferedData;
    protected final int _bufferedLength;
    protected final int _bufferedStart;
    protected final com.fasterxml.jackson.databind.ObjectReader _match;
    protected final com.fasterxml.jackson.core.format.MatchStrength _matchStrength;
    protected final java.io.InputStream _originalStream;

    public DataFormatReaders$Match(java.io.InputStream inputStream, byte[] array, int value, int value2, com.fasterxml.jackson.databind.ObjectReader objectReader, com.fasterxml.jackson.core.format.MatchStrength matchStrength) {
        this._originalStream = inputStream;
        this._bufferedData = array;
        this._bufferedStart = value;
        this._bufferedLength = value2;
        this._match = objectReader;
        this._matchStrength = matchStrength;
    }

    public com.fasterxml.jackson.core.JsonParser createParserWithMatch() {
        com.fasterxml.jackson.databind.ObjectReader objectReader = this._match;
        if (objectReader != null) {
            com.fasterxml.jackson.core.JsonFactory jsonFactory = objectReader.getFactory();
            java.io.InputStream inputStream = this._originalStream;
            if (inputStream != null) {
                java.io.InputStream inputStream2 = this.getDataStream();
                return jsonFactory.createParser(inputStream2);
            }
            byte[] array = this._bufferedData;
            int value = this._bufferedStart;
            int value2 = this._bufferedLength;
            return jsonFactory.createParser(array, value, value2);
        }
        return null;
    }

    public java.io.InputStream getDataStream() {
        java.io.InputStream inputStream = this._originalStream;
        if (inputStream != null) {
            java.io.InputStream inputStream2 = this._originalStream;
            byte[] array = this._bufferedData;
            int value = this._bufferedStart;
            int value2 = this._bufferedLength;
            com.fasterxml.jackson.core.io.MergedStream mergedStream = new com.fasterxml.jackson.core.io.MergedStream((com.fasterxml.jackson.core.io.IOContext) null, inputStream2, array, value, value2);
            return mergedStream;
        }
        byte[] array2 = this._bufferedData;
        int value3 = this._bufferedStart;
        int value4 = this._bufferedLength;
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(array2, value3, value4);
        return byteArrayInputStream;
    }

    public com.fasterxml.jackson.core.format.MatchStrength getMatchStrength() {
        com.fasterxml.jackson.core.format.MatchStrength matchStrength = this._matchStrength;
        if (matchStrength != null) {
            return matchStrength;
        }
        return com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
    }

    public String getMatchedFormatName() {
        com.fasterxml.jackson.databind.ObjectReader objectReader = this._match;
        com.fasterxml.jackson.core.JsonFactory jsonFactory = objectReader.getFactory();
        return jsonFactory.getFormatName();
    }

    public com.fasterxml.jackson.databind.ObjectReader getReader() {
        return this._match;
    }

    public boolean hasMatch() {
        com.fasterxml.jackson.databind.ObjectReader objectReader = this._match;
        if (objectReader == null) {
            return false;
        }
        return true;
    }
}
