package com.fasterxml.jackson.core;

/** FormatFeature.java */
public interface FormatFeature extends com.fasterxml.jackson.core.util.JacksonFeature {
    boolean enabledByDefault();

    boolean enabledIn(int value);

    int getMask();
}
