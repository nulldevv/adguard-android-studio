package com.adguard.corelibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public class ConnectionClosedEvent {
    public long bytesReceived;
    public long bytesSent;

    /* JADX INFO: renamed from: id */
    public long f24964id;
    public long msElapsedOnClose;
    public long msOpenTimestamp;

    public ConnectionClosedEvent(long j10, long j11, long j12, long j13, long j14) {
        this.f24964id = j10;
        this.msOpenTimestamp = j11;
        this.msElapsedOnClose = j12;
        this.bytesSent = j13;
        this.bytesReceived = j14;
    }
}
