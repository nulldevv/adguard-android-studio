package lowered.v2;

/** CoreWebViewClient.kt (v2.g) */
public final class CoreWebViewClient {
    /** Lv2/g$a; */
    public static Object j;
    /** LC3/a; */
    public static Object k;
    public String namespaceId;
    /** Lkotlin/jvm/functions/Function1; */
    public Object browserDialogListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.v2.CoreWebViewClient$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v2.CoreWebViewClient$a) o0).$init(o1);
        api.v2.CoreWebViewClient.j = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.v2.CoreWebViewClient.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.v2.CoreWebViewClient.k = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object namespaceId, Object proxyFilter, Object settings, Object browserDialogListener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "namespaceId";
        api.kotlin.jvm.internal.Intrinsics.g(namespaceId, o0);
        o0 = "proxyFilter";
        api.kotlin.jvm.internal.Intrinsics.g(proxyFilter, o0);
        o0 = "settings";
        api.kotlin.jvm.internal.Intrinsics.g(settings, o0);
        i0 = 2;
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) self).$init(i0, proxyFilter, settings);
        ((api.v2.CoreWebViewClient) self).namespaceId = namespaceId;
        ((api.v2.CoreWebViewClient) self).browserDialogListener = browserDialogListener;
        return;
    }

    /** K(Landroid/webkit/WebView;Lv2/g;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        api.v2.CoreWebViewClient.x0(arg1, arg2);
        return;
    }

    /** x0(Landroid/webkit/WebView;Lv2/g;)V */
    public static void x0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.android.webkit.WebView) arg1).getUrl();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.v2.CoreWebViewClient) arg2).browserDialogListener;
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    o0 = api.v2.PrivateBrowserDialog$h.$allocate();
                    ((api.v2.PrivateBrowserDialog$h) o0).$init(arg1);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                case 3:
                    return;
            }
        }
    }

    /** N(Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo; */
    public static Object N(Object self, Object view) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (view == null) { block = 2; continue; }
                case 1:
                    view = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) self).getViewInfo(view);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    return view;
            }
        }
    }

    /** R(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void R(Object self, Object context, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o1, url);
                    o1 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.class;
                    ((api.android.content.Intent) o0).setClass(context, o1);
                    i1 = 0x10000000;
                    ((api.android.content.Intent) o0).addFlags(i1);
                case 1:
                    try {
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o0 = api.v2.CoreWebViewClient.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to open AdGuardSchemeSortingActivity with data: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(url);
                    url = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).error(url, context);
                case 4:
                    return;
            }
        }
    }

    /** X(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void X(Object self, Object context, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o1, url);
                    o1 = ((api.android.content.Context) context).getPackageManager();
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.android.content.pm.PackageManager) o1).queryIntentActivities(o0, i2);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    context = api.v2.CoreWebViewClient.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No application found to handle URL: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(url);
                    url = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) context).warn(url);
                    return;
                case 5:
                    try {
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    context = caughtError;
                    url = api.v2.CoreWebViewClient.k;
                    o0 = "Failed to open AdGuard VPN";
                    ((api.C3.AsyncLoggerDecorator) url).error(o0, context);
                case 8:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) self).setProxyFilter(o0);
        ((api.v2.CoreWebViewClient) self).browserDialogListener = o0;
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) self).$parent$close();
        return;
    }

    /** f0(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void f0(Object self, Object context, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.net.Uri) url).$toString();
                        i1 = 1;
                        o0 = api.android.content.Intent.parseUri(o0, i1);
                        o1 = "android.intent.category.BROWSABLE";
                        ((api.android.content.Intent) o0).addCategory(o1);
                        i1 = 0;
                        o1 = null;
                        ((api.android.content.Intent) o0).setSelector(o1);
                        i1 = 0x10000000;
                        ((api.android.content.Intent) o0).addFlags(i1);
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 4; continue;
                case 2:
                    context = caughtError;
                    o0 = api.v2.CoreWebViewClient.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to handle intent scheme URL: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(url);
                    url = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).error(url, context);
                    block = 4; continue;
                case 3:
                    context = api.v2.CoreWebViewClient.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No application found to handle intent scheme URL: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(url);
                    url = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) context).warn(url);
                case 4:
                    return;
            }
        }
    }

    /** l0(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void l0(Object self, Object context, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.VIEW";
                    ((api.android.content.Intent) o0).$init$2(o1, url);
                    i1 = 0x10000000;
                    ((api.android.content.Intent) o0).addFlags(i1);
                case 1:
                    try {
                        ((api.android.content.Context) context).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    context = caughtError;
                    o0 = api.v2.CoreWebViewClient.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to handle custom scheme URL: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(url);
                    url = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).error(url, context);
                    block = 5; continue;
                case 4:
                    context = api.v2.CoreWebViewClient.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No application found to handle URL: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(url);
                    url = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) context).warn(url);
                case 5:
                    return;
            }
        }
    }

    /** onReceivedCoreHttpAuthRequest(Landroid/webkit/WebView;Ljava/util/function/BiConsumer;Ljava/lang/String;Ljava/lang/String;)V */
    public static void onReceivedCoreHttpAuthRequest(Object self, Object view, Object handler, Object host, Object realm) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    realm = ((api.v2.CoreWebViewClient) self).browserDialogListener;
                    if (realm == null) { block = 2; continue; }
                case 1:
                    o0 = api.v2.PrivateBrowserDialog$f.$allocate();
                    o1 = api.v2.CoreWebViewClient$b.$allocate();
                    ((api.v2.CoreWebViewClient$b) o1).$init(handler);
                    ((api.v2.PrivateBrowserDialog$f) o0).$init(view, o1, host);
                    view = ((api.kotlin.jvm.functions.Function1) realm).invoke(o0);
                    view = bridge.Runtime.cast(view, api.java.lang.Boolean.class);
                case 2:
                    return;
            }
        }
    }

    /** onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V */
    public static void onReceivedError(Object self, Object view, Object request, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.webkit.WebViewClient) self).$parent$onReceivedError(view, request, arg3);
                    if (request == null) { block = 7; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.v2.CoreWebViewClient.k;
                    request = ((api.android.webkit.WebResourceRequest) request).getUrl();
                    o1 = ((api.android.webkit.WebResourceError) arg3).getDescription();
                    iA3 = ((api.android.webkit.WebResourceError) arg3).getErrorCode();
                    if (view == null) { block = 5; continue; }
                case 4:
                    view = ((api.android.webkit.WebView) view).getUrl();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    view = null;
                case 6:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "An error occurred while loading ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(request);
                    request = ": [description=";
                    ((api.java.lang.StringBuilder) o2).append(request);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    request = ", code=";
                    ((api.java.lang.StringBuilder) o2).append(request);
                    ((api.java.lang.StringBuilder) o2).append(iA3);
                    request = "], currentUrl = ";
                    ((api.java.lang.StringBuilder) o2).append(request);
                    ((api.java.lang.StringBuilder) o2).append(view);
                    view = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(view);
                case 7:
                    return;
            }
        }
    }

    /** onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z */
    public static int onRenderProcessGone(Object self, Object view, Object detail) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "detail";
                    api.kotlin.jvm.internal.Intrinsics.g(detail, o0);
                    iA2 = ((api.android.webkit.RenderProcessGoneDetail) detail).didCrash();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    view = null;
                    return iA1;
                case 2:
                    detail = api.v2.CoreWebViewClient.k;
                    o0 = "Handle killed webView\'s render process";
                    ((api.C3.AsyncLoggerDecorator) detail).error(o0);
                    detail = ((api.android.view.View) view).getParent();
                    i0 = (detail instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    detail = bridge.Runtime.cast(detail, api.android.view.ViewGroup.class);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    detail = null;
                case 5:
                    if (detail == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewGroup) detail).removeView(view);
                case 7:
                    ((api.android.webkit.WebView) view).destroy();
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** p0(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void p0(Object self, Object context, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (context != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.net.Uri) url).getScheme();
                    if (o0 == null) { block = 15; continue; }
                case 3:
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    i2 = -1183762788;
                    if (i1 == i2) { block = 12; continue; }
                case 4:
                    i2 = -1144835998;
                    if (i1 == i2) { block = 9; continue; }
                case 5:
                    i2 = 0x1f5d2552;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    block = 15; continue;
                case 7:
                    o1 = "adguardvpn";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 15; continue; }
                case 8:
                    ((api.v2.CoreWebViewClient) self).X(context, url);
                    block = 16; continue;
                case 9:
                    o1 = "adguard";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    ((api.v2.CoreWebViewClient) self).R(context, url);
                    block = 16; continue;
                case 12:
                    o1 = "intent";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    ((api.v2.CoreWebViewClient) self).f0(context, url);
                    block = 16; continue;
                case 15:
                    ((api.v2.CoreWebViewClient) self).l0(context, url);
                case 16:
                    return;
            }
        }
    }

    /** s0(Lkotlin/jvm/functions/Function1;)V */
    public static void s0(Object self, Object browserDialogListener) throws Throwable {
        ((api.v2.CoreWebViewClient) self).browserDialogListener = browserDialogListener;
        return;
    }

    /** shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse; */
    public static Object shouldInterceptRequest(Object self, Object view, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "toString(...)";
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    try {
                        o3 = ((api.android.webkit.WebResourceRequest) arg2).getUrl();
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        view = caughtError;
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o3 = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        if (o3 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        view = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) self).$parent$shouldInterceptRequest(view, arg2);
                        return view;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.android.net.Uri) o3).$toString();
                        api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                        o5 = "youtubei/v1/share/get_share_panel";
                        i6 = 2;
                        i4 = api.N8.o.P(o4, o5, i1, i6, o2);
                        i5 = 1;
                        if (i4 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.android.net.Uri) o3).$toString();
                        api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                        o0 = "youtubei/v1/share/get_web_player_share_panel";
                        i0 = api.N8.o.P(o4, o0, i1, i6, o2);
                        if (i0 == 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        i0 = i1;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        i0 = i5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.android.net.Uri) o3).getScheme();
                        o6 = "http";
                        i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o6);
                        if (i4 != 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.android.net.Uri) o3).getScheme();
                        o6 = "https";
                        i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    if (i4 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i5 = i1;
                case 16:
                    o4 = "getBytes(...)";
                    o6 = "{ }";
                    o7 = "utf-8";
                    o8 = "application/json";
                    if (i0 == 0) { block = 20; continue; }
                case 17:
                    if (view == null) { block = 19; continue; }
                case 18:
                    try {
                        arg2 = api.v2.f.$allocate();
                        ((api.v2.f) arg2).$init(view, self);
                        ((api.android.view.View) view).post(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 19:
                    try {
                        view = api.android.webkit.WebResourceResponse.$allocate();
                        arg2 = api.java.io.ByteArrayInputStream.$allocate();
                        o0 = api.N8.Charsets.b;
                        o0 = ((api.java.lang.String) o6).getBytes(o0);
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                        ((api.java.io.ByteArrayInputStream) arg2).$init(o0);
                        ((api.android.webkit.WebResourceResponse) view).$init(o8, o7, arg2);
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 20:
                    try {
                        if (i5 == 0) { block = 25; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 21:
                    try {
                        if (view == null) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 22:
                    try {
                        view = ((api.android.view.View) view).getContext();
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 23:
                    try {
                        view = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 24:
                    try {
                        ((api.v2.CoreWebViewClient) self).p0(view, o3);
                        view = api.android.webkit.WebResourceResponse.$allocate();
                        arg2 = api.java.io.ByteArrayInputStream.$allocate();
                        o0 = api.N8.Charsets.b;
                        o0 = ((api.java.lang.String) o6).getBytes(o0);
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                        ((api.java.io.ByteArrayInputStream) arg2).$init(o0);
                        ((api.android.webkit.WebResourceResponse) view).$init(o8, o7, arg2);
                        block = 28; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 25:
                    try {
                        view = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) self).$parent$shouldInterceptRequest(view, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 26:
                    block = 28; continue;
                case 27:
                    arg2 = api.v2.CoreWebViewClient.k;
                    o0 = "Failed to intercept request";
                    ((api.C3.AsyncLoggerDecorator) arg2).error(o0, view);
                    view = api.android.webkit.WebResourceResponse.$allocate();
                    arg2 = api.java.io.ByteArrayInputStream.$allocate();
                    o0 = new byte[i1];
                    ((api.java.io.ByteArrayInputStream) arg2).$init(o0);
                    ((api.android.webkit.WebResourceResponse) view).$init(o2, o2, arg2);
                case 28:
                    return view;
            }
        }
    }

    /** shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z */
    public static int shouldOverrideUrlLoading(Object self, Object view, Object request) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (request == null) { block = 2; continue; }
                case 1:
                    request = ((api.android.webkit.WebResourceRequest) request).getUrl();
                    block = 3; continue;
                case 2:
                    request = o0;
                case 3:
                    i1 = 1;
                    if (request != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    if (view == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.android.view.View) view).getContext();
                    o4 = o2;
                    block = 8; continue;
                case 7:
                    o4 = o0;
                case 8:
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o2 = ((api.android.net.Uri) request).getScheme();
                    o3 = "market";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = request;
                    block = 13; continue;
                case 12:
                    o2 = o0;
                case 13:
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    o0 = "id";
                    o0 = ((api.android.net.Uri) o2).getQueryParameter(o0);
                case 15:
                    o5 = o0;
                    if (o5 == null) { block = 22; continue; }
                case 16:
                    view = ((api.android.content.Context) o4).getPackageManager();
                    view = ((api.android.content.pm.PackageManager) view).getLaunchIntentForPackage(o5);
                    if (view == null) { block = 21; continue; }
                case 17:
                    try {
                        ((api.android.content.Context) o4).startActivity(view);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    view = caughtError;
                    request = api.v2.CoreWebViewClient.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Failed to open app with package name ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) request).error(o0, view);
                case 20:
                    return i1;
                case 21:
                    o3 = api.g5.Navigation.a;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.g5.Navigation.D(o3, o4, o5, o6, i7, o8);
                    return i1;
                case 22:
                    o0 = ((api.android.net.Uri) request).getScheme();
                    o2 = "http";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 25; continue; }
                case 23:
                    o0 = ((api.android.net.Uri) request).getScheme();
                    o2 = "https";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    view = api.v2.CoreWebViewClient.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Custom scheme detected: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(request);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) view).debug(o0);
                    ((api.v2.CoreWebViewClient) self).p0(o4, request);
                    return i1;
                case 25:
                    request = ((api.android.net.Uri) request).$toString();
                    ((api.android.webkit.WebView) view).loadUrl(request);
                    iA1 = 0;
                    view = null;
                    return iA1;
            }
        }
    }
}
