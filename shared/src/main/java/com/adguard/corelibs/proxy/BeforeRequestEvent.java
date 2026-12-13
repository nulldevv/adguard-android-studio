package com.adguard.corelibs.proxy;

public class BeforeRequestEvent {
    public String host;
    public String referer;
    public HttpHeaders requestHeaders;
    public long requestId;
    public long sessionId;
    public String url;

    public BeforeRequestEvent(long sessionId, long requestId, String url, String host, String referer, HttpHeaders requestHeaders) {
        this.sessionId = sessionId;
        this.requestId = requestId;
        this.url = url;
        this.host = host;
        this.referer = referer;
        this.requestHeaders = requestHeaders;
    }
}
