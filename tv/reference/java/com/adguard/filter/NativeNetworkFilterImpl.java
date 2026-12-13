package com.adguard.filter;

/* JADX INFO: loaded from: classes.dex */
public class NativeNetworkFilterImpl implements NativeNetworkFilter {
    private long nativePtr;

    public NativeNetworkFilterImpl() {
        this.nativePtr = createNativeNetworkFilter();
    }

    private native boolean addRule(long j9, String str, int i9);

    private void checkOpen() {
        if (this.nativePtr == 0) {
            throw new IllegalStateException("Network filter is already closed");
        }
    }

    private native void clearRules(long j9);

    private native long createNativeNetworkFilter();

    private static native void free(long j9);

    private native NativeFilterRule match(long j9, String str, String str2);

    private native void removeRule(long j9, String str);

    public synchronized boolean addRule(String str) {
        checkOpen();
        if (str == null) {
            throw new IllegalArgumentException("ruleText");
        }
        return addRule(this.nativePtr, str, 0);
    }

    public synchronized void clear() {
        checkOpen();
        clearRules(this.nativePtr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        long j9 = this.nativePtr;
        this.nativePtr = 0L;
        free(j9);
    }

    @Override // com.adguard.filter.NativeNetworkFilter
    public synchronized NativeFilterRule match(String str, String str2) {
        checkOpen();
        if (str == null) {
            throw new IllegalArgumentException("ipAddress");
        }
        return match(this.nativePtr, str, str2);
    }

    public synchronized void removeRule(String str) {
        checkOpen();
        if (str == null) {
            throw new IllegalArgumentException("ruleText");
        }
        removeRule(this.nativePtr, str);
    }

    private NativeNetworkFilterImpl(long j9) {
        if (j9 != 0) {
            this.nativePtr = j9;
            return;
        }
        throw new IllegalArgumentException("nativePtr");
    }

    public synchronized boolean addRule(String str, int i9) {
        checkOpen();
        if (str != null) {
        } else {
            throw new IllegalArgumentException("ruleText");
        }
        return addRule(this.nativePtr, str, i9);
    }
}
