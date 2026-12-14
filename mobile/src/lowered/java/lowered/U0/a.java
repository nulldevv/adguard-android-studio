package lowered.U0;

/** U0.a */
public final class a {
    /** LF5/f; */
    public Object a;
    /** Lq4/a; */
    public Object b;

    /** <init>(LF5/f;Lq4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.U0.a) self).a = arg1;
        ((api.U0.a) self).b = arg2;
        return;
    }

    /** a(LC/d$d;)[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.C.d$d) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    o2 = api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig.$allocate();
                    o3 = ((api.C.a) o1).e();
                    o1 = ((api.C.a) o1).f();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig) o2).$init(o3, o1);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 3; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig[iA1];
                    arg1 = ((api.java.util.Collection) o0).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig[].class);
                    return arg1;
            }
        }
    }

    /** b()Lcom/adguard/corelibs/proxy/FilteringConfig$ClickedLinksInterceptionConfig; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.com.adguard.corelibs.proxy.FilteringConfig$ClickedLinksInterceptionConfig.$allocate();
        ((api.com.adguard.corelibs.proxy.FilteringConfig$ClickedLinksInterceptionConfig) o0).$init();
        i1 = 1;
        ((api.com.adguard.corelibs.proxy.FilteringConfig$ClickedLinksInterceptionConfig) o0).setSubscriptionEnabled(i1);
        ((api.com.adguard.corelibs.proxy.FilteringConfig$ClickedLinksInterceptionConfig) o0).setUserscriptEnabled(i1);
        return o0;
    }

    /** c(Lcom/adguard/android/management/filtering/a$c;)Lcom/adguard/corelibs/proxy/FilteringConfig$Stealthmode; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.adguard.android.management.filtering.a$c) arg1).e();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).$init();
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).i();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$d) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockFirstPartyCookies(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).i();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$d) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockFirstPartyCookiesMin(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).o();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$g) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockThirdPartyCookies(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).o();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$g) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockThirdPartyCookiesMin(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).f();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$c) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setHideUserAgent(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).f();
                    o2 = ((api.com.adguard.android.management.filtering.a$c$c) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setCustomUserAgent(o2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).d();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$a) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setHideIp(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).d();
                    o2 = ((api.com.adguard.android.management.filtering.a$c$a) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setCustomIp(o2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).e();
                    i2 = ((api.com.adguard.android.management.filtering.a$c$b) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setRemoveReferrerFromThirdPartyRequests(i2);
                    o2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).e();
                    o2 = ((api.com.adguard.android.management.filtering.a$c$b) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setCustomReferrer(o2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserLocationApi(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserPushApi(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).c();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setPreventWebRtcIpLeak(i2);
                    i2 = 0;
                    o2 = null;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserFlash(i2);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserJava(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).h();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockThirdPartyAuthorization(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).g();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setDisableThirdPartyCache(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).l();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setRemoveXClientDataHeader(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).m();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setSendDoNotTrackSignals(i2);
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).j();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setHideSearchQueries(i2);
                    o2 = api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).$init();
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k();
                    i3 = ((api.com.adguard.android.management.filtering.a$c$e) o3).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setClientHelloSplitFragmentSize(i3);
                    o3 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
                    o4 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k();
                    o4 = ((api.com.adguard.android.management.filtering.a$c$e) o4).b();
                    o3 = ((api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion) o3).toSplitStrategy(o4);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setClientHelloSplitStrategy(o3);
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k();
                    i3 = ((api.com.adguard.android.management.filtering.a$c$e) o3).d();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setHttpSplitFragmentSize(i3);
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).n();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setSplitDelayMs(i3);
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k();
                    i3 = ((api.com.adguard.android.management.filtering.a$c$e) o3).c();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setHttpSpaceJuggling(i3);
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k();
                    i3 = ((api.com.adguard.android.management.filtering.a$c$e) o3).e();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setIncreaseFirstPacketSize(i3);
                    arg1 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k();
                    iA1 = ((api.com.adguard.android.management.filtering.a$c$e) arg1).f();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    o0 = o2;
                case 4:
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setAntiDpiConfig(o0);
                    return o1;
            }
        }
    }

    /** d(Lcom/adguard/android/storage/FilteringQuality;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.storage.FilteringQuality.Simple;
                    if (arg1 == o0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = "\n";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg2;
                    arg1 = api.N8.o.D0(o0, o1, i2, i3, i4, o5);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 7; continue; }
                case 4:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 5:
                    o2 = api.Y2.f.a;
                    i1 = ((api.Y2.f) o2).a(o1);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(arg2);
                    block = 3; continue;
                case 7:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = "\n";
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
                    arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    return arg1;
            }
        }
    }

    /** e(LU3/e;LC/d$d;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packager";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.U0.a$n.e;
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$o.$allocate();
                    ((api.U0.a$o) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.C.d$d) arg2).a();
                    arg2 = ((api.U0.a) self).j(arg2);
                    o0 = "Enabled extensions";
                    api.g.p.a(arg1, o0, arg2);
                case 2:
                    return;
            }
        }
    }

    /** f(LU3/e;Lcom/adguard/android/management/filtering/a$c$f;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U0.a$y.$allocate();
                    ((api.U0.a$y) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.U0.a$z.$allocate();
                    ((api.U0.a$z) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$A.$allocate();
                    ((api.U0.a$A) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$B.$allocate();
                    ((api.U0.a$B) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$C.$allocate();
                    ((api.U0.a$C) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$D.$allocate();
                    ((api.U0.a$D) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$E.$allocate();
                    ((api.U0.a$E) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$d.$allocate();
                    ((api.U0.a$d) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$e.$allocate();
                    ((api.U0.a$e) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$f.$allocate();
                    ((api.U0.a$f) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$g.$allocate();
                    ((api.U0.a$g) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$h.$allocate();
                    ((api.U0.a$h) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$i.$allocate();
                    ((api.U0.a$i) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$j.$allocate();
                    ((api.U0.a$j) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$k.$allocate();
                    ((api.U0.a$k) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$l.$allocate();
                    ((api.U0.a$l) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$m.$allocate();
                    ((api.U0.a$m) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$p.$allocate();
                    ((api.U0.a$p) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$q.$allocate();
                    ((api.U0.a$q) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$r.$allocate();
                    ((api.U0.a$r) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$s.$allocate();
                    ((api.U0.a$s) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$t.$allocate();
                    ((api.U0.a$t) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$u.$allocate();
                    ((api.U0.a$u) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$v.$allocate();
                    ((api.U0.a$v) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$w.$allocate();
                    ((api.U0.a$w) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    o0 = api.U0.a$x.$allocate();
                    ((api.U0.a$x) o0).$init(arg2);
                    ((api.U3.e) arg1).i(o0);
                    return;
            }
        }
    }

    /** g(LU3/e;Lcom/adguard/android/management/filtering/a$c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "packager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "paramsFromFiltering";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.U0.a$a.e;
        ((api.U3.e) arg1).i(o0);
        o0 = api.U0.a$b.$allocate();
        ((api.U0.a$b) o0).$init(arg2);
        ((api.U3.e) arg1).i(o0);
        o0 = api.U0.a$c.$allocate();
        ((api.U0.a$c) o0).$init(arg2);
        ((api.U3.e) arg1).i(o0);
        o0 = ((api.com.adguard.android.management.filtering.a$c) arg2).e();
        ((api.U0.a) self).f(arg1, o0);
        arg2 = ((api.com.adguard.android.management.filtering.a$c) arg2).a();
        arg2 = ((api.U0.a) self).k(arg2);
        o0 = "Filters";
        api.g.p.a(arg1, o0, arg2);
        return;
    }

    /** h(Landroid/content/Context;Lcom/adguard/android/management/filtering/a$c;LC/d$d;)Lcom/adguard/corelibs/proxy/FilteringConfig; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "paramsFromFiltering";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = api.com.adguard.corelibs.proxy.FilteringConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setAdguardHeadersEnabled(i0);
                    o0 = ((api.U0.a) self).a;
                    o0 = ((api.F5.f) o0).a();
                    o0 = ((api.F5.e) o0).c();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setLocale(o0);
                    o0 = ((api.com.adguard.android.management.filtering.a$c) arg2).a();
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setAdBlockingEnabled(i0);
                    i0 = ((api.com.adguard.android.management.filtering.a$c) arg2).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.corelibs.proxy.FilteringConfig$Safebrowsing.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Safebrowsing) o0).$init();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setSafebrowsingConfig(o0);
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.a$c) arg2).a();
                    o1 = ((api.com.adguard.android.management.filtering.a$c) arg2).c();
                    o0 = ((api.U0.a) self).i(o0, o1);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setFilters(o0);
                    arg3 = ((api.U0.a) self).a(arg3);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setUserscripts(arg3);
                    arg3 = ((api.U0.a) self).c(arg2);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setStealthmodeConfig(arg3);
                    iA3 = -1;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setUserFilterListId(iA3);
                    arg3 = ((api.U0.a) self).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setClickedLinksInterceptionConfig(arg3);
                    iA2 = ((api.com.adguard.android.management.filtering.a$c) arg2).f();
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    arg2 = api.q0.a.q;
                    arg3 = ((api.U0.a) self).b;
                    arg2 = ((api.q0.a$d) arg2).c(arg3);
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    arg3 = api.com.adguard.corelibs.proxy.FilteringConfig$HarWriter.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$HarWriter) arg3).$init();
                    arg2 = ((api.l4.e) arg2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$HarWriter) arg3).setLocation(arg2);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) arg1).setHarWriterConfig(arg3);
                case 5:
                    return arg1;
            }
        }
    }

    /** i(Ljava/util/Map;Lcom/adguard/android/storage/FilteringQuality;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Map) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).$init();
                    o4 = ((api.p1.d) o2).a();
                    o4 = ((api.p1.a) o4).h();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setName(o4);
                    i4 = ((api.p1.d) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setListId(i4);
                    o1 = ((api.U0.a) self).d(arg2, o1);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setContent(o1);
                    o1 = ((api.p1.d) o2).c();
                    i1 = ((api.p1.b) o1).c();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setTrusted(i1);
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setStrictBlocked(i1);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** j(Ljava/util/List;)Ljava/util/List; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    o2 = ((api.C.a) o1).d();
                    o2 = ((api.C.c) o2).j();
                    o3 = ((api.C.a) o1).d();
                    o3 = ((api.C.c) o3).n();
                    o1 = ((api.C.a) o1).d();
                    o1 = ((api.C.c) o1).m();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "name=[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = "], version=[";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = "], url=[";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** k(Ljava/util/Map;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Map) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = ((api.p1.d) o2).b();
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 3:
                    i6 = ((api.java.lang.CharSequence) o1).length();
                    if (i4 >= i6) { block = 7; continue; }
                case 4:
                    i6 = ((api.java.lang.CharSequence) o1).charAt(i4);
                    i7 = 10;
                    if (i6 != i7) { block = 6; continue; }
                case 5:
                    i5 = i5 + 1;
                case 6:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 7:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    o4 = ((api.p1.d) o2).a();
                    o4 = ((api.p1.a) o4).g();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l6 = ((api.java.util.Date) o4).getTime();
                    o4 = api.java.lang.Long.valueOf(l6);
                    block = 10; continue;
                case 9:
                    i4 = 0;
                    o4 = null;
                case 10:
                    o2 = ((api.p1.d) o2).c();
                    i2 = ((api.p1.b) o2).c();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "id=[";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i3);
                    o3 = "], rules count=[";
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o3 = "], hash=[";
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    ((api.java.lang.StringBuilder) o6).append(i1);
                    o1 = "], update time=[";
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    ((api.java.lang.StringBuilder) o6).append$2(o4);
                    o1 = "], trusted=[";
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    ((api.java.lang.StringBuilder) o6).append$2(i2);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 11:
                    return o0;
            }
        }
    }
}
