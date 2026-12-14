package com.adguard.corelibs.proxy.webview;

import android.webkit.WebView;
import java.util.function.Function;

/** Initializes per-view state for history updates. */
public final class b implements Function<WebView, CoreWebClient.ViewInfo> {
    @Override
    public final CoreWebClient.ViewInfo apply(WebView view) {
        return CoreWebClient.u(view);
    }
}
