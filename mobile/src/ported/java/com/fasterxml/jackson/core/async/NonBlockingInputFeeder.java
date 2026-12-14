package com.fasterxml.jackson.core.async;

/** NonBlockingInputFeeder.java */
public interface NonBlockingInputFeeder {
    void endOfInput();

    boolean needMoreInput();
}
