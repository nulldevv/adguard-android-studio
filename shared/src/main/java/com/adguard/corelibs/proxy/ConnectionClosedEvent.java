package com.adguard.corelibs.proxy;

public class ConnectionClosedEvent {
    public long bytesReceived;
    public long bytesSent;
    public long id;
    public long msElapsedOnClose;
    public long msOpenTimestamp;

    public ConnectionClosedEvent(long id, long msOpenTimestamp, long msElapsedOnClose, long bytesSent, long bytesReceived) {
        this.id = id;
        this.msOpenTimestamp = msOpenTimestamp;
        this.msElapsedOnClose = msElapsedOnClose;
        this.bytesSent = bytesSent;
        this.bytesReceived = bytesReceived;
    }
}
