package com.adguard.corelibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public class BeforeRequestEvent {
    public String host;
    public String referer;
    public HttpHeaders requestHeaders;
    public long requestId;
    public long sessionId;
    public String url;

    public BeforeRequestEvent(long j10, long j11, String str, String str2, String str3, HttpHeaders httpHeaders) {
        this.sessionId = j10;
        this.requestId = j11;
        this.url = str;
        this.host = str2;
        this.referer = str3;
        this.requestHeaders = httpHeaders;
    }
}
