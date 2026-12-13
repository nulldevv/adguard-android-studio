package com.adguard.corelibs.proxy;

public class TlsInfoEvent {
    public byte[] cert;
    public String cipher;
    public boolean ech;
    public boolean quic;
    public long sessionId;
    public int tlsVersion;

    public TlsInfoEvent(long sessionId, byte[] cert, int tlsVersion, String cipher, boolean ech, boolean quic) {
        this.sessionId = sessionId;
        this.cert = cert;
        this.tlsVersion = tlsVersion;
        this.cipher = cipher;
        this.ech = ech;
        this.quic = quic;
    }
}
