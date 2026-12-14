package com.adguard.corelibs.proxy.webview;

import android.webkit.WebView;
import java.util.concurrent.atomic.AtomicBoolean;

/** Requests HTTP authentication on the WebView thread. */
public final class f implements Runnable {
    public final CoreWebClient e;
    public final WebView i;
    public final AtomicBoolean j;
    public final String k;
    public final AtomicBoolean l;
    public final String m;

    public f(CoreWebClient client, WebView view, AtomicBoolean done,
             String host, AtomicBoolean retry, String realm) {
        this.e = client;
        this.i = view;
        this.j = done;
        this.k = host;
        this.l = retry;
        this.m = realm;
    }

    @Override
    public final void run() {
        CoreWebClient.o(e, i, j, k, l, m);
    }
}
