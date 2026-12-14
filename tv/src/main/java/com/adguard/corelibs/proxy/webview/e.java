package com.adguard.corelibs.proxy.webview;

import android.webkit.WebView;

/** Loads a redirected URL on the WebView thread. */
public final class e implements Runnable {
    public final WebView e;
    public final String i;

    public e(WebView view, String url) {
        this.e = view;
        this.i = url;
    }

    @Override
    public final void run() {
        CoreWebClient.B(e, i);
    }
}
