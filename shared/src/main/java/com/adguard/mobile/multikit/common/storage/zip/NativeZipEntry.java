package com.adguard.mobile.multikit.common.storage.zip;

import java.util.Arrays;
import java.util.Objects;

/** Field names and types are used by the native archive writer. */
public final class NativeZipEntry {
    private final int type;
    private final String pathInZip;
    private final String filePath;
    private final byte[] data;

    public NativeZipEntry(int type, String pathInZip, String filePath, byte[] data) {
        this.type = type;
        this.pathInZip = Objects.requireNonNull(pathInZip, "pathInZip");
        this.filePath = filePath;
        this.data = data;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof NativeZipEntry)) return false;
        NativeZipEntry entry = (NativeZipEntry) other;
        return type == entry.type && pathInZip.equals(entry.pathInZip)
                && Objects.equals(filePath, entry.filePath)
                && Arrays.equals(data, entry.data);
    }

    @Override
    public int hashCode() {
        int hash = 31 * type + pathInZip.hashCode();
        hash = 31 * hash + Objects.hashCode(filePath);
        return 31 * hash + Arrays.hashCode(data);
    }

    @Override
    public String toString() {
        return "NativeZipEntry(type=" + type + ", pathInZip=" + pathInZip
                + ", filePath=" + filePath + ", data=" + Arrays.toString(data) + ")";
    }
}
