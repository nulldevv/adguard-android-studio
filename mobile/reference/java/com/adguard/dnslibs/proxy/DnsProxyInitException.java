package com.adguard.dnslibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public class DnsProxyInitException extends RuntimeException {
    private final DnsProxy.InitErrorCode code;

    public DnsProxyInitException(DnsProxy.InitResult initResult) {
        super(initResult.description);
        this.code = initResult.code;
    }

    public DnsProxy.InitErrorCode getCode() {
        return this.code;
    }
}
