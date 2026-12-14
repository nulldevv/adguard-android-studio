package lowered.K2;

/** K2.g */
public final class g {
    /** LK2/g$a; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** Landroid/content/Context; */
    public Object i;
    /** Ls1/d; */
    public Object j;
    public String k;
    /** LO0/a; */
    public Object l;
    /** Lv2/c; */
    public Object m;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object n;
    /** LC5/b; */
    public Object o;
    /** LC5/b; */
    public Object p;
    /** Lkotlin/jvm/functions/Function2; */
    public Object q;
    /** Lkotlin/jvm/functions/Function2; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.g$a) o0).$init(o1);
        api.K2.g.s = o0;
        o0 = api.C3.q.a;
        o1 = api.K2.g.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.K2.g.t = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/d;Ljava/lang/String;LO0/a;Lv2/c;Lv2/A;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "tab";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "browserEngine";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "browser-tab-assistant-";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.K2.d) self).$init(o0, arg4, arg6, arg7);
        ((api.K2.g) self).i = arg1;
        ((api.K2.g) self).j = arg2;
        ((api.K2.g) self).k = arg3;
        ((api.K2.g) self).l = arg4;
        ((api.K2.g) self).m = arg5;
        arg1 = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) arg1).$init();
        ((api.K2.g) self).n = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.K2.g) self).o = arg1;
        arg1 = api.C5.b.$allocate();
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.K2.g) self).p = arg1;
        arg1 = api.K2.g$f.$allocate();
        ((api.K2.g$f) arg1).$init(self);
        ((api.K2.g) self).q = arg1;
        arg1 = api.K2.g$e.$allocate();
        ((api.K2.g$e) arg1).$init(self);
        ((api.K2.g) self).r = arg1;
        return;
    }

    /** A(LK2/g;ILv2/c$c;Ljava/lang/String;Z)V */
    public static void A(Object arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.K2.g) arg1).I(arg2, arg3, arg4, arg5);
        return;
    }

    /** B(LK2/g;Ljava/lang/String;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.K2.g) arg1).J(arg2);
        return;
    }

    /** C(LK2/g;LK2/h$c;Landroid/webkit/WebView;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.K2.g) arg1).K(arg2, arg3);
        return;
    }

    /** r(LK2/g;)Lv2/c; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).m;
        return arg1;
    }

    /** s(LK2/g;)LC5/b; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).o;
        return arg1;
    }

    /** t(LK2/g;)Landroid/content/Context; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).i;
        return arg1;
    }

    /** u(LK2/g;)LC5/b; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).p;
        return arg1;
    }

    /** v(LK2/g;)Lkotlin/jvm/functions/Function2; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).r;
        return arg1;
    }

    /** w(LK2/g;)Lkotlin/jvm/functions/Function2; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).q;
        return arg1;
    }

    /** x(LK2/g;)Ljava/lang/String; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).k;
        return arg1;
    }

    /** y(LK2/g;)Ls1/d; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.K2.g) arg1).j;
        return arg1;
    }

    /** z(LK2/g;Ljava/lang/String;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.K2.g) arg1).H(arg2);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$b.$allocate();
        ((api.K2.g$b) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$c.$allocate();
        ((api.K2.g$c) o1).$init(self);
        ((api.m3.L) o0).b(o1);
        return;
    }

    /** F()Landroidx/lifecycle/MutableLiveData; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K2.g) self).n;
        return o0;
    }

    /** G(Ljava/lang/String;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$d.$allocate();
        ((api.K2.g$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.g) self).j;
                    o0 = ((api.s1.d) o0).i();
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.K2.g) self).o;
                    arg1 = ((api.C5.b) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.K2.h.class);
                    i0 = (arg1 instanceof api.K2.h$c ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.K2.g) self).n;
                    o0 = ((api.K2.g) self).o;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    block = 13; continue;
                case 4:
                    i0 = (arg1 instanceof api.K2.h$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i0 = (arg1 instanceof api.K2.h$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    i0 = (arg1 instanceof api.K2.h$a ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    i0 = (arg1 instanceof api.K2.h$e ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = (arg1 instanceof api.K2.h$d ? 1 : 0);
                case 13:
                    return;
            }
        }
    }

    /** I(ILv2/c$c;Ljava/lang/String;Z)V */
    public static void I(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.K2.g) self).o;
        o1 = api.K2.h$a.$allocate();
        ((api.K2.h$a) o1).$init(arg1, arg3, arg2, arg4);
        ((api.C5.b) o0).e(o1);
        oA1 = ((api.K2.g) self).n;
        arg2 = ((api.K2.g) self).o;
        ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(arg2);
        return;
    }

    /** J(Ljava/lang/String;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.K2.g) self).o;
        o1 = api.K2.h$b.$allocate();
        o2 = ((api.K2.g) self).m;
        arg1 = ((api.v2.c) o2).i(arg1);
        ((api.K2.h$b) o1).$init(arg1);
        ((api.C5.b) o0).e(o1);
        arg1 = ((api.K2.g) self).n;
        o0 = ((api.K2.g) self).o;
        ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
        return;
    }

    /** K(LK2/h$c;Landroid/webkit/WebView;)V */
    public static void K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.g) self).m;
                    o1 = ((api.K2.g) self).k;
                    o0 = ((api.v2.c) o0).f(o1, arg2);
                    o1 = ((api.K2.g) self).o;
                    ((api.C5.b) o1).e(arg1);
                    o1 = ((api.K2.g) self).j;
                    o2 = ((api.K2.h$c) arg1).d();
                    o2 = ((api.v2.o) o2).b();
                    ((api.s1.d) o1).p(o2);
                    o1 = ((api.K2.g) self).j;
                    arg1 = ((api.K2.h$c) arg1).d();
                    arg1 = ((api.v2.o) arg1).a();
                    ((api.s1.d) o1).o(arg1);
                    arg1 = ((api.K2.g) self).j;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.K2.g) self).Q(o0);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.s1.d) arg1).k(o2);
                    arg1 = ((api.K2.g) self).j;
                    ((api.s1.d) arg1).m(o1);
                    arg1 = ((api.K2.g) self).j;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).blockedCount;
                    o1 = api.java.lang.Integer.valueOf(i0);
                case 5:
                    ((api.s1.d) arg1).j(o1);
                    arg1 = ((api.K2.g) self).j;
                    o0 = ((api.K2.g) self).m;
                    o1 = ((api.K2.g) self).k;
                    arg2 = ((api.v2.c) o0).g(o1, arg2);
                    ((api.s1.d) arg1).l(arg2);
                    arg1 = ((api.K2.g) self).n;
                    arg2 = ((api.K2.g) self).o;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
            }
        }
    }

    /** L(Z)V */
    public static void L(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$g.$allocate();
        ((api.K2.g$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$h.$allocate();
        ((api.K2.g$h) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** N(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;)V */
    public static void N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "proxyFilter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$i.$allocate();
        ((api.K2.g$i) o1).$init(self, arg1, arg2);
        ((api.m3.L) o0).b(o1);
        return;
    }

    /** O(Landroid/webkit/WebView;Z)Ljava/lang/String; */
    public static Object O(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "webView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.K2.d) self).g();
        o1 = api.K2.g$j.$allocate();
        ((api.K2.g$j) o1).$init(self, arg1, arg2);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.C5.b.class);
        arg1 = ((api.C5.b) arg1).a();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** P(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;ILjava/lang/String;ZLkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void P(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null;
        int i7 = 0, i9 = 0;
        o0 = "proxyFilter";
        o3 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "input";
        o8 = arg4;
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = ((api.K2.d) self).g();
        o10 = api.K2.g$k.$allocate();
        o1 = o10;
        o2 = self;
        o4 = arg2;
        o5 = arg6;
        o6 = arg7;
        i7 = arg3;
        i9 = arg5;
        ((api.K2.g$k) o1).$init(o2, o3, o4, o5, o6, i7, o8, i9);
        ((api.m3.P) o0).d(o10);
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
                        api.kotlin.jvm.internal.p.f(o5, o1);
                        o10 = "SHA-256";
                        o13 = api.n1.a.b(o5, o10);
                        o0 = ((api.com.adguard.corelibs.proxy.webview.CoreWebClient$ViewInfo) o0).certificate;
                        api.kotlin.jvm.internal.p.f(o0, o1);
                        o1 = "SHA-1";
                        o14 = api.n1.a.b(o0, o1);
                        o0 = api.n1.a.d(o3);
                        o1 = api.k3.a.a;
                        i1 = ((api.k3.a) o1).e();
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
                        o1 = api.n1.a.c(o1);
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
                        o1 = api.H0.a.$allocate();
                        api.kotlin.jvm.internal.p.d(o6);
                        api.kotlin.jvm.internal.p.d(o7);
                        api.kotlin.jvm.internal.p.d(o8);
                        api.kotlin.jvm.internal.p.d(o9);
                        api.kotlin.jvm.internal.p.d(o11);
                        api.kotlin.jvm.internal.p.d(o12);
                        o5 = o1;
                        i3 = i15;
                        o15 = o0;
                        i16 = i3;
                        ((api.H0.a) o5).$init(o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, i16);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    o2 = o1;
                    block = 19; continue;
                case 18:
                    o1 = api.K2.g.t;
                    o3 = "Certificate exception occurred";
                    ((api.C3.n) o1).m(o3, o0);
                case 19:
                    return o2;
            }
        }
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    o1 = ((api.K2.g) self).o;
                    o2 = ((api.K2.g) self).l;
                    i4 = ((api.O0.a) o2).f3();
                    o6 = ((api.K2.d) self).h(arg1);
                    arg1 = ((api.K2.g) self).o;
                    arg1 = ((api.C5.b) arg1).a();
                    i2 = (arg1 instanceof api.K2.h$f ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.K2.h$f.class);
                    block = 6; continue;
                case 5:
                    arg1 = o3;
                case 6:
                    i2 = 0;
                    o2 = null;
                    i5 = 1;
                    if (arg1 == null) { block = 15; continue; }
                case 7:
                    arg1 = ((api.K2.h$f) arg1).a();
                    if (arg1 == null) { block = 15; continue; }
                case 8:
                    arg1 = api.f7.q.e0(arg1, i5);
                    if (arg1 == null) { block = 15; continue; }
                case 9:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i8 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    o8 = ((api.java.util.Iterator) arg1).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    i10 = 2;
                    i9 = api.N8.o.P(o9, o0, i2, i10, o3);
                    if (i9 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 10; continue;
                case 13:
                    arg1 = api.f7.q.I0(o7, o0);
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = api.f7.q.e(o0);
                case 16:
                    o0 = ((api.K2.g) self).l;
                    o0 = ((api.O0.a) o0).x1();
                    o7 = ((api.java.lang.Enum) o0).name();
                    o0 = ((api.K2.g) self).l;
                    i0 = ((api.O0.a) o0).g();
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.K2.g) self).l;
                    i0 = ((api.O0.a) o0).f3();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i8 = i2;
                    block = 21; continue;
                case 20:
                    i8 = i5;
                case 21:
                    o0 = api.K2.h$f.$allocate();
                    o3 = o0;
                    o5 = arg1;
                    ((api.K2.h$f) o3).$init(i4, o5, o6, o7, i8);
                    ((api.C5.b) o1).e(o0);
                    arg1 = ((api.K2.g) self).n;
                    o0 = ((api.K2.g) self).o;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;Ljava/util/List;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suggestions";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.K2.g) self).o;
                    o1 = ((api.K2.g) self).l;
                    i3 = ((api.O0.a) o1).f3();
                    o5 = ((api.K2.d) self).h(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    o4 = api.f7.q.I0(arg2, arg1);
                    arg1 = ((api.K2.g) self).l;
                    arg1 = ((api.O0.a) arg1).x1();
                    o6 = ((api.java.lang.Enum) arg1).name();
                    arg1 = ((api.K2.g) self).l;
                    iA1 = ((api.O0.a) arg1).g();
                    if (iA1 != 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.K2.g) self).l;
                    iA1 = ((api.O0.a) arg1).f3();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    i7 = iA1;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                    block = 6; continue;
                case 8:
                    arg1 = api.K2.h$f.$allocate();
                    o2 = arg1;
                    ((api.K2.h$f) o2).$init(i3, o4, o5, o6, i7);
                    ((api.C5.b) o0).e(arg1);
                    arg1 = ((api.K2.g) self).n;
                    arg2 = ((api.K2.g) self).o;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
            }
        }
    }
}
