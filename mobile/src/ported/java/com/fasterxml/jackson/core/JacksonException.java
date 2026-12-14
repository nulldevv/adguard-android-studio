package com.fasterxml.jackson.core;

/** JacksonException.java */
public abstract class JacksonException extends java.io.IOException {
    private static final long serialVersionUID = 123L;

    public JacksonException(String text) {
        super(text);
    }

    public JacksonException(String text, Throwable throwable) {
        super(text, throwable);
    }

    public JacksonException(Throwable throwable) {
        super(throwable);
    }

    public abstract com.fasterxml.jackson.core.JsonLocation getLocation();

    public abstract String getOriginalMessage();

    public abstract Object getProcessor();
}
