package com.adguard.corelibs.network;

import java.io.Closeable;

public class FakeDns implements Closeable {
    private long nativePtr;
    private final Object nativePtrLock;

    public FakeDns(int i) {
        Object obj = new Object();
        this.nativePtrLock = obj;
        synchronized (obj) {
            this.nativePtr = init(i);
        }
    }

    private native void deinit(long j);

    private native int getListenPort(long j);

    private native long init(int i);

    private native long resolveDomain(long j, String str);

    private native String reverseResolve(long j, long j2);

    @Override
    public void close() {
        synchronized (this.nativePtrLock) {
            try {
                long j = this.nativePtr;
                if (j != 0) {
                    deinit(j);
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

    public String reverseResolve(long j) {
        String strReverseResolve;
        synchronized (this.nativePtrLock) {
            strReverseResolve = reverseResolve(this.nativePtr, j);
        }
        return strReverseResolve;
    }
}
