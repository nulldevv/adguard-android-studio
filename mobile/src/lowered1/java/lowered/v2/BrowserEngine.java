package lowered.v2;

/** BrowserEngine.kt (v2.c) */
public final class BrowserEngine {
    /** Lv2/c$b; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** LO0/a; */
    public Object browserManager;
    /** Lv2/c$a; */
    public Object sessions;
    /** LN8/k; */
    public Object domainMatcher;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v2.BrowserEngine$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v2.BrowserEngine$b) o0).$init(o1);
        api.v2.BrowserEngine.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.v2.BrowserEngine.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.v2.BrowserEngine.e = o0;
        return;
    }

    /** <init>(LO0/a;)V */
    public static void initialize(Object self, Object browserManager) throws Throwable {
        Object o0 = null;
        o0 = "browserManager";
        api.kotlin.jvm.internal.Intrinsics.g(browserManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.v2.BrowserEngine) self).browserManager = browserManager;
        browserManager = api.v2.BrowserEngine$a.$allocate();
        ((api.v2.BrowserEngine$a) browserManager).$init();
        ((api.v2.BrowserEngine) self).sessions = browserManager;
        browserManager = api.N8.Regex$k.$allocate();
        o0 = "^(?:[a-zA-Z0-9\\u0400-\\u04FF-]+\\.)*(?:xn--[a-zA-Z0-9]+|[a-zA-Z0-9\\u0400-\\u04FF-]+)\\.[a-zA-Z\\u0400-\\u04FF]{2,}$";
        ((api.N8.Regex$k) browserManager).$init(o0);
        ((api.v2.BrowserEngine) self).domainMatcher = browserManager;
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "http://";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = api.N8.o.K(arg1, o0, i1, i2, o3);
                    if (i4 != 0) { block = 4; continue; }
                case 1:
                    o4 = "https://";
                    i1 = api.N8.o.K(arg1, o4, i1, i2, o3);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object self, Object sessionId) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = ((api.v2.BrowserEngine) self).sessions;
                    o0 = ((api.v2.BrowserEngine$a) o0).b();
                    sessionId = ((api.java.util.HashMap) o0).get(sessionId);
                    sessionId = bridge.Runtime.cast(sessionId, api.v2.BrowserEngine$c.class);
                    if (sessionId != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.v2.BrowserEngine$c) sessionId).f(o0);
                    o1 = ((api.v2.BrowserEngine$c) sessionId).d();
                    ((api.v2.CoreWebChromeClient) o1).f(o0, o0);
                    sessionId = ((api.v2.BrowserEngine$c) sessionId).e();
                    ((api.v2.CoreWebViewClient) sessionId).s0(o0);
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object self, Object sessionId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = api.v2.BrowserEngine.e;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'close session\' for session with ID ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    o3 = " received";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o1 = ((api.v2.BrowserEngine) self).sessions;
                    o1 = ((api.v2.BrowserEngine$a) o1).b();
                    o1 = ((api.java.util.HashMap) o1).remove(sessionId);
                    o1 = bridge.Runtime.cast(o1, api.v2.BrowserEngine$c.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot process request \'close session\' for session with ID ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = ": session not found";
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(sessionId);
                    return;
                case 2:
                    o3 = ((api.v2.BrowserEngine$c) o1).d();
                    ((api.v2.CoreWebChromeClient) o3).close();
                    o3 = ((api.v2.BrowserEngine$c) o1).e();
                    ((api.v2.CoreWebViewClient) o3).close();
                    i3 = 0;
                    o3 = null;
                    ((api.v2.BrowserEngine$c) o1).f(o3);
                    o1 = ((api.v2.BrowserEngine) self).sessions;
                    o1 = ((api.v2.BrowserEngine$a) o1).a();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.v2.BrowserEngine$c) o1).c();
                    block = 5; continue;
                case 4:
                    o1 = o3;
                case 5:
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, sessionId);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.v2.BrowserEngine) self).sessions;
                    ((api.v2.BrowserEngine$a) o1).c(o3);
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = " processed";
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(sessionId);
                    return;
            }
        }
    }

    /** d(Lcom/adguard/corelibs/network/OutboundProxyConfig;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$Settings; */
    public static Object d(Object self, Object outboundProxyConfig) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.adguard.corelibs.proxy.webview.CoreWebClient$Settings.$allocate();
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$Settings) o0).$init();
        i1 = 15000;
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$Settings) o0).mainFrameTimeoutMs = i1;
        i1 = 30000;
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$Settings) o0).resourcesTimeoutMs = i1;
        ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$Settings) o0).outboundProxyConfig = outboundProxyConfig;
        return o0;
    }

    /** e(Ljava/lang/String;)Ls1/a; */
    public static Object e(Object self, Object uid) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.s1.BrowserSession.$allocate();
        o8 = api.s1.BrowserSessionConfiguration.$allocate();
        i6 = 1;
        i7 = 1;
        i2 = 1;
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = o8;
        ((api.s1.BrowserSessionConfiguration) o1).$init(i2, i3, i4, i5, i6, i7);
        ((api.s1.BrowserSession) o0).$init(uid, o8);
        return o0;
    }

    /** f(Ljava/lang/String;Landroid/webkit/WebView;)Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo; */
    public static Object f(Object self, Object sessionId, Object view) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = ((api.v2.BrowserEngine) self).sessions;
                    o0 = ((api.v2.BrowserEngine$a) o0).b();
                    sessionId = ((api.java.util.HashMap) o0).get(sessionId);
                    sessionId = bridge.Runtime.cast(sessionId, api.v2.BrowserEngine$c.class);
                    if (sessionId == null) { block = 3; continue; }
                case 1:
                    sessionId = ((api.v2.BrowserEngine$c) sessionId).e();
                    if (sessionId == null) { block = 3; continue; }
                case 2:
                    sessionId = ((api.v2.CoreWebViewClient) sessionId).N(view);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    sessionId = null;
                case 4:
                    return sessionId;
            }
        }
    }

    /** g(Ljava/lang/String;Landroid/webkit/WebView;)Lv2/k; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "]";
                    o1 = ", whiteListRule=";
                    o2 = ", immutable=";
                    o3 = ": [filtered=";
                    o4 = "Failed to get filtering state for sessionId=";
                    o5 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o5);
                    o5 = api.v2.FilteringState$a.a;
                    o6 = api.v2.BrowserEngine.e;
                    i7 = 0;
                    o7 = null;
                case 1:
                    try {
                        o8 = ((api.v2.BrowserEngine) self).sessions;
                        o8 = ((api.v2.BrowserEngine$a) o8).b();
                        o8 = ((api.java.util.HashMap) o8).get(arg1);
                        o8 = bridge.Runtime.cast(o8, api.v2.BrowserEngine$c.class);
                        if (o8 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o8 = ((api.v2.BrowserEngine$c) o8).e();
                        if (o8 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o7 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) o8).getFilteringState(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    try {
                        o8 = api.v2.BrowserEngine.e;
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        o10 = "Failed to get filtering state for view ";
                        ((api.java.lang.StringBuilder) o9).append(o10);
                        ((api.java.lang.StringBuilder) o9).append$2(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o9).$toString();
                        ((api.C3.Logger) o8).debug(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        if (o7 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        arg2 = api.v2.BrowserEngine.e;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        o1 = ": no state";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) arg2).error(o0);
                        o5 = api.v2.FilteringState$a.a;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg2 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg2 = api.v2.BrowserEngine.e;
                        i8 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).filtered;
                        i9 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).immutable;
                        o10 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).whiteListRule;
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        o12 = "Filtering state for sessionId=";
                        ((api.java.lang.StringBuilder) o11).append(o12);
                        ((api.java.lang.StringBuilder) o11).append(arg1);
                        ((api.java.lang.StringBuilder) o11).append(o3);
                        ((api.java.lang.StringBuilder) o11).append$2(i8);
                        ((api.java.lang.StringBuilder) o11).append(o2);
                        ((api.java.lang.StringBuilder) o11).append$2(i9);
                        ((api.java.lang.StringBuilder) o11).append(o1);
                        ((api.java.lang.StringBuilder) o11).append(o10);
                        ((api.java.lang.StringBuilder) o11).append(o0);
                        o8 = ((api.java.lang.StringBuilder) o11).$toString();
                        ((api.C3.Logger) arg2).debug(o8);
                        i8 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).filtered;
                        if (i8 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i9 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).immutable;
                        if (i9 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        arg1 = api.v2.FilteringState$d.a;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        if (i8 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i9 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).immutable;
                        if (i9 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        arg1 = api.v2.FilteringState$e.a;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        if (i8 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        i9 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).immutable;
                        if (i9 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        arg1 = api.v2.FilteringState$b.a;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        if (i8 != 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        i9 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).immutable;
                        if (i9 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        arg1 = api.v2.FilteringState$c.a;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        i9 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).immutable;
                        o7 = ((api.com.adguard.corelibs.proxy.ProxyFilter$FilteringState) o7).whiteListRule;
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        o11 = "Error filtering state for sessionId=";
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        ((api.java.lang.StringBuilder) o10).append(arg1);
                        ((api.java.lang.StringBuilder) o10).append(o3);
                        ((api.java.lang.StringBuilder) o10).append$2(i8);
                        ((api.java.lang.StringBuilder) o10).append(o2);
                        ((api.java.lang.StringBuilder) o10).append$2(i9);
                        ((api.java.lang.StringBuilder) o10).append(o1);
                        ((api.java.lang.StringBuilder) o10).append(o7);
                        ((api.java.lang.StringBuilder) o10).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o10).$toString();
                        ((api.C3.Logger) arg2).error(o0);
                        arg1 = api.v2.FilteringState$a.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    return arg1;
                case 23:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) o6).error(arg1, arg2);
                case 24:
                    return o5;
            }
        }
    }

    /** h(Ljava/lang/String;)Lv2/c$c; */
    public static Object h(Object self, Object sessionId) throws Throwable {
        Object o0 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
        o0 = ((api.v2.BrowserEngine) self).sessions;
        o0 = ((api.v2.BrowserEngine$a) o0).b();
        sessionId = ((api.java.util.HashMap) o0).get(sessionId);
        sessionId = bridge.Runtime.cast(sessionId, api.v2.BrowserEngine$c.class);
        return sessionId;
    }

    /** i(Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    o0 = api.G5.Networker.n;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.G5.NetworkerCommonPart) o0).c(input, i1);
                    o2 = "://";
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    input = ((api.v2.BrowserEngine) self).a(input);
                case 2:
                    o5 = input;
                    block = 8; continue;
                case 3:
                    i0 = api.N8.o.P(input, o2, i1, i3, o4);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    o0 = ((api.v2.BrowserEngine) self).domainMatcher;
                    o5 = "/";
                    o5 = api.N8.o.W0(input, o5, input);
                    i0 = ((api.N8.Regex$k) o0).e(o5);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    input = ((api.v2.BrowserEngine) self).a(input);
                    block = 2; continue;
                case 7:
                    o0 = ((api.v2.BrowserEngine) self).browserManager;
                    o0 = ((api.O0.PrivateBrowserManager) o0).x1();
                    input = ((api.v2.BrowserEngine) self).o(o0, input);
                    block = 2; continue;
                case 8:
                    input = api.N8.o.Q0(o5, o2, o4, i3, o4);
                    o0 = "www.";
                    iA1 = api.N8.o.K(input, o0, i1, i3, o4);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    o6 = "www.";
                    o7 = "";
                    i8 = 0;
                    o8 = null;
                    o5 = api.N8.o.G(o5, o6, o7, i8, i9, o10);
                case 10:
                    return o5;
            }
        }
    }

    /** j(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V */
    public static void j(Object self, Object sessionId, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = "proxyFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.v2.BrowserEngine.e;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Request \'refresh proxy filter with proxyFilter ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    o3 = " and outboundProxyConfig ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    o4 = " for session ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    o5 = "\' received";
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o1 = ((api.v2.BrowserEngine) self).sessions;
                    o1 = ((api.v2.BrowserEngine$a) o1).b();
                    o1 = ((api.java.util.HashMap) o1).get(sessionId);
                    o1 = bridge.Runtime.cast(o1, api.v2.BrowserEngine$c.class);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.v2.BrowserEngine$c) o1).e();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) o1).setProxyFilter(arg2);
                    o5 = ((api.v2.BrowserEngine) self).d(arg3);
                    ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) o1).setCoreWebClientSettings(o5);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = "\' processed";
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(sessionId);
                    return;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = "\' cannot be processed due to absence of a session";
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(sessionId);
                    return;
            }
        }
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object sessionId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
        o0 = api.v2.BrowserEngine.e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'set current session\' for session with ID ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(sessionId);
        o3 = " received";
        ((api.java.lang.StringBuilder) o1).append(o3);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o0).debug(o1);
        o1 = ((api.v2.BrowserEngine) self).sessions;
        o3 = ((api.v2.BrowserEngine$a) o1).b();
        o3 = ((api.java.util.HashMap) o3).get(sessionId);
        o3 = bridge.Runtime.cast(o3, api.v2.BrowserEngine$c.class);
        ((api.v2.BrowserEngine$a) o1).c(o3);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(sessionId);
        sessionId = " processed";
        ((api.java.lang.StringBuilder) o1).append(sessionId);
        sessionId = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o0).debug(sessionId);
        return;
    }

    /** l(Ljava/lang/String;Landroid/webkit/WebView;Z)Ljava/lang/String; */
    public static Object l(Object self, Object sessionId, Object webView, int enabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = "webView";
                    api.kotlin.jvm.internal.Intrinsics.g(webView, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.v2.BrowserEngine) self).sessions;
                        o1 = ((api.v2.BrowserEngine$a) o1).b();
                        o1 = ((api.java.util.HashMap) o1).get(sessionId);
                        o1 = bridge.Runtime.cast(o1, api.v2.BrowserEngine$c.class);
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.v2.BrowserEngine$c) o1).e();
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient) o1).changeFilteringState(webView, enabled);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    webView = api.v2.BrowserEngine.e;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to create filtering rule to change \'filtering\' state to ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(enabled);
                    oA3 = " for session ";
                    ((api.java.lang.StringBuilder) o1).append(oA3);
                    ((api.java.lang.StringBuilder) o1).append(sessionId);
                    sessionId = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) webView).error(sessionId);
                case 6:
                    return o0;
            }
        }
    }

    /** m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void m(Object self, Object sessionId, Object browserDialogListener, Object fullscreenEventListener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = ((api.v2.BrowserEngine) self).sessions;
                    o0 = ((api.v2.BrowserEngine$a) o0).b();
                    sessionId = ((api.java.util.HashMap) o0).get(sessionId);
                    sessionId = bridge.Runtime.cast(sessionId, api.v2.BrowserEngine$c.class);
                    if (sessionId != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.v2.BrowserEngine$c) sessionId).f(browserDialogListener);
                    o0 = ((api.v2.BrowserEngine$c) sessionId).d();
                    ((api.v2.CoreWebChromeClient) o0).f(browserDialogListener, fullscreenEventListener);
                    sessionId = ((api.v2.BrowserEngine$c) sessionId).e();
                    ((api.v2.CoreWebViewClient) sessionId).s0(browserDialogListener);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lv2/l;)Lv2/c$c; */
    public static Object n(Object self, Object sessionId, Object proxyFilter, Object outboundProxyConfig, Object progressListener, Object onReceivedIconListener, Object browserDialogListener, Object fullscreenEventListener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        o0 = self;
        o7 = sessionId;
        o1 = proxyFilter;
        o2 = progressListener;
        o3 = "sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o3);
        o3 = "proxyFilter";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o3);
        o3 = "progressListener";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o3);
        o3 = "onReceivedIconListener";
        o4 = onReceivedIconListener;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o3);
        o8 = api.v2.BrowserEngine.e;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o9 = "Request \'start new session\' with session ID ";
        ((api.java.lang.StringBuilder) o3).append(o9);
        ((api.java.lang.StringBuilder) o3).append(o7);
        o5 = " received";
        ((api.java.lang.StringBuilder) o3).append(o5);
        o3 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.C3.Logger) o8).debug(o3);
        o10 = ((api.v2.BrowserEngine) self).e(sessionId);
        o11 = api.v2.CoreWebViewClient.$allocate();
        o3 = outboundProxyConfig;
        o3 = ((api.v2.BrowserEngine) self).d(o3);
        o12 = browserDialogListener;
        ((api.v2.CoreWebViewClient) o11).$init(o7, o1, o3, o12);
        o13 = api.v2.CoreWebChromeClient.$allocate();
        o3 = api.v2.BrowserEngine$e.$allocate();
        ((api.v2.BrowserEngine$e) o3).$init(o2);
        o1 = o13;
        o2 = sessionId;
        o5 = browserDialogListener;
        o6 = fullscreenEventListener;
        ((api.v2.CoreWebChromeClient) o1).$init(o2, o3, o4, o5, o6);
        o14 = api.v2.BrowserEngine$c.$allocate();
        o1 = o14;
        o3 = o10;
        o4 = o11;
        o5 = o13;
        o6 = browserDialogListener;
        ((api.v2.BrowserEngine$c) o1).$init(o2, o3, o4, o5, o6);
        o1 = ((api.v2.BrowserEngine) o0).sessions;
        o1 = ((api.v2.BrowserEngine$a) o1).b();
        ((api.java.util.Map) o1).put(o7, o14);
        o1 = ((api.v2.BrowserEngine) o0).sessions;
        ((api.v2.BrowserEngine$a) o1).c(o14);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o9);
        ((api.java.lang.StringBuilder) o1).append(o7);
        o2 = " processed";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o8).debug(o1);
        return o14;
    }

    /** o(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/String;)Ljava/lang/String; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v2.BrowserEngine$d.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://www.baidu.com/s?wd=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 3:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://search.yahoo.com/search?p=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 4:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://www.bing.com/search?q=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 5:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://yandex.com/?q=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 6:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://www.google.com/search?q=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 8; continue;
                case 7:
                    arg1 = api.android.net.Uri.encode(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "https://duckduckgo.com/?q=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                case 8:
                    return arg1;
            }
        }
    }
}
