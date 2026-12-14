package com.fasterxml.jackson.core.async;

/** ByteBufferFeeder.java */
public interface ByteBufferFeeder extends com.fasterxml.jackson.core.async.NonBlockingInputFeeder {
    void feedInput(java.nio.ByteBuffer byteBuffer);
}
