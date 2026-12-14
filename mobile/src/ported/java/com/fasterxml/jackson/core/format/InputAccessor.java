package com.fasterxml.jackson.core.format;

/** InputAccessor.java */
public interface InputAccessor {
    boolean hasMoreBytes();

    byte nextByte();

    void reset();
}
