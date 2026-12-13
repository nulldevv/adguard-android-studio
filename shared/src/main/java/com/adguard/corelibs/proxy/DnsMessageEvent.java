package com.adguard.corelibs.proxy;

public class DnsMessageEvent {
    public byte[] message;
    public short requestId;
    public long sessionId;

    public DnsMessageEvent(long sessionId, short requestId, byte[] message) {
        this.sessionId = sessionId;
        this.requestId = requestId;
        this.message = message;
    }
}
