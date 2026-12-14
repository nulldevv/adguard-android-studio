package com.adguard.corelibs.proxy.webview;

import android.webkit.WebView;
import java.util.function.Function;

/** Initializes per-view state for request interception. */
public final class d implements Function<WebView, CoreWebClient.ViewInfo> {
    @Override
    public final CoreWebClient.ViewInfo apply(WebView view) {
        return CoreWebClient.n(view);
    }
}
