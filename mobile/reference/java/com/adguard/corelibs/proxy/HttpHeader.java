package com.adguard.corelibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public class HttpHeader {
    private final String name;
    private final String value;

    public HttpHeader(String str, String str2) {
        this.name = str;
        this.value = str2;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }
}
