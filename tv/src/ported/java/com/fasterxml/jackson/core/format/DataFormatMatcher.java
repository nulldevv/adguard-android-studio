package com.fasterxml.jackson.core.format;

/** DataFormatMatcher.java */
public class DataFormatMatcher {
    protected final byte[] _bufferedData;
    protected final int _bufferedLength;
    protected final int _bufferedStart;
    protected final com.fasterxml.jackson.core.JsonFactory _match;
    protected final com.fasterxml.jackson.core.format.MatchStrength _matchStrength;
    protected final java.io.InputStream _originalStream;

    public DataFormatMatcher(java.io.InputStream inputStream, byte[] array, int value, int value2, com.fasterxml.jackson.core.JsonFactory jsonFactory, com.fasterxml.jackson.core.format.MatchStrength matchStrength) {
        this._originalStream = inputStream;
        this._bufferedData = array;
        this._bufferedStart = value;
        this._bufferedLength = value2;
        this._match = jsonFactory;
        this._matchStrength = matchStrength;
        int value3 = (value | value2);
        if (value3 < 0) {
            Integer integer = Integer.valueOf(value);
            Integer integer2 = Integer.valueOf(value2);
            int length = array.length;
            Integer integer3 = Integer.valueOf(length);
            Object[] array2 = new Object[] {integer, integer2, integer3};
            String text = String.format("Illegal start/length (%d/%d) wrt input array of %d bytes", array2);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value4 = (value + value2);
        int length2 = array.length;
        if (value4 > length2) {
            Integer integer4 = Integer.valueOf(value);
            Integer integer5 = Integer.valueOf(value2);
            int length3 = array.length;
            Integer integer6 = Integer.valueOf(length3);
            Object[] array3 = new Object[] {integer4, integer5, integer6};
            String text2 = String.format("Illegal start/length (%d/%d) wrt input array of %d bytes", array3);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
    }

    public com.fasterxml.jackson.core.JsonParser createParserWithMatch() {
        com.fasterxml.jackson.core.JsonFactory jsonFactory = this._match;
        if (jsonFactory != null) {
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

    public com.fasterxml.jackson.core.JsonFactory getMatch() {
        return this._match;
    }

    public com.fasterxml.jackson.core.format.MatchStrength getMatchStrength() {
        com.fasterxml.jackson.core.format.MatchStrength matchStrength = this._matchStrength;
        if (matchStrength != null) {
            return matchStrength;
        }
        return com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
    }

    public String getMatchedFormatName() {
        boolean flag = this.hasMatch();
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.core.JsonFactory jsonFactory = this.getMatch();
        String text = jsonFactory.getFormatName();
        return text;
    }

    public boolean hasMatch() {
        com.fasterxml.jackson.core.JsonFactory jsonFactory = this._match;
        if (jsonFactory == null) {
            return false;
        }
        return true;
    }
}
