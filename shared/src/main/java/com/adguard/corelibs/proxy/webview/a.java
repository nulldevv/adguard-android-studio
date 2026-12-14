package com.adguard.corelibs.proxy.webview;

import android.webkit.WebView;
import java.util.function.Function;

/** Initializes per-view state for view lookup. */
public final class a implements Function<WebView, CoreWebClient.ViewInfo> {
    @Override
    public final CoreWebClient.ViewInfo apply(WebView view) {
        return CoreWebClient.f(view);
    }
}
