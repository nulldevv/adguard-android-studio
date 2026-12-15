package lowered.I2;

/** TrackingProtectionViewModel.kt (I2.b0) */
public final class TrackingProtectionViewModel {
    /** LK0/a; */
    public Object plusManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object plusManager, Object filteringManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.TrackingProtectionViewModel) self).plusManager = plusManager;
        ((api.I2.TrackingProtectionViewModel) self).filteringManager = filteringManager;
        plusManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) plusManager).$init();
        ((api.I2.TrackingProtectionViewModel) self).configurationLiveData = plusManager;
        plusManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        filteringManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) plusManager).$init(filteringManager, iA3, filteringManager);
        ((api.I2.TrackingProtectionViewModel) self).configurationHolder = plusManager;
        plusManager = "tracking-protection-vm";
        plusManager = ((api.m3.Threading) threading).b(plusManager);
        ((api.I2.TrackingProtectionViewModel) self).singleThread = plusManager;
        return;
    }

    /** c(LI2/b0;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.TrackingProtectionViewModel) arg1).filteringManager;
        return arg1;
    }

    /** d(LI2/b0;Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.TrackingProtectionViewModel) arg1).h(arg2);
        return;
    }

    /** A(Z)V */
    public static void A(Object self, int stealthModeEnabled) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.TrackingProtectionViewModel) self).configurationHolder;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.TrackingProtectionViewModel$a.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.TrackingProtectionViewModel$a) o0).u();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.I2.TrackingProtectionViewModel$v.$allocate();
                    ((api.I2.TrackingProtectionViewModel$v) o1).$init(self, stealthModeEnabled);
                    ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
                    return;
            }
        }
    }

    /** B(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void B(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        o0 = "stealthModeLevel";
        api.kotlin.jvm.internal.Intrinsics.g(stealthModeLevel, o0);
        o0 = api.I2.TrackingProtectionViewModel$w.$allocate();
        ((api.I2.TrackingProtectionViewModel$w) o0).$init(self, stealthModeLevel);
        ((api.I2.TrackingProtectionViewModel) self).e(stealthModeLevel, o0);
        return;
    }

    /** C(I)V */
    public static void C(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$x.$allocate();
        ((api.I2.TrackingProtectionViewModel$x) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** D(Lp1/d;Z)V */
    public static void D(Object self, Object filterWithMeta, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$y.$allocate();
        ((api.I2.TrackingProtectionViewModel$y) o1).$init(self, filterWithMeta, state);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** e(Lcom/adguard/android/management/filtering/StealthModeLevel;Lt7/a;)V */
    public static void e(Object self, Object stealthModeLevel, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.TrackingProtectionViewModel) self).singleThread;
        o1 = api.I2.TrackingProtectionViewModel$b.$allocate();
        ((api.I2.TrackingProtectionViewModel$b) o1).$init(arg2, self, stealthModeLevel);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** f()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.TrackingProtectionViewModel) self).configurationLiveData;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.TrackingProtectionViewModel) self).singleThread;
        o1 = api.I2.TrackingProtectionViewModel$c.$allocate();
        ((api.I2.TrackingProtectionViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void h(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o8 = null, o21 = null, o23 = null, o25 = null, o28 = null, o29 = null, o30 = null, o31 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i22 = 0, i24 = 0, i26 = 0, i27 = 0, i31 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).plusManager;
                    o2 = api.K0.PlusManager$a$a.a;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o1 = api.K0.PlusManager$b.a(o1, o2, o4, i3, o4);
                    i6 = api.M0.PlusStateExtensions.a(o1);
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i7 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getStealthModeEnabled();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i27 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getProtectFromDpi();
                    if (stealthModeLevel != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getStealthModeLevel();
                    o8 = o1;
                    block = 3; continue;
                case 2:
                    o8 = stealthModeLevel;
                case 3:
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i9 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getHideSearchQuery();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i10 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getSendDoNotTrackSignals();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i11 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getSelfDestructingThirdPartyCookie();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i12 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getThirdPartyCookieValue();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i13 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getSelfDestructingFirstPartyCookie();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i14 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getFirstPartyCookieValue();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i15 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getDisableCacheForThirdPartyRequests();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i16 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getDisableThirdPartyRequestsAuthorization();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i17 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getBlockWebRtc();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i18 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getBlockPushApi();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i19 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getBlockLocation();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i20 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getHideRefererFromThirdParties();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    o21 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getCustomReferer();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i22 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getHideUserAgent();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    o23 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getCustomUserAgent();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i24 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getHideIpAddress();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    o25 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getCustomIpAddress();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i26 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getRemoveXClientDataHeader();
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i2 = 3;
                    o28 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).L3(i2);
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    i3 = 17;
                    o29 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).L3(i3);
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).filteringManager;
                    o5 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).X5(o5);
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o4;
                case 6:
                    if (o1 == null) { block = 16; continue; }
                case 7:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 16; continue; }
                case 9:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o30 = o5;
                    o30 = bridge.Runtime.cast(o30, api.p1.FilterWithMeta.class);
                    o31 = ((api.p1.FilterWithMeta) o30).c();
                    i31 = ((api.p1.FilterMeta) o31).a();
                    if (i31 == 0) { block = 15; continue; }
                case 10:
                    i3 = ((api.p1.FilterWithMeta) o30).b();
                    if (i3 == i2) { block = 14; continue; }
                case 11:
                    i3 = ((api.p1.FilterWithMeta) o30).b();
                    i2 = 17;
                    if (i3 == i2) { block = 13; continue; }
                case 12:
                    ((api.java.util.Collection) o4).add(o5);
                case 13:
                    i3 = i2;
                    i2 = 3;
                    block = 8; continue;
                case 14:
                    i2 = 17;
                    block = 13; continue;
                case 15:
                    i2 = i3;
                    block = 13; continue;
                case 16:
                    o1 = api.x3.CollectionExtensions.b(o4);
                    o30 = o1;
                    o30 = bridge.Runtime.cast(o30, api.java.util.List.class);
                    o31 = api.X4.ViewColorStrategyExtensions.j(i7);
                    o1 = api.I2.TrackingProtectionViewModel$a.$allocate();
                    o5 = o1;
                    ((api.I2.TrackingProtectionViewModel$a) o5).$init(i6, i7, o8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, o21, i22, o23, i24, o25, i26, i27, o28, o29, o30, o31);
                    o2 = ((api.I2.TrackingProtectionViewModel) o0).configurationHolder;
                    ((api.C5.OptionalHolder) o2).e(o1);
                    o1 = ((api.I2.TrackingProtectionViewModel) o0).configurationLiveData;
                    o2 = ((api.I2.TrackingProtectionViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$d.$allocate();
        ((api.I2.TrackingProtectionViewModel$d) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$e.$allocate();
        ((api.I2.TrackingProtectionViewModel$e) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$f.$allocate();
        ((api.I2.TrackingProtectionViewModel$f) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$g.$allocate();
        ((api.I2.TrackingProtectionViewModel$g) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$h.$allocate();
        ((api.I2.TrackingProtectionViewModel$h) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$i.$allocate();
        ((api.I2.TrackingProtectionViewModel$i) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$j.$allocate();
        ((api.I2.TrackingProtectionViewModel$j) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** p(Z)V */
    public static void p(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$k.$allocate();
        ((api.I2.TrackingProtectionViewModel$k) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** q(I)V */
    public static void q(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$l.$allocate();
        ((api.I2.TrackingProtectionViewModel$l) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** r(Z)V */
    public static void r(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$m.$allocate();
        ((api.I2.TrackingProtectionViewModel$m) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** s(Z)V */
    public static void s(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$n.$allocate();
        ((api.I2.TrackingProtectionViewModel$n) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** t(Z)V */
    public static void t(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$o.$allocate();
        ((api.I2.TrackingProtectionViewModel$o) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** u(Z)V */
    public static void u(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$p.$allocate();
        ((api.I2.TrackingProtectionViewModel$p) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** v(Z)V */
    public static void v(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$q.$allocate();
        ((api.I2.TrackingProtectionViewModel$q) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** w(Z)V */
    public static void w(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$r.$allocate();
        ((api.I2.TrackingProtectionViewModel$r) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** x(Z)V */
    public static void x(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$s.$allocate();
        ((api.I2.TrackingProtectionViewModel$s) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$t.$allocate();
        ((api.I2.TrackingProtectionViewModel$t) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }

    /** z(Z)V */
    public static void z(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
        o1 = api.I2.TrackingProtectionViewModel$u.$allocate();
        ((api.I2.TrackingProtectionViewModel$u) o1).$init(self, value);
        ((api.I2.TrackingProtectionViewModel) self).e(o0, o1);
        return;
    }
}
