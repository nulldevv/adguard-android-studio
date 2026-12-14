package com.adguard.mobile.multikit.common.storage.zip;

/** Receives ZIP entry information during archive traversal. */
@FunctionalInterface
public interface EntryInfoCallback {
    boolean onEntry(String path, long compressedSize, long uncompressedSize, boolean isDirectory);
}
