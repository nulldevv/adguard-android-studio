package com.adguard.corelibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public class TlsInfoEvent {
    public byte[] cert;
    public String cipher;
    public boolean ech;
    public boolean quic;
    public long sessionId;
    public int tlsVersion;

    public TlsInfoEvent(long j10, byte[] bArr, int i10, String str, boolean z9, boolean z10) {
        this.sessionId = j10;
        this.cert = bArr;
        this.tlsVersion = i10;
        this.cipher = str;
        this.ech = z9;
        this.quic = z10;
    }
}
