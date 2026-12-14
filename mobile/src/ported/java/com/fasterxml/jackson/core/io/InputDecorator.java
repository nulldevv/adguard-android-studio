package com.fasterxml.jackson.core.io;

/** InputDecorator.java */
public abstract class InputDecorator implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public InputDecorator() {}

    public java.io.DataInput decorate(com.fasterxml.jackson.core.io.IOContext iOContext, java.io.DataInput dataInput) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public abstract java.io.InputStream decorate(com.fasterxml.jackson.core.io.IOContext iOContext, java.io.InputStream inputStream);

    public abstract java.io.InputStream decorate(com.fasterxml.jackson.core.io.IOContext iOContext, byte[] array, int value, int value2);

    public abstract java.io.Reader decorate(com.fasterxml.jackson.core.io.IOContext iOContext, java.io.Reader reader);
}
