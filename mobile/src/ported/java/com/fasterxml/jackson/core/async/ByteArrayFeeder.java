package com.fasterxml.jackson.core.async;

/** ByteArrayFeeder.java */
public interface ByteArrayFeeder extends com.fasterxml.jackson.core.async.NonBlockingInputFeeder {
    void feedInput(byte[] array, int value, int value2);
}
