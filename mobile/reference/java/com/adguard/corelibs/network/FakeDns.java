package com.adguard.corelibs.network;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public class FakeDns implements Closeable {
    private long nativePtr;
    private final Object nativePtrLock;

    public FakeDns(int i10) {
        Object obj = new Object();
        this.nativePtrLock = obj;
        synchronized (obj) {
            this.nativePtr = init(i10);
        }
    }

    private native void deinit(long j10);

    private native int getListenPort(long j10);

    private native long init(int i10);

    private native long resolveDomain(long j10, String str);

    private native String reverseResolve(long j10, long j11);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.nativePtrLock) {
            try {
                long j10 = this.nativePtr;
                if (j10 != 0) {
                    deinit(j10);
                    this.nativePtr = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getListenPort() {
        int listenPort;
        synchronized (this.nativePtrLock) {
            listenPort = getListenPort(this.nativePtr);
        }
        return listenPort;
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    public long resolveDomain(String str) {
        long jResolveDomain;
        synchronized (this.nativePtrLock) {
            jResolveDomain = resolveDomain(this.nativePtr, str);
        }
        return jResolveDomain;
    }

    public String reverseResolve(long j10) {
        String strReverseResolve;
        synchronized (this.nativePtrLock) {
            strReverseResolve = reverseResolve(this.nativePtr, j10);
        }
        return strReverseResolve;
    }
}
