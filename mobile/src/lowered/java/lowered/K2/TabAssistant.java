package lowered.K2;

/** TabAssistant.kt (K2.g) */
public final class TabAssistant {
    /** LK2/g$a; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** Landroid/content/Context; */
    public Object context;
    /** Ls1/d; */
    public Object tab;
    public String sessionId;
    /** LO0/a; */
    public Object privateBrowserManager;
    /** Lv2/c; */
    public Object browserEngine;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** LC5/b; */
    public Object loadPageConfigurationData;
    /** Lkotlin/jvm/functions/Function2; */
    public Object progressListener;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onReceivedIconListener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.TabAssistant$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.TabAssistant$a) o0).$init(o1);
        api.K2.TabAssistant.s = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.K2.TabAssistant.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.K2.TabAssistant.t = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/d;Ljava/lang/String;LO0/a;Lv2/c;Lv2/A;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object arg2, Object sessionId, Object privateBrowserManager, Object browserEngine, Object suggestionProvider, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "tab";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateBrowserManager, o0);
        o0 = "browserEngine";
        api.kotlin.jvm.internal.Intrinsics.g(browserEngine, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.Intrinsics.g(suggestionProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "browser-tab-assistant-";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(sessionId);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.K2.SearchAndSuggestionsAssistant) self).$init(o0, privateBrowserManager, suggestionProvider, threading);
        ((api.K2.TabAssistant) self).context = context;
        ((api.K2.TabAssistant) self).tab = arg2;
        ((api.K2.TabAssistant) self).sessionId = sessionId;
        ((api.K2.TabAssistant) self).privateBrowserManager = privateBrowserManager;
        ((api.K2.TabAssistant) self).browserEngine = browserEngine;
        context = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) context).$init();
        ((api.K2.TabAssistant) self).configurationLiveData = context;
        context = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) context).$init(arg2, iA3, arg2);
        ((api.K2.TabAssistant) self).configurationHolder = context;
        context = api.C5.OptionalHolder.$allocate();
        ((api.C5.OptionalHolder) context).$init(arg2, iA3, arg2);
        ((api.K2.TabAssistant) self).loadPageConfigurationData = context;
        context = api.K2.TabAssistant$f.$allocate();
        ((api.K2.TabAssistant$f) context).$init(self);
        ((api.K2.TabAssistant) self).progressListener = context;
        context = api.K2.TabAssistant$e.$allocate();
        ((api.K2.TabAssistant$e) context).$init(self);
        ((api.K2.TabAssistant) self).onReceivedIconListener = context;
        return;
    }

    /** A(LK2/g;ILv2/c$c;Ljava/lang/String;Z)V */
    public static void A(Object arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.K2.TabAssistant) arg1).I(arg2, arg3, arg4, arg5);
        return;
    }

    /** B(LK2/g;Ljava/lang/String;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.K2.TabAssistant) arg1).J(arg2);
        return;
    }

    /** C(LK2/g;LK2/h$c;Landroid/webkit/WebView;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.K2.TabAssistant) arg1).K(arg2, arg3);
        return;
    }

    /** r(LK2/g;)Lv2/c; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).browserEngine;
        return arg1;
    }

    /** s(LK2/g;)LC5/b; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).configurationHolder;
        return arg1;
    }

    /** t(LK2/g;)Landroid/content/Context; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).context;
        return arg1;
    }

    /** u(LK2/g;)LC5/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).loadPageConfigurationData;
        return arg1;
    }

    /** v(LK2/g;)Lkotlin/jvm/functions/Function2; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).onReceivedIconListener;
        return arg1;
    }

    /** w(LK2/g;)Lkotlin/jvm/functions/Function2; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).progressListener;
        return arg1;
    }

    /** x(LK2/g;)Ljava/lang/String; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).sessionId;
        return arg1;
    }

    /** y(LK2/g;)Ls1/d; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.K2.TabAssistant) arg1).tab;
        return arg1;
    }

    /** z(LK2/g;Ljava/lang/String;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.K2.TabAssistant) arg1).H(arg2);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$b.$allocate();
        ((api.K2.TabAssistant$b) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$c.$allocate();
        ((api.K2.TabAssistant$c) o1).$init(self);
        ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        return;
    }

    /** F()Landroidx/lifecycle/MutableLiveData; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K2.TabAssistant) self).configurationLiveData;
        return o0;
    }

    /** G(Ljava/lang/String;)V */
    public static void G(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$d.$allocate();
        ((api.K2.TabAssistant$d) o1).$init(self, input);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object url) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.TabAssistant) self).tab;
                    o0 = ((api.s1.Tab) o0).getUrl();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, url);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    url = ((api.K2.TabAssistant) self).configurationHolder;
                    url = ((api.C5.OptionalHolder) url).a();
                    url = bridge.Runtime.cast(url, api.K2.TabConfiguration.class);
                    i0 = (url instanceof api.K2.TabConfiguration$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    url = ((api.K2.TabAssistant) self).configurationLiveData;
                    o0 = ((api.K2.TabAssistant) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) url).postValue(o0);
                    block = 13; continue;
                case 4:
                    i0 = (url instanceof api.K2.TabConfiguration$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i0 = (url instanceof api.K2.TabConfiguration$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    i0 = (url instanceof api.K2.TabConfiguration$a ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    i0 = (url instanceof api.K2.TabConfiguration$e ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = (url instanceof api.K2.TabConfiguration$d ? 1 : 0);
                case 13:
                    return;
            }
        }
    }

    /** I(ILv2/c$c;Ljava/lang/String;Z)V */
    public static void I(Object self, int tabsCount, Object sessionBundle, Object input, int isDarkTheme) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.K2.TabAssistant) self).configurationHolder;
        o1 = api.K2.TabConfiguration$a.$allocate();
        ((api.K2.TabConfiguration$a) o1).$init(tabsCount, input, sessionBundle, isDarkTheme);
        ((api.C5.OptionalHolder) o0).e(o1);
        oA1 = ((api.K2.TabAssistant) self).configurationLiveData;
        sessionBundle = ((api.K2.TabAssistant) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(sessionBundle);
        return;
    }

    /** J(Ljava/lang/String;)V */
    public static void J(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.K2.TabAssistant) self).configurationHolder;
        o1 = api.K2.TabConfiguration$b.$allocate();
        o2 = ((api.K2.TabAssistant) self).browserEngine;
        input = ((api.v2.BrowserEngine) o2).i(input);
        ((api.K2.TabConfiguration$b) o1).$init(input);
        ((api.C5.OptionalHolder) o0).e(o1);
        input = ((api.K2.TabAssistant) self).configurationLiveData;
        o0 = ((api.K2.TabAssistant) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) input).postValue(o0);
        return;
    }

    /** K(LK2/h$c;Landroid/webkit/WebView;)V */
    public static void K(Object self, Object pageLoading, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.TabAssistant) self).browserEngine;
                    o1 = ((api.K2.TabAssistant) self).sessionId;
                    o0 = ((api.v2.BrowserEngine) o0).f(o1, view);
                    o1 = ((api.K2.TabAssistant) self).configurationHolder;
                    ((api.C5.OptionalHolder) o1).e(pageLoading);
                    o1 = ((api.K2.TabAssistant) self).tab;
                    o2 = ((api.K2.TabConfiguration$c) pageLoading).d();
                    o2 = ((api.v2.PageLoadingState) o2).b();
                    ((api.s1.Tab) o1).setUrl(o2);
                    o1 = ((api.K2.TabAssistant) self).tab;
                    pageLoading = ((api.K2.TabConfiguration$c) pageLoading).d();
                    pageLoading = ((api.v2.PageLoadingState) pageLoading).a();
                    ((api.s1.Tab) o1).setTitle(pageLoading);
                    pageLoading = ((api.K2.TabAssistant) self).tab;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.K2.TabAssistant) self).Q(o0);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.s1.Tab) pageLoading).setCertInfo(o2);
                    pageLoading = ((api.K2.TabAssistant) self).tab;
                    ((api.s1.Tab) pageLoading).setIcon(o1);
                    pageLoading = ((api.K2.TabAssistant) self).tab;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).blockedCount;
                    o1 = api.java.lang.Integer.valueOf(i0);
                case 5:
                    ((api.s1.Tab) pageLoading).setBlockedCount(o1);
                    pageLoading = ((api.K2.TabAssistant) self).tab;
                    o0 = ((api.K2.TabAssistant) self).browserEngine;
                    o1 = ((api.K2.TabAssistant) self).sessionId;
                    view = ((api.v2.BrowserEngine) o0).g(o1, view);
                    ((api.s1.Tab) pageLoading).setFilteringState(view);
                    pageLoading = ((api.K2.TabAssistant) self).configurationLiveData;
                    view = ((api.K2.TabAssistant) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) pageLoading).postValue(view);
                    return;
            }
        }
    }

    /** L(Z)V */
    public static void L(Object self, int isDarkTheme) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$g.$allocate();
        ((api.K2.TabAssistant$g) o1).$init(self, isDarkTheme);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$h.$allocate();
        ((api.K2.TabAssistant$h) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** N(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V */
    public static void N(Object self, Object proxyFilter, Object outboundProxyConfig) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "proxyFilter";
        api.kotlin.jvm.internal.Intrinsics.g(proxyFilter, o0);
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$i.$allocate();
        ((api.K2.TabAssistant$i) o1).$init(self, proxyFilter, outboundProxyConfig);
        ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        return;
    }

    /** O(Landroid/webkit/WebView;Z)Ljava/lang/String; */
    public static Object O(Object self, Object webView, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "webView";
        api.kotlin.jvm.internal.Intrinsics.g(webView, o0);
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.TabAssistant$j.$allocate();
        ((api.K2.TabAssistant$j) o1).$init(self, webView, enabled);
        webView = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        webView = bridge.Runtime.cast(webView, api.C5.OptionalHolder.class);
        webView = ((api.C5.OptionalHolder) webView).a();
        webView = bridge.Runtime.cast(webView, api.java.lang.String.class);
        return webView;
    }

    /** P(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;ILjava/lang/String;ZLkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void P(Object self, Object proxyFilter, Object outboundProxyConfig, int tabsCount, Object input, int isDarkTheme, Object browserDialogListener, Object fullscreenEventListener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null;
        int i7 = 0, i9 = 0;
        o0 = "proxyFilter";
        o3 = proxyFilter;
        api.kotlin.jvm.internal.Intrinsics.g(proxyFilter, o0);
        o0 = "input";
        o8 = input;
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o10 = api.K2.TabAssistant$k.$allocate();
        o1 = o10;
        o2 = self;
        o4 = outboundProxyConfig;
        o5 = browserDialogListener;
        o6 = fullscreenEventListener;
        i7 = tabsCount;
        i9 = isDarkTheme;
        ((api.K2.TabAssistant$k) o1).$init(o2, o3, o4, o5, o6, i7, o8, i9);
        ((api.m3.WorkExecutor$P) o0).d(o10);
        return;
    }

    /** Q(Lcom/adguard/corelibs/proxy/webview/CoreWebClient$ViewInfo;)LH0/a; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "certificate";
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = "X.509";
                        o3 = api.java.security.cert.CertificateFactory.getInstance(o3);
                        o4 = api.java.io.ByteArrayInputStream.$allocate();
                        o5 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).certificate;
                        ((api.java.io.ByteArrayInputStream) o4).$init(o5);
                        o3 = ((api.java.security.cert.CertificateFactory) o3).generateCertificate(o4);
                        i4 = (o3 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                        if (i4 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o3 = bridge.Runtime.cast(o3, api.java.security.cert.X509Certificate.class);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o3 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o3 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o4 = api.android.net.http.SslCertificate.$allocate();
                        ((api.android.net.http.SslCertificate) o4).$init(o3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o4 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        i15 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).isCertificateValid;
                        if (o4 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o5 = ((api.android.net.http.SslCertificate) o4).getIssuedTo();
                        o6 = ((api.android.net.http.SslCertificate$DName) o5).getCName();
                        o5 = ((api.android.net.http.SslCertificate) o4).getIssuedTo();
                        o7 = ((api.android.net.http.SslCertificate$DName) o5).getOName();
                        o5 = ((api.android.net.http.SslCertificate) o4).getIssuedBy();
                        o8 = ((api.android.net.http.SslCertificate$DName) o5).getCName();
                        o5 = ((api.android.net.http.SslCertificate) o4).getIssuedBy();
                        o9 = ((api.android.net.http.SslCertificate$DName) o5).getOName();
                        o11 = ((api.android.net.http.SslCertificate) o4).getValidNotBeforeDate();
                        o12 = ((api.android.net.http.SslCertificate) o4).getValidNotAfterDate();
                        o5 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).certificate;
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                        o10 = "SHA-256";
                        o13 = api.n1.CertificateInfoConverter.b(o5, o10);
                        o0 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).certificate;
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                        o1 = "SHA-1";
                        o14 = api.n1.CertificateInfoConverter.b(o0, o1);
                        o0 = api.n1.CertificateInfoConverter.d(o3);
                        o1 = api.k3.AndroidVersion.a;
                        i1 = ((api.k3.AndroidVersion) o1).isAndroidQOrNewer();
                        if (i1 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o1 = api.K2.f.a(o4);
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.java.security.cert.X509Certificate) o1).getSerialNumber();
                        if (o1 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.java.math.BigInteger) o1).toByteArray();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o1 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        o1 = api.n1.CertificateInfoConverter.c(o1);
                        o10 = o1;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o10 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        o1 = api.H0.OriginalCertificateInfo.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        api.kotlin.jvm.internal.Intrinsics.d(o7);
                        api.kotlin.jvm.internal.Intrinsics.d(o8);
                        api.kotlin.jvm.internal.Intrinsics.d(o9);
                        api.kotlin.jvm.internal.Intrinsics.d(o11);
                        api.kotlin.jvm.internal.Intrinsics.d(o12);
                        o5 = o1;
                        i3 = i15;
                        o15 = o0;
                        i16 = i3;
                        ((api.H0.OriginalCertificateInfo) o5).$init(o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, i16);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    o2 = o1;
                    block = 19; continue;
                case 18:
                    o1 = api.K2.TabAssistant.t;
                    o3 = "Certificate exception occurred";
                    ((api.C3.Logger) o1).m(o3, o0);
                case 19:
                    return o2;
            }
        }
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (searchQuery != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = searchQuery;
                case 3:
                    o1 = ((api.K2.TabAssistant) self).configurationHolder;
                    o2 = ((api.K2.TabAssistant) self).privateBrowserManager;
                    i4 = ((api.O0.PrivateBrowserManager) o2).f3();
                    o6 = ((api.K2.SearchAndSuggestionsAssistant) self).h(searchQuery);
                    searchQuery = ((api.K2.TabAssistant) self).configurationHolder;
                    searchQuery = ((api.C5.OptionalHolder) searchQuery).a();
                    i2 = (searchQuery instanceof api.K2.TabConfiguration$f ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    searchQuery = bridge.Runtime.cast(searchQuery, api.K2.TabConfiguration$f.class);
                    block = 6; continue;
                case 5:
                    searchQuery = o3;
                case 6:
                    i2 = 0;
                    o2 = null;
                    i5 = 1;
                    if (searchQuery == null) { block = 15; continue; }
                case 7:
                    searchQuery = ((api.K2.TabConfiguration$f) searchQuery).a();
                    if (searchQuery == null) { block = 15; continue; }
                case 8:
                    searchQuery = api.f7.q.e0(searchQuery, i5);
                    if (searchQuery == null) { block = 15; continue; }
                case 9:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    searchQuery = ((api.java.lang.Iterable) searchQuery).iterator();
                case 10:
                    i8 = ((api.java.util.Iterator) searchQuery).hasNext();
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    o8 = ((api.java.util.Iterator) searchQuery).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    i10 = 2;
                    i9 = api.N8.o.P(o9, o0, i2, i10, o3);
                    if (i9 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 10; continue;
                case 13:
                    searchQuery = api.f7.q.I0(o7, o0);
                    if (searchQuery == null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    searchQuery = api.f7.q.e(o0);
                case 16:
                    o0 = ((api.K2.TabAssistant) self).privateBrowserManager;
                    o0 = ((api.O0.PrivateBrowserManager) o0).x1();
                    o7 = ((api.java.lang.Enum) o0).name();
                    o0 = ((api.K2.TabAssistant) self).privateBrowserManager;
                    i0 = ((api.O0.PrivateBrowserManager) o0).g();
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.K2.TabAssistant) self).privateBrowserManager;
                    i0 = ((api.O0.PrivateBrowserManager) o0).f3();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i8 = i2;
                    block = 21; continue;
                case 20:
                    i8 = i5;
                case 21:
                    o0 = api.K2.TabConfiguration$f.$allocate();
                    o3 = o0;
                    o5 = searchQuery;
                    ((api.K2.TabConfiguration$f) o3).$init(i4, o5, o6, o7, i8);
                    ((api.C5.OptionalHolder) o1).e(o0);
                    searchQuery = ((api.K2.TabAssistant) self).configurationLiveData;
                    o0 = ((api.K2.TabAssistant) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) searchQuery).postValue(o0);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;Ljava/util/List;)V */
    public static void n(Object self, Object searchQuery, Object suggestions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suggestions";
                    api.kotlin.jvm.internal.Intrinsics.g(suggestions, o0);
                    o0 = ((api.K2.TabAssistant) self).configurationHolder;
                    o1 = ((api.K2.TabAssistant) self).privateBrowserManager;
                    i3 = ((api.O0.PrivateBrowserManager) o1).f3();
                    o5 = ((api.K2.SearchAndSuggestionsAssistant) self).h(searchQuery);
                    if (searchQuery != null) { block = 2; continue; }
                case 1:
                    searchQuery = "";
                case 2:
                    o4 = api.f7.q.I0(suggestions, searchQuery);
                    searchQuery = ((api.K2.TabAssistant) self).privateBrowserManager;
                    searchQuery = ((api.O0.PrivateBrowserManager) searchQuery).x1();
                    o6 = ((api.java.lang.Enum) searchQuery).name();
                    searchQuery = ((api.K2.TabAssistant) self).privateBrowserManager;
                    iA1 = ((api.O0.PrivateBrowserManager) searchQuery).g();
                    if (iA1 != 0) { block = 7; continue; }
                case 3:
                    searchQuery = ((api.K2.TabAssistant) self).privateBrowserManager;
                    iA1 = ((api.O0.PrivateBrowserManager) searchQuery).f3();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    searchQuery = null;
                case 6:
                    i7 = iA1;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                    block = 6; continue;
                case 8:
                    searchQuery = api.K2.TabConfiguration$f.$allocate();
                    o2 = searchQuery;
                    ((api.K2.TabConfiguration$f) o2).$init(i3, o4, o5, o6, i7);
                    ((api.C5.OptionalHolder) o0).e(searchQuery);
                    searchQuery = ((api.K2.TabAssistant) self).configurationLiveData;
                    suggestions = ((api.K2.TabAssistant) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) searchQuery).postValue(suggestions);
                    return;
            }
        }
    }
}
