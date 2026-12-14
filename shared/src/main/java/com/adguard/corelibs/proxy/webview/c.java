package com.adguard.corelibs.proxy.webview;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;

/** Receives the result of an HTTP authentication request. */
public final class c implements BiConsumer<String, String> {
    public final CoreWebClient a;
    public final AtomicBoolean b;
    public final String c;
    public final AtomicBoolean d;

    public c(CoreWebClient client, AtomicBoolean done, String host, AtomicBoolean retry) {
        this.a = client;
        this.b = done;
        this.c = host;
        this.d = retry;
    }

    @Override
    public final void accept(String user, String value) {
        CoreWebClient.i(a, b, c, d, user, value);
    }
}
