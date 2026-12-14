package com.fasterxml.jackson.core.io;

/** OutputDecorator.java */
public abstract class OutputDecorator implements java.io.Serializable {
    public OutputDecorator() {}

    public abstract java.io.OutputStream decorate(com.fasterxml.jackson.core.io.IOContext iOContext, java.io.OutputStream outputStream);

    public abstract java.io.Writer decorate(com.fasterxml.jackson.core.io.IOContext iOContext, java.io.Writer writer);
}
