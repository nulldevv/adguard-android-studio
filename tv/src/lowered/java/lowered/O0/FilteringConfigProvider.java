package lowered.O0;

/** FilteringConfigProvider.kt (O0.a) */
public final class FilteringConfigProvider {
    /** LB4/f; */
    public Object localization;
    /** Lt3/a; */
    public Object fsAdapter;

    /** <init>(LB4/f;Lt3/a;)V */
    public static void initialize(Object self, Object localization, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O0.FilteringConfigProvider) self).localization = localization;
        ((api.O0.FilteringConfigProvider) self).fsAdapter = fsAdapter;
        return;
    }

    /** a(LA/f$a;)[Lcom/adguard/corelibs/proxy/FilteringConfig$UserscriptConfig; */
    public static Object a(Object self, Object paramsFromExtensions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (paramsFromExtensions != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    paramsFromExtensions = null;
                    return paramsFromExtensions;
                case 2:
                    paramsFromExtensions = ((api.A.ExtensionsManager$a) paramsFromExtensions).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(paramsFromExtensions, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    paramsFromExtensions = ((api.java.lang.Iterable) paramsFromExtensions).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) paramsFromExtensions).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) paramsFromExtensions).next();
                    o1 = bridge.Runtime.cast(o1, api.A.Extension.class);
                    o2 = api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig.$allocate();
                    o3 = ((api.A.Extension) o1).e();
                    o1 = ((api.A.Extension) o1).f();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig) o2).$init(o3, o1);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 3; continue;
                case 5:
                    iA1 = 0;
                    paramsFromExtensions = null;
                    paramsFromExtensions = new api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig[iA1];
                    paramsFromExtensions = ((api.java.util.Collection) o0).toArray(paramsFromExtensions);
                    paramsFromExtensions = bridge.Runtime.cast(paramsFromExtensions, api.com.adguard.corelibs.proxy.FilteringConfig$UserscriptConfig[].class);
                    return paramsFromExtensions;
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
    public static Object c(Object self, Object paramsFromFiltering) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    paramsFromFiltering = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).e();
                    i0 = 0;
                    o0 = null;
                    if (paramsFromFiltering != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).$init();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getFirstPartyCookieParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$d) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockFirstPartyCookies(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getFirstPartyCookieParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$d) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockFirstPartyCookiesMin(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getThirdPartyCookieParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$g) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockThirdPartyCookies(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getThirdPartyCookieParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$g) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockThirdPartyCookiesMin(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getCustomUserAgentParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$c) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setHideUserAgent(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getCustomUserAgentParams();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$c) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setCustomUserAgent(o2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getCustomIPAddressParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$a) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setHideIp(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getCustomIPAddressParams();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$a) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setCustomIp(o2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getCustomRefererParams();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$b) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setRemoveReferrerFromThirdPartyRequests(i2);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getCustomRefererParams();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$b) o2).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setCustomReferrer(o2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getBlockLocation();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserLocationApi(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getBlockPushApi();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserPushApi(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getBlockWebRtc();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setPreventWebRtcIpLeak(i2);
                    i2 = 0;
                    o2 = null;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserFlash(i2);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockBrowserJava(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getDisableThirdPartyRequestsAuthorization();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setBlockThirdPartyAuthorization(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getDisableCacheForThirdPartyRequests();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setDisableThirdPartyCache(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getRemoveXClientDataHeader();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setRemoveXClientDataHeader(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getSendDoNotTrackSignals();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setSendDoNotTrackSignals(i2);
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getHideSearchQuery();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode) o1).setHideSearchQueries(i2);
                    o2 = api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).$init();
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getProtectFromDpiParams();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o3).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setClientHelloSplitFragmentSize(i3);
                    o3 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.Companion;
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getProtectFromDpiParams();
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o4).b();
                    o3 = ((api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion) o3).toSplitStrategy(o4);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setClientHelloSplitStrategy(o3);
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getProtectFromDpiParams();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o3).d();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setHttpSplitFragmentSize(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getSplitDelayMs();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setSplitDelayMs(i3);
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getProtectFromDpiParams();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o3).c();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setHttpSpaceJuggling(i3);
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getProtectFromDpiParams();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o3).e();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Stealthmode$AntiDpiConfig) o2).setIncreaseFirstPacketSize(i3);
                    paramsFromFiltering = ((api.com.adguard.android.management.filtering.FilteringManager$c$f) paramsFromFiltering).getProtectFromDpiParams();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager$c$e) paramsFromFiltering).f();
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
    public static Object d(Object self, Object filteringQuality, Object rules) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.storage.FilteringQuality.Simple;
                    if (filteringQuality == o0) { block = 2; continue; }
                case 1:
                    return rules;
                case 2:
                    filteringQuality = "\n";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) filteringQuality};
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = rules;
                    filteringQuality = api.V7.o.D0(o0, o1, i2, i3, i4, o5);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    filteringQuality = ((api.java.lang.Iterable) filteringQuality).iterator();
                case 3:
                    iA2 = ((api.java.util.Iterator) filteringQuality).hasNext();
                    if (iA2 == 0) { block = 7; continue; }
                case 4:
                    rules = ((api.java.util.Iterator) filteringQuality).next();
                    o1 = rules;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 <= 0) { block = 3; continue; }
                case 5:
                    o2 = api.d2.FilterUtils.a;
                    i1 = ((api.d2.FilterUtils) o2).a(o1);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(rules);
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
                    filteringQuality = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    return filteringQuality;
            }
        }
    }

    /** e(LX2/e;LA/f$a;)V */
    public static void e(Object self, Object packager, Object paramsFromExtensions) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packager";
                    api.kotlin.jvm.internal.Intrinsics.f(packager, o0);
                    o0 = api.O0.FilteringConfigProvider$n.e;
                    ((api.X2.TablePrinterPackager$e) packager).i(o0);
                    o0 = api.O0.FilteringConfigProvider$o.$allocate();
                    ((api.O0.FilteringConfigProvider$o) o0).$init(paramsFromExtensions);
                    ((api.X2.TablePrinterPackager$e) packager).i(o0);
                    if (paramsFromExtensions == null) { block = 2; continue; }
                case 1:
                    paramsFromExtensions = ((api.A.ExtensionsManager$a) paramsFromExtensions).a();
                    paramsFromExtensions = ((api.O0.FilteringConfigProvider) self).j(paramsFromExtensions);
                    o0 = "Enabled extensions";
                    api.g.TablePrinterPackagerExtensions.a(packager, o0, paramsFromExtensions);
                case 2:
                    return;
            }
        }
    }

    /** f(LX2/e;Lcom/adguard/android/management/filtering/a$c$f;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.O0.FilteringConfigProvider$y.$allocate();
                    ((api.O0.FilteringConfigProvider$y) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.O0.FilteringConfigProvider$z.$allocate();
                    ((api.O0.FilteringConfigProvider$z) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$A.$allocate();
                    ((api.O0.FilteringConfigProvider$A) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$B.$allocate();
                    ((api.O0.FilteringConfigProvider$B) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$C.$allocate();
                    ((api.O0.FilteringConfigProvider$C) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$D.$allocate();
                    ((api.O0.FilteringConfigProvider$D) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$E.$allocate();
                    ((api.O0.FilteringConfigProvider$E) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$d.$allocate();
                    ((api.O0.FilteringConfigProvider$d) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$e.$allocate();
                    ((api.O0.FilteringConfigProvider$e) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$f.$allocate();
                    ((api.O0.FilteringConfigProvider$f) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$g.$allocate();
                    ((api.O0.FilteringConfigProvider$g) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$h.$allocate();
                    ((api.O0.FilteringConfigProvider$h) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$i.$allocate();
                    ((api.O0.FilteringConfigProvider$i) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$j.$allocate();
                    ((api.O0.FilteringConfigProvider$j) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$k.$allocate();
                    ((api.O0.FilteringConfigProvider$k) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$l.$allocate();
                    ((api.O0.FilteringConfigProvider$l) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$m.$allocate();
                    ((api.O0.FilteringConfigProvider$m) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$p.$allocate();
                    ((api.O0.FilteringConfigProvider$p) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$q.$allocate();
                    ((api.O0.FilteringConfigProvider$q) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$r.$allocate();
                    ((api.O0.FilteringConfigProvider$r) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$s.$allocate();
                    ((api.O0.FilteringConfigProvider$s) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$t.$allocate();
                    ((api.O0.FilteringConfigProvider$t) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$u.$allocate();
                    ((api.O0.FilteringConfigProvider$u) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$v.$allocate();
                    ((api.O0.FilteringConfigProvider$v) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$w.$allocate();
                    ((api.O0.FilteringConfigProvider$w) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    o0 = api.O0.FilteringConfigProvider$x.$allocate();
                    ((api.O0.FilteringConfigProvider$x) o0).$init(arg2);
                    ((api.X2.TablePrinterPackager$e) arg1).i(o0);
                    return;
            }
        }
    }

    /** g(LX2/e;Lcom/adguard/android/management/filtering/a$c;)V */
    public static void g(Object self, Object packager, Object paramsFromFiltering) throws Throwable {
        Object o0 = null;
        o0 = "packager";
        api.kotlin.jvm.internal.Intrinsics.f(packager, o0);
        o0 = "paramsFromFiltering";
        api.kotlin.jvm.internal.Intrinsics.f(paramsFromFiltering, o0);
        o0 = api.O0.FilteringConfigProvider$a.e;
        ((api.X2.TablePrinterPackager$e) packager).i(o0);
        o0 = api.O0.FilteringConfigProvider$b.$allocate();
        ((api.O0.FilteringConfigProvider$b) o0).$init(paramsFromFiltering);
        ((api.X2.TablePrinterPackager$e) packager).i(o0);
        o0 = api.O0.FilteringConfigProvider$c.$allocate();
        ((api.O0.FilteringConfigProvider$c) o0).$init(paramsFromFiltering);
        ((api.X2.TablePrinterPackager$e) packager).i(o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).e();
        ((api.O0.FilteringConfigProvider) self).f(packager, o0);
        paramsFromFiltering = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).a();
        paramsFromFiltering = ((api.O0.FilteringConfigProvider) self).k(paramsFromFiltering);
        o0 = "Filters";
        api.g.TablePrinterPackagerExtensions.a(packager, o0, paramsFromFiltering);
        return;
    }

    /** h(Landroid/content/Context;Lcom/adguard/android/management/filtering/a$c;LA/f$a;)Lcom/adguard/corelibs/proxy/FilteringConfig; */
    public static Object h(Object self, Object context, Object paramsFromFiltering, Object paramsFromExtensions) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    context = "paramsFromFiltering";
                    api.kotlin.jvm.internal.Intrinsics.f(paramsFromFiltering, context);
                    context = api.com.adguard.corelibs.proxy.FilteringConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setAdguardHeadersEnabled(i0);
                    o0 = ((api.O0.FilteringConfigProvider) self).localization;
                    o0 = ((api.B4.Localization) o0).a();
                    o0 = ((api.B4.LocaleInfo) o0).c();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setLocale(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).a();
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setAdBlockingEnabled(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.corelibs.proxy.FilteringConfig$Safebrowsing.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$Safebrowsing) o0).$init();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setSafebrowsingConfig(o0);
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).a();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).c();
                    o0 = ((api.O0.FilteringConfigProvider) self).i(o0, o1);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setFilters(o0);
                    paramsFromExtensions = ((api.O0.FilteringConfigProvider) self).a(paramsFromExtensions);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setUserscripts(paramsFromExtensions);
                    paramsFromExtensions = ((api.O0.FilteringConfigProvider) self).c(paramsFromFiltering);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setStealthmodeConfig(paramsFromExtensions);
                    iA3 = -1;
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setUserFilterListId(iA3);
                    paramsFromExtensions = ((api.O0.FilteringConfigProvider) self).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setClickedLinksInterceptionConfig(paramsFromExtensions);
                    iA2 = ((api.com.adguard.android.management.filtering.FilteringManager$c) paramsFromFiltering).f();
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    paramsFromFiltering = api.l0.LogDataManager.q;
                    paramsFromExtensions = ((api.O0.FilteringConfigProvider) self).fsAdapter;
                    paramsFromFiltering = ((api.l0.LogDataManager$d) paramsFromFiltering).c(paramsFromExtensions);
                    if (paramsFromFiltering == null) { block = 5; continue; }
                case 4:
                    paramsFromExtensions = api.com.adguard.corelibs.proxy.FilteringConfig$HarWriter.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$HarWriter) paramsFromExtensions).$init();
                    paramsFromFiltering = ((api.o3.Url) paramsFromFiltering).a();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$HarWriter) paramsFromExtensions).setLocation(paramsFromFiltering);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig) context).setHarWriterConfig(paramsFromExtensions);
                case 5:
                    return context;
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
                    o2 = bridge.Runtime.cast(o2, api.h1.FilterWithMeta.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig.$allocate();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).$init();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o4 = ((api.h1.Filter) o4).getName();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setName(o4);
                    i4 = ((api.h1.FilterWithMeta) o2).b();
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setListId(i4);
                    o1 = ((api.O0.FilteringConfigProvider) self).d(arg2, o1);
                    ((api.com.adguard.corelibs.proxy.FilteringConfig$FilterConfig) o3).setContent(o1);
                    o1 = ((api.h1.FilterWithMeta) o2).c();
                    i1 = ((api.h1.FilterMeta) o1).c();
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
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A.Extension.class);
                    o2 = ((api.A.Extension) o1).d();
                    o2 = ((api.A.ExtensionMeta) o2).getName();
                    o3 = ((api.A.Extension) o1).d();
                    o3 = ((api.A.ExtensionMeta) o3).getVersion();
                    o1 = ((api.A.Extension) o1).d();
                    o1 = ((api.A.ExtensionMeta) o1).getUrlForUpdate();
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
                    o2 = bridge.Runtime.cast(o2, api.h1.FilterWithMeta.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = ((api.h1.FilterWithMeta) o2).b();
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
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o4 = ((api.h1.Filter) o4).getLastTimeDownloaded();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l6 = ((api.java.util.Date) o4).getTime();
                    o4 = api.java.lang.Long.valueOf(l6);
                    block = 10; continue;
                case 9:
                    i4 = 0;
                    o4 = null;
                case 10:
                    o2 = ((api.h1.FilterWithMeta) o2).c();
                    i2 = ((api.h1.FilterMeta) o2).c();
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
                    ((api.java.lang.StringBuilder) o6).append$3(i2);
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
