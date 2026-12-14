package com.adguard.mobile.multikit.common.storage.zip;

/** Receives progress updates from ZIP operations. */
@FunctionalInterface
public interface ProgressCallback {
    void onProgress(double progress);
}
