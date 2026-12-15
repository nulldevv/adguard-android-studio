package lowered.T2;

/** RequestDetailsViewModel.kt (T2.g) */
public final class RequestDetailsViewModel {
    /** LT2/g$a; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** LG/n; */
    public Object filteringLogManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LH/x; */
    public Object firewallManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** Lr/a; */
    public Object browsersManager;
    /** Lg5/l; */
    public Object liveData;
    /** Lg5/l; */
    public Object filterRuleEventLiveData;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object filterRuleActions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.T2.RequestDetailsViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T2.RequestDetailsViewModel$a) o0).$init(o1);
        api.T2.RequestDetailsViewModel.l = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.T2.RequestDetailsViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.T2.RequestDetailsViewModel.m = o0;
        return;
    }

    /** <init>(LG/n;Lcom/adguard/android/management/filtering/a;Ly/c;LH/x;Lp0/a;Lh/d;Lr/a;Lm3/N;)V */
    public static void initialize(Object self, Object filteringLogManager, Object filteringManager, Object dnsFilteringManager, Object firewallManager, Object localizationManager, Object appsProvider, Object browsersManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringLogManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(browsersManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.T2.RequestDetailsViewModel) self).filteringLogManager = filteringLogManager;
        ((api.T2.RequestDetailsViewModel) self).filteringManager = filteringManager;
        ((api.T2.RequestDetailsViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.T2.RequestDetailsViewModel) self).firewallManager = firewallManager;
        ((api.T2.RequestDetailsViewModel) self).localizationManager = localizationManager;
        ((api.T2.RequestDetailsViewModel) self).appsProvider = appsProvider;
        ((api.T2.RequestDetailsViewModel) self).browsersManager = browsersManager;
        filteringLogManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringLogManager).$init();
        ((api.T2.RequestDetailsViewModel) self).liveData = filteringLogManager;
        filteringLogManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringLogManager).$init();
        ((api.T2.RequestDetailsViewModel) self).filterRuleEventLiveData = filteringLogManager;
        filteringLogManager = "request-details-view-model";
        filteringLogManager = ((api.m3.Threading) threading).b(filteringLogManager);
        ((api.T2.RequestDetailsViewModel) self).singleThread = filteringLogManager;
        filteringLogManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) filteringLogManager).$init();
        ((api.T2.RequestDetailsViewModel) self).filterRuleActions = filteringLogManager;
        return;
    }

    /** a(LT2/g;)Lh/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).appsProvider;
        return arg1;
    }

    /** b(LT2/g;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c(LT2/g;)LG/n; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).filteringLogManager;
        return arg1;
    }

    /** d(LT2/g;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).filteringManager;
        return arg1;
    }

    /** e(LT2/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).u(arg2);
        return arg1;
    }

    /** f(LT2/g;LG/s;)LG/r; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).D(arg2);
        return arg1;
    }

    /** g(LT2/g;LG/s;)LH0/a; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).E(arg2);
        return arg1;
    }

    /** h(LT2/g;LG/h$n;)LG/h$n; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).F(arg2);
        return arg1;
    }

    /** i(LT2/g;LG/h$o;)LG/h$o; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.T2.RequestDetailsViewModel) arg1).G(arg2);
        return arg1;
    }

    /** k(LT2/g;ILandroid/content/Context;Ljava/util/Map;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object k(Object arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 4;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 1;
                case 2:
                    i4 = arg5;
                    o0 = arg1;
                    i1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o5 = arg6;
                    arg1 = ((api.T2.RequestDetailsViewModel) o0).j(i1, o2, o3, i4, o5);
                    return arg1;
            }
        }
    }

    /** A(J)V */
    public static void A(Object self, long id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.T2.RequestDetailsViewModel) self).singleThread;
        o1 = api.T2.RequestDetailsViewModel$g.$allocate();
        ((api.T2.RequestDetailsViewModel$g) o1).$init(self, id);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** B(Ljava/lang/String;)V */
    public static void B(Object self, Object rule) throws Throwable {
        Object o0 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.T2.RequestDetailsViewModel) self).dnsFilteringManager;
        ((api.y.DnsFilteringManager) o0).g3(rule);
        return;
    }

    /** C(Ljava/lang/String;)V */
    public static void C(Object self, Object rule) throws Throwable {
        Object o0 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.T2.RequestDetailsViewModel) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).g3(rule);
        return;
    }

    /** D(LG/s;)LG/r; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.G.TlsInfo$s) arg1).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "QUIC";
                    block = 3; continue;
                case 2:
                    i0 = ((api.G.TlsInfo$s) arg1).f();
                    o0 = api.com.adguard.corelibs.proxy.ProxyUtils.tlsVersionCodeToString(i0);
                case 3:
                    o1 = api.G.TlsConnectionDetails.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o2 = ((api.G.TlsInfo$s) arg1).c();
                    i3 = ((api.G.TlsInfo$s) arg1).d();
                    iA1 = ((api.G.TlsInfo$s) arg1).e();
                    ((api.G.TlsConnectionDetails) o1).$init(o0, o2, i3, iA1);
                    return o1;
            }
        }
    }

    /** E(LG/s;)LH0/a; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o0 = "X.509";
                        o0 = api.java.security.cert.CertificateFactory.getInstance(o0);
                        o2 = api.java.io.ByteArrayInputStream.$allocate();
                        o3 = ((api.G.TlsInfo$s) arg1).b();
                        ((api.java.io.ByteArrayInputStream) o2).$init(o3);
                        o0 = ((api.java.security.cert.CertificateFactory) o0).generateCertificate(o2);
                        i2 = (o0 instanceof api.java.security.cert.X509Certificate ? 1 : 0);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.security.cert.X509Certificate.class);
                        o2 = o0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (o2 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = api.android.net.http.SslCertificate.$allocate();
                        ((api.android.net.http.SslCertificate) o0).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    o3 = o0;
                    block = 9; continue;
                case 8:
                    o3 = o1;
                case 9:
                    i4 = 0;
                    o4 = null;
                    if (o2 == null) { block = 14; continue; }
                case 10:
                    try {
                        ((api.java.security.cert.X509Certificate) o2).checkValidity();
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    i4 = 1;
                    block = 14; continue;
                case 12:
                    o0 = caughtError;
                case 13:
                    try {
                        o5 = api.T2.RequestDetailsViewModel.m;
                        o6 = "Certificate validity check failed";
                        ((api.C3.Logger) o5).debug(o6, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i16 = i4;
                        if (o3 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.android.net.http.SslCertificate) o3).getIssuedTo();
                        o6 = ((api.android.net.http.SslCertificate$DName) o0).getCName();
                        o0 = ((api.android.net.http.SslCertificate) o3).getIssuedTo();
                        o7 = ((api.android.net.http.SslCertificate$DName) o0).getOName();
                        o0 = ((api.android.net.http.SslCertificate) o3).getIssuedBy();
                        o8 = ((api.android.net.http.SslCertificate$DName) o0).getCName();
                        o0 = ((api.android.net.http.SslCertificate) o3).getIssuedBy();
                        o9 = ((api.android.net.http.SslCertificate$DName) o0).getOName();
                        o11 = ((api.android.net.http.SslCertificate) o3).getValidNotBeforeDate();
                        o12 = ((api.android.net.http.SslCertificate) o3).getValidNotAfterDate();
                        o0 = ((api.G.TlsInfo$s) arg1).b();
                        o4 = "SHA-256";
                        o13 = api.n1.CertificateInfoConverter.b(o0, o4);
                        o0 = ((api.G.TlsInfo$s) arg1).b();
                        o4 = "SHA-1";
                        o14 = api.n1.CertificateInfoConverter.b(o0, o4);
                        o15 = api.n1.CertificateInfoConverter.d(o2);
                        o0 = api.k3.AndroidVersion.a;
                        i0 = ((api.k3.AndroidVersion) o0).isAndroidQOrNewer();
                        if (i0 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        o0 = api.K2.f.a(o3);
                        if (o0 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        o0 = ((api.java.security.cert.X509Certificate) o0).getSerialNumber();
                        if (o0 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        o0 = ((api.java.math.BigInteger) o0).toByteArray();
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        o0 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        o0 = api.n1.CertificateInfoConverter.c(o0);
                        o10 = o0;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        o10 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    try {
                        o0 = api.H0.OriginalCertificateInfo.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        api.kotlin.jvm.internal.Intrinsics.d(o7);
                        api.kotlin.jvm.internal.Intrinsics.d(o8);
                        api.kotlin.jvm.internal.Intrinsics.d(o9);
                        api.kotlin.jvm.internal.Intrinsics.d(o11);
                        api.kotlin.jvm.internal.Intrinsics.d(o12);
                        o5 = o0;
                        ((api.H0.OriginalCertificateInfo) o5).$init(o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, i16);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 23:
                    o1 = o0;
                    block = 25; continue;
                case 24:
                    o2 = api.T2.RequestDetailsViewModel.m;
                    o3 = "Certificate exception occurred";
                    ((api.C3.Logger) o2).m(o3, o0);
                case 25:
                    return o1;
            }
        }
    }

    /** F(LG/h$n;)LG/h$n; */
    public static Object F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i14 = 0, i15 = 0;
        long l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$n) arg1).getAppliedRules();
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 2:
                    if (i5 >= i3) { block = 6; continue; }
                case 3:
                    o6 = ((Object[]) o0)[i5];
                    o7 = ((api.com.adguard.filter.NativeFilterRule) o6).ruleText;
                    i8 = ((api.com.adguard.filter.NativeFilterRule) o6).filterListId;
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o7 = api.e7.Tuples$t.a(o7, o8);
                    i7 = ((api.java.util.HashSet) o1).add(o7);
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.ArrayList) o2).add(o6);
                case 5:
                    i5 = i5 + 1;
                    block = 2; continue;
                case 6:
                    o0 = new api.com.adguard.filter.NativeFilterRule[i4];
                    o0 = ((api.java.util.Collection) o2).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.filter.NativeFilterRule[].class);
                case 7:
                    o8 = o0;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 9:
                    i14 = 1983;
                    i15 = 0;
                    o15 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    l12 = 0L;
                    o1 = arg1;
                    o0 = api.G.FilteringLogEvents$n.b(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, l12, i14, o15);
                    return o0;
            }
        }
    }

    /** G(LG/h$o;)LG/h$o; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o35 = null;
        int i4 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i27 = 0, i28 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0;
        long l8 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.G.FilteringLogEvents$o) arg1).b();
                    o2 = ((api.G.ProxyRequestInfo) o2).getAppliedRules();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o3 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o3).$init();
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).url;
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o5 = ((api.com.adguard.filter.NativeFilterRule) o4).ruleText;
                    i4 = ((api.com.adguard.filter.NativeFilterRule) o4).filterListId;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    ((api.java.util.Set) o3).add(o4);
                case 4:
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).referrer;
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.com.adguard.filter.NativeFilterRule) o4).ruleText;
                    i4 = ((api.com.adguard.filter.NativeFilterRule) o4).filterListId;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    ((api.java.util.Set) o3).add(o4);
                case 6:
                    o4 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).basicContent;
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    o5 = ((api.com.adguard.filter.NativeFilterRule) o4).ruleText;
                    i4 = ((api.com.adguard.filter.NativeFilterRule) o4).filterListId;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.e7.Tuples$t.a(o5, o4);
                    ((api.java.util.Set) o3).add(o4);
                case 8:
                    o4 = api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).$init();
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).url;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).url = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).referrer;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).referrer = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).basicContent;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).basicContent = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).removeparam;
                    i6 = 0;
                    o6 = null;
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 11; continue;
                case 10:
                    o5 = o6;
                case 11:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).removeparam = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).urltransform;
                    if (o5 == null) { block = 13; continue; }
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 14; continue;
                case 13:
                    o5 = o6;
                case 14:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).urltransform = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).xmlprune;
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 17; continue;
                case 16:
                    o5 = o6;
                case 17:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).xmlprune = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).jsonprune;
                    if (o5 == null) { block = 19; continue; }
                case 18:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 20; continue;
                case 19:
                    o5 = o6;
                case 20:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).jsonprune = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).hls;
                    if (o5 == null) { block = 22; continue; }
                case 21:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 23; continue;
                case 22:
                    o5 = o6;
                case 23:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).hls = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).csp;
                    if (o5 == null) { block = 25; continue; }
                case 24:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 26; continue;
                case 25:
                    o5 = o6;
                case 26:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).csp = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).replace;
                    if (o5 == null) { block = 28; continue; }
                case 27:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 29; continue;
                case 28:
                    o5 = o6;
                case 29:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).replace = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).removeheader;
                    if (o5 == null) { block = 31; continue; }
                case 30:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 32; continue;
                case 31:
                    o5 = o6;
                case 32:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).removeheader = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).permissions;
                    if (o5 == null) { block = 34; continue; }
                case 33:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 35; continue;
                case 34:
                    o5 = o6;
                case 35:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).permissions = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).referrerpolicy;
                    if (o5 == null) { block = 37; continue; }
                case 36:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 38; continue;
                case 37:
                    o5 = o6;
                case 38:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).referrerpolicy = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).cookie;
                    if (o5 == null) { block = 40; continue; }
                case 39:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 41; continue;
                case 40:
                    o5 = o6;
                case 41:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).cookie = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).stealth;
                    if (o5 == null) { block = 43; continue; }
                case 42:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o5 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                    block = 44; continue;
                case 43:
                    o5 = o6;
                case 44:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).stealth = o5;
                    o5 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).extension;
                    if (o5 == null) { block = 46; continue; }
                case 45:
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o6 = ((api.T2.RequestDetailsViewModel) o0).o(o5, o3);
                case 46:
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).extension = o6;
                    o2 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o2).badfilter;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o4).badfilter = o2;
                    o5 = ((api.G.FilteringLogEvents$o) arg1).b();
                    i34 = 0x7bffff;
                    i35 = 0;
                    o35 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    l19 = 0L;
                    l21 = 0L;
                    l23 = 0L;
                    l25 = 0L;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    o29 = o4;
                    o2 = api.G.ProxyRequestInfo.b(o5, o6, o7, l8, o10, o11, o12, o13, o14, o15, i16, o17, o18, l19, l21, l23, l25, o27, o28, o29, o30, o31, o32, o33, i34, o35);
                    o1 = ((api.G.FilteringLogEvents$o) o1).c(o2);
                    return o1;
            }
        }
    }

    /** j(ILandroid/content/Context;Ljava/util/Map;ZLkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object j(Object self, int arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Integer.valueOf(arg1);
                    arg3 = ((api.java.util.Map) arg3).get(o0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    iA3 = ((api.java.lang.Number) arg3).intValue();
                    arg2 = ((api.android.content.Context) arg2).getString(iA3);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.kotlin.jvm.functions.Function1) arg5).invoke(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.p1.Filter.class);
                    if (oA1 == null) { block = 11; continue; }
                case 4:
                    if (arg4 == 0) { block = 10; continue; }
                case 5:
                    arg2 = ((api.T2.RequestDetailsViewModel) self).localizationManager;
                    iA3 = ((api.p1.Filter) oA1).getId();
                    arg2 = ((api.p0.LocalizationManager) arg2).P0(iA3);
                    if (arg2 == null) { block = 8; continue; }
                case 6:
                    arg2 = ((api.q1.LocalizationInfo) arg2).b();
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    oA1 = ((api.p1.Filter) oA1).getName();
                case 9:
                    arg2 = oA1;
                    block = 12; continue;
                case 10:
                    oA1 = ((api.p1.Filter) oA1).getName();
                    block = 9; continue;
                case 11:
                    iA2 = 0;
                    arg2 = null;
                case 12:
                    return arg2;
            }
        }
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object rule) throws Throwable {
        Object o0 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.T2.RequestDetailsViewModel) self).dnsFilteringManager;
        ((api.y.DnsFilteringManager) o0).j1(rule);
        return;
    }

    /** m(LH/w;I)V */
    public static void m(Object self, Object strategy, int uid) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(strategy, o0);
                    i0 = (strategy instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    o0 = api.java.lang.Boolean.TRUE;
                    strategy = ((api.H.FirewallManager) strategy).e5(uid, o0);
                    ((api.m3.Future) strategy).c();
                    block = 20; continue;
                case 2:
                    i0 = (strategy instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    o0 = api.java.lang.Boolean.TRUE;
                    strategy = ((api.H.FirewallManager) strategy).k7(uid, o0);
                    ((api.m3.Future) strategy).c();
                    block = 20; continue;
                case 4:
                    i0 = (strategy instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    o0 = api.java.lang.Boolean.TRUE;
                    strategy = ((api.H.FirewallManager) strategy).U6(uid, o0);
                    ((api.m3.Future) strategy).c();
                    block = 20; continue;
                case 6:
                    i0 = (strategy instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    o0 = api.java.lang.Boolean.TRUE;
                    strategy = ((api.H.FirewallManager) strategy).T7(uid, o0);
                    ((api.m3.Future) strategy).c();
                    block = 20; continue;
                case 8:
                    i0 = (strategy instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    o0 = api.java.lang.Boolean.TRUE;
                    strategy = ((api.H.FirewallManager) strategy).Z5(uid, o0);
                    ((api.m3.Future) strategy).c();
                    block = 20; continue;
                case 10:
                    uid = (strategy instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    i0 = 1;
                    if (uid == 0) { block = 12; continue; }
                case 11:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    ((api.H.FirewallManager) strategy).da(i0);
                    block = 20; continue;
                case 12:
                    uid = (strategy instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (uid == 0) { block = 14; continue; }
                case 13:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    ((api.H.FirewallManager) strategy).U5(i0);
                    block = 20; continue;
                case 14:
                    uid = (strategy instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (uid == 0) { block = 16; continue; }
                case 15:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    ((api.H.FirewallManager) strategy).W8(i0);
                    block = 20; continue;
                case 16:
                    uid = (strategy instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (uid == 0) { block = 18; continue; }
                case 17:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    ((api.H.FirewallManager) strategy).U3(i0);
                    block = 20; continue;
                case 18:
                    iA1 = (strategy instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    strategy = ((api.T2.RequestDetailsViewModel) self).firewallManager;
                    ((api.H.FirewallManager) strategy).N5(i0);
                case 20:
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object rule) throws Throwable {
        Object o0 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.T2.RequestDetailsViewModel) self).filteringManager;
        ((api.com.adguard.android.management.filtering.FilteringManager) o0).j1(rule);
        return;
    }

    /** o([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Set;)[Lcom/adguard/filter/NativeFilterRule; */
    public static Object o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.com.adguard.filter.NativeFilterRule) o4).ruleText;
                    i6 = ((api.com.adguard.filter.NativeFilterRule) o4).filterListId;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    i5 = ((api.java.util.Set) arg2).add(o5);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o4);
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = new api.com.adguard.filter.NativeFilterRule[i2];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.filter.NativeFilterRule[].class);
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 1;
                    if (iA2 != 0) { block = 7; continue; }
                case 6:
                    i2 = i0;
                case 7:
                    iA2 = i2 ^ 1;
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T2.RequestDetailsViewModel) self).filterRuleActions;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.T2.FilterRuleAction.class);
                    api.x3.CloseableExtensions.a(o1);
                    block = 1; continue;
                case 3:
                    ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
                    return;
            }
        }
    }

    /** p(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object p(Object self, Object context, int filterId) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (context != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    context = null;
                    return context;
                case 2:
                    i0 = -1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.l.Cy;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o4 = api.f7.L.e(o0);
                    o6 = api.T2.RequestDetailsViewModel$d.$allocate();
                    ((api.T2.RequestDetailsViewModel$d) o6).$init(self);
                    i5 = 0;
                    o5 = null;
                    o1 = self;
                    i2 = filterId;
                    o3 = context;
                    context = ((api.T2.RequestDetailsViewModel) o1).j(i2, o3, o4, i5, o6);
                    return context;
            }
        }
    }

    /** q(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object q(Object self, Object context, int filterId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (context != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    context = null;
                    return context;
                case 2:
                    i0 = -1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.l.Cy;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    i1 = -2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.l.Gv;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0, (api.e7.Tuples$n) o1};
                    o4 = api.f7.L.k(o0);
                    o6 = api.T2.RequestDetailsViewModel$e.$allocate();
                    ((api.T2.RequestDetailsViewModel$e) o6).$init(self);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = self;
                    i2 = filterId;
                    o3 = context;
                    context = api.T2.RequestDetailsViewModel.k(o1, i2, o3, o4, i5, o6, i7, o8);
                    return context;
            }
        }
    }

    /** r(LG/h;)LT2/c; */
    public static Object r(Object self, Object event) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.T2.FilterRuleActionSupporter.a;
                    event = ((api.T2.FilterRuleActionSupporter) o0).a(event);
                    if (event == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.T2.RequestDetailsViewModel) self).filterRuleActions;
                    ((api.java.util.ArrayList) o0).add(event);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    event = null;
                case 3:
                    return event;
            }
        }
    }

    /** s(LG/h;)Ljava/util/List; */
    public static Object s(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.g(event, o0);
        o0 = api.T2.FilterRuleActionSupporter.a;
        event = ((api.T2.FilterRuleActionSupporter) o0).b(event);
        o0 = ((api.T2.RequestDetailsViewModel) self).filterRuleActions;
        ((api.java.util.ArrayList) o0).addAll(event);
        return event;
    }

    /** t()Lg5/l; */
    public static Object getFilterRuleEventLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.RequestDetailsViewModel) self).filterRuleEventLiveData;
        return o0;
    }

    /** u(Ljava/lang/String;)Ljava/lang/String; */
    public static Object u(Object self, Object packageName) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.RequestDetailsViewModel) self).appsProvider;
        packageName = ((api.h.AppsProvider) o0).m(packageName);
        return packageName;
    }

    /** v()Lg5/l; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.RequestDetailsViewModel) self).liveData;
        return o0;
    }

    /** w(LT2/k;)V */
    public static void w(Object self, Object ruleType) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ruleType";
                    api.kotlin.jvm.internal.Intrinsics.g(ruleType, o0);
                    o0 = api.T2.RequestDetailsViewModel$c.a;
                    iA1 = ((api.java.lang.Enum) ruleType).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.Hw;
                    block = 5; continue;
                case 3:
                    ruleType = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) ruleType).$init();
                    throw (Throwable) ruleType;
                case 4:
                    iA1 = api.e.l.Kw;
                case 5:
                    ((api.T2.RequestDetailsViewModel) self).z(iA1);
                    return;
            }
        }
    }

    /** x(LT2/k;)V */
    public static void x(Object self, Object ruleType) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ruleType";
                    api.kotlin.jvm.internal.Intrinsics.g(ruleType, o0);
                    o0 = api.T2.RequestDetailsViewModel$c.a;
                    iA1 = ((api.java.lang.Enum) ruleType).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.Iw;
                    block = 5; continue;
                case 3:
                    ruleType = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) ruleType).$init();
                    throw (Throwable) ruleType;
                case 4:
                    iA1 = api.e.l.Lw;
                case 5:
                    ((api.T2.RequestDetailsViewModel) self).z(iA1);
                    return;
            }
        }
    }

    /** y(LT2/k;)V */
    public static void y(Object self, Object ruleType) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ruleType";
                    api.kotlin.jvm.internal.Intrinsics.g(ruleType, o0);
                    o0 = api.T2.RequestDetailsViewModel$c.a;
                    iA1 = ((api.java.lang.Enum) ruleType).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    iA1 = api.e.l.Jw;
                    block = 5; continue;
                case 3:
                    ruleType = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) ruleType).$init();
                    throw (Throwable) ruleType;
                case 4:
                    iA1 = api.e.l.Mw;
                case 5:
                    ((api.T2.RequestDetailsViewModel) self).z(iA1);
                    return;
            }
        }
    }

    /** z(I)V */
    public static void z(Object self, int messageId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.T2.RequestDetailsViewModel) self).singleThread;
        o1 = api.T2.RequestDetailsViewModel$f.$allocate();
        ((api.T2.RequestDetailsViewModel$f) o1).$init(self, messageId);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
