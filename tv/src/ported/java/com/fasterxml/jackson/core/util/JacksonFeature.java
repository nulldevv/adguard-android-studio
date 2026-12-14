package com.fasterxml.jackson.core.util;

/** JacksonFeature.java */
public interface JacksonFeature {
    boolean enabledByDefault();

    boolean enabledIn(int value);

    int getMask();
}
