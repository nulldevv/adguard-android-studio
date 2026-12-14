package com.adguard.mobile.multikit.common.storage.zip;

/** Receives a chunk of ZIP output. */
@FunctionalInterface
public interface WriteCallback {
    void write(byte[] buffer, int length);
}
