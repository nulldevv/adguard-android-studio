package com.fasterxml.jackson.databind.cfg;

/** ConfigFeature.java */
public interface ConfigFeature {
    boolean enabledByDefault();

    boolean enabledIn(int value);

    int getMask();
}
