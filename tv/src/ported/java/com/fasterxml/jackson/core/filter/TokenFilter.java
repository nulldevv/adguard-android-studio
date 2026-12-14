package com.fasterxml.jackson.core.filter;

/** TokenFilter.java */
public class TokenFilter {
    public static final com.fasterxml.jackson.core.filter.TokenFilter INCLUDE_ALL;

    static {
        com.fasterxml.jackson.core.filter.TokenFilter tokenFilter = new com.fasterxml.jackson.core.filter.TokenFilter();
        INCLUDE_ALL = tokenFilter;
    }

    public TokenFilter() {}

    public boolean _includeScalar() {
        return true;
    }

    public void filterFinishArray() {

    }

    public void filterFinishObject() {

    }

    public com.fasterxml.jackson.core.filter.TokenFilter filterStartArray() {
        return this;
    }

    public com.fasterxml.jackson.core.filter.TokenFilter filterStartObject() {
        return this;
    }

    public boolean includeBinary() {
        return this._includeScalar();
    }

    public boolean includeBoolean(boolean flag) {
        return this._includeScalar();
    }

    public com.fasterxml.jackson.core.filter.TokenFilter includeElement(int value) {
        return this;
    }

    public boolean includeEmbeddedValue(Object object) {
        return this._includeScalar();
    }

    public boolean includeNull() {
        return this._includeScalar();
    }

    public boolean includeNumber(double value) {
        return this._includeScalar();
    }

    public boolean includeNumber(float value) {
        return this._includeScalar();
    }

    public boolean includeNumber(int value) {
        return this._includeScalar();
    }

    public boolean includeNumber(long value) {
        return this._includeScalar();
    }

    public boolean includeNumber(java.math.BigDecimal bigDecimal) {
        return this._includeScalar();
    }

    public boolean includeNumber(java.math.BigInteger bigInteger) {
        return this._includeScalar();
    }

    public com.fasterxml.jackson.core.filter.TokenFilter includeProperty(String text) {
        return this;
    }

    public boolean includeRawValue() {
        return this._includeScalar();
    }

    public com.fasterxml.jackson.core.filter.TokenFilter includeRootValue(int value) {
        return this;
    }

    public boolean includeString(java.io.Reader reader, int value) {
        return this._includeScalar();
    }

    public boolean includeString(String text) {
        return this._includeScalar();
    }

    public boolean includeValue(com.fasterxml.jackson.core.JsonParser jsonParser) {
        return this._includeScalar();
    }

    public String toString() {
        com.fasterxml.jackson.core.filter.TokenFilter tokenFilter = com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
        if (this != tokenFilter) {
            return super.toString();
        }
        return "TokenFilter.INCLUDE_ALL";
    }
}
