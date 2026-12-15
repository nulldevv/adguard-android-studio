package lowered.j;

/** ApplySettingsManager.kt (j.a) */
public final class ApplySettingsManager {
    /** Lj/a$a; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lx/a; */
    public Object distributionManager;
    /** LX3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j.ApplySettingsManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j.ApplySettingsManager$a) o0).$init(o1);
        api.j.ApplySettingsManager.f = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.j.ApplySettingsManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.j.ApplySettingsManager.g = o0;
        return;
    }

    /** <init>(Ly/c;Lcom/adguard/android/management/filtering/a;LK0/a;Lx/a;LX3/c;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object filteringManager, Object plusManager, Object distributionManager, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j.ApplySettingsManager) self).dnsFilteringManager = dnsFilteringManager;
        ((api.j.ApplySettingsManager) self).filteringManager = filteringManager;
        ((api.j.ApplySettingsManager) self).plusManager = plusManager;
        ((api.j.ApplySettingsManager) self).distributionManager = distributionManager;
        ((api.j.ApplySettingsManager) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(Lj/b;)V */
    public static void a(Object self, Object dataToApply) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataToApply";
                    api.kotlin.jvm.internal.Intrinsics.g(dataToApply, o0);
                    o0 = ((api.j.DataToApply) dataToApply).a();
                    o0 = ((api.x.DistributionSettings) o0).c();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.j.DataToApply) dataToApply).c();
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.D.FilteringSettings) o0).n(o1);
                case 2:
                    o0 = ((api.j.ApplySettingsManager) self).dnsFilteringManager;
                    o1 = ((api.j.DataToApply) dataToApply).b();
                    ((api.y.DnsFilteringManager) o0).J9(o1);
                    o0 = ((api.j.ApplySettingsManager) self).filteringManager;
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).j6(o1);
                    o0 = ((api.j.ApplySettingsManager) self).plusManager;
                    o1 = ((api.j.DataToApply) dataToApply).d();
                    ((api.K0.PlusManager) o0).z6(o1);
                    o0 = ((api.j.ApplySettingsManager) self).distributionManager;
                    dataToApply = ((api.j.DataToApply) dataToApply).a();
                    ((api.x.DistributionManager) o0).h(dataToApply);
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)Lj/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "json";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.j.ApplySettingsManager) self).c(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.j.ApplySettingsManager.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to convert json ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " to RawData";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(arg1);
                    return o1;
                case 2:
                    arg1 = api.j.DataToApply.$allocate();
                    ((api.j.DataToApply) arg1).$init();
                    ((api.j.ApplySettingsManager) self).h(arg1, o0);
                    ((api.j.ApplySettingsManager) self).j(arg1, o0);
                    ((api.j.ApplySettingsManager) self).i(arg1, o0);
                    ((api.j.ApplySettingsManager) self).e(arg1, o0);
                    o0 = ((api.j.ApplySettingsManager) self).distributionManager;
                    i0 = ((api.x.DistributionManager) o0).a();
                    o2 = ((api.j.DataToApply) arg1).a();
                    o2 = ((api.x.DistributionSettings) o2).c();
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.j.DataToApply) arg1).c();
                    ((api.D.FilteringSettings) o0).n(o1);
                case 5:
                    i0 = ((api.j.ApplySettingsManager) self).q(arg1);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = o1;
                case 8:
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.j.ApplySettingsManager.g;
                    o0 = "There are no settings to be applied";
                    ((api.C3.Logger) arg1).info(o0);
                    block = 11; continue;
                case 10:
                    o1 = arg1;
                case 11:
                    return o1;
            }
        }
    }

    /** c(Ljava/lang/String;)Lk/b; */
    public static Object c(Object self, Object json) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.ApplySettingsManager) self).jsonSerializer;
                    o1 = api.k.RawData$a.i;
                    json = ((api.X3.JsonSerializer) o0).b(json, o1);
                    i0 = (json instanceof api.k.b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    json = bridge.Runtime.cast(json, api.k.b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    json = null;
                case 3:
                    return json;
            }
        }
    }

    /** d(LD/g;Lk/b;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).getCustomFilters();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l.CustomFilterMeta.class);
                    o4 = ((api.j.ApplySettingsManager) self).filteringManager;
                    o5 = ((api.l.CustomFilterMeta) o2).b();
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager) o4).g7(o5);
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.l.CustomFilterMeta) o2).a();
                    ((api.D.FilterInfo) o4).setTitle(o2);
                    o3 = o4;
                case 7:
                    if (o3 == null) { block = 4; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 4; continue;
                case 9:
                    o0 = api.x3.CollectionExtensions.b(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.k.b) arg2).getOverrideCustomFilters();
                    ((api.D.FilteringSettings) arg1).p(arg2);
                    o3 = o0;
                case 11:
                    ((api.D.FilteringSettings) arg1).o(o3);
                case 12:
                    return;
            }
        }
    }

    /** e(Lj/b;Lk/b;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.j.DataToApply) arg1).a();
        o1 = ((api.k.b) arg2).getDisableYoutubePlayer();
        ((api.x.DistributionSettings) o0).i(o1);
        o0 = ((api.j.DataToApply) arg1).a();
        o1 = ((api.k.b) arg2).getDisableIntegration();
        ((api.x.DistributionSettings) o0).f(o1);
        o0 = ((api.j.DataToApply) arg1).a();
        o1 = ((api.k.b) arg2).getDisableSecurityRelatedFeatures();
        ((api.x.DistributionSettings) o0).h(o1);
        o0 = ((api.j.DataToApply) arg1).a();
        o1 = ((api.k.b) arg2).getDisablePauseProtection();
        ((api.x.DistributionSettings) o0).g(o1);
        arg1 = ((api.j.DataToApply) arg1).a();
        arg2 = ((api.k.b) arg2).getSimplifiedUiMode();
        ((api.x.DistributionSettings) arg1).j(arg2);
        return;
    }

    /** f(Ly/f;Lk/b;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).getDnsFilters();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l.DnsFilterMeta.class);
                    o4 = ((api.j.ApplySettingsManager) self).dnsFilteringManager;
                    o5 = ((api.l.DnsFilterMeta) o2).b();
                    o4 = ((api.y.DnsFilteringManager) o4).ib(o5);
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.l.DnsFilterMeta) o2).a();
                    ((api.y.DnsFilterInfo) o4).setTitle(o2);
                    o3 = o4;
                case 7:
                    if (o3 == null) { block = 4; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 4; continue;
                case 9:
                    o0 = api.x3.CollectionExtensions.b(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    arg2 = ((api.k.b) arg2).getOverrideDnsFilters();
                    ((api.y.DnsSettings) arg1).h(arg2);
                    o3 = o0;
                case 11:
                    ((api.y.DnsSettings) arg1).f(o3);
                case 12:
                    return;
            }
        }
    }

    /** g(Ly/f;Ljava/lang/Integer;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.j.ApplySettingsManager) self).dnsFilteringManager;
                    o0 = ((api.y.DnsFilteringManager) o0).e4();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.I3.DnsProvider) o0).getServers();
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    i4 = ((api.java.lang.Integer) arg2).intValue();
                    if (i3 != i4) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    arg2 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) arg2).$init(o1);
                    ((api.y.DnsSettings) arg1).g(arg2);
                    return;
                case 11:
                    o0 = ((api.j.ApplySettingsManager) self).dnsFilteringManager;
                    o0 = ((api.y.DnsFilteringManager) o0).u3();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.DnsProvider.class);
                    o3 = ((api.I3.DnsProvider) o3).getServers();
                    api.f7.q.C(o2, o3);
                    block = 12; continue;
                case 14:
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    i4 = ((api.java.lang.Integer) arg2).intValue();
                    if (i3 != i4) { block = 15; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o2 = o1;
                case 19:
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o1 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o1).$init(o2);
                    block = 22; continue;
                case 21:
                    o0 = api.j.ApplySettingsManager.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to find server with id ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(arg2);
                case 22:
                    ((api.y.DnsSettings) arg1).g(o1);
                    return;
            }
        }
    }

    /** h(Lj/b;Lk/b;)V */
    public static void h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.j.DataToApply) arg1).b();
        ((api.j.ApplySettingsManager) self).n(o0, arg2);
        o0 = ((api.j.DataToApply) arg1).b();
        ((api.j.ApplySettingsManager) self).f(o0, arg2);
        arg1 = ((api.j.DataToApply) arg1).b();
        arg2 = ((api.k.b) arg2).getDnsServerId();
        ((api.j.ApplySettingsManager) self).g(arg1, arg2);
        return;
    }

    /** i(Lj/b;Lk/b;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.DataToApply) arg1).c();
                    o1 = ((api.k.b) arg2).getAllowListRules();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o1 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    ((api.D.FilteringSettings) o0).l(o1);
                    o0 = ((api.j.DataToApply) arg1).c();
                    o1 = ((api.k.b) arg2).getBrowsingSecurityEnabled();
                    ((api.D.FilteringSettings) o0).n(o1);
                    o0 = ((api.j.DataToApply) arg1).c();
                    o1 = ((api.k.b) arg2).getDisabledApps();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                case 6:
                    ((api.D.FilteringSettings) o0).m(o2);
                    o0 = ((api.j.DataToApply) arg1).c();
                    o1 = ((api.k.b) arg2).getStealthModeLevel();
                    ((api.j.ApplySettingsManager) self).l(o0, o1);
                    o0 = ((api.j.DataToApply) arg1).c();
                    ((api.j.ApplySettingsManager) self).k(o0, arg2);
                    o0 = ((api.j.DataToApply) arg1).c();
                    ((api.j.ApplySettingsManager) self).d(o0, arg2);
                    arg1 = ((api.j.DataToApply) arg1).c();
                    ((api.j.ApplySettingsManager) self).m(arg1, arg2);
                    return;
            }
        }
    }

    /** j(Lj/b;Lk/b;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.j.DataToApply) arg1).d();
                    arg2 = ((api.k.b) arg2).getLicense();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.x3.StringExtensions.e(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.K0.PlusSettings) arg1).b(arg2);
                    return;
            }
        }
    }

    /** k(LD/g;Lk/b;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).getPreSetFilters();
                    if (o0 == null) { block = 23; continue; }
                case 1:
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 23; continue;
                case 3:
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l.PreSetFilterMeta.class);
                    i3 = ((api.l.PreSetFilterMeta) o1).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i1 = ((api.l.PreSetFilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o1 = api.e7.Tuples$t.a(o3, o1);
                    o3 = ((api.e7.Tuples$n) o1).c();
                    o1 = ((api.e7.Tuples$n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 4; continue;
                case 6:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.com.adguard.android.model.filter.FilterGroup.getEntries();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.android.model.filter.FilterGroup.class);
                    o6 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o5 == o6) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 7; continue;
                case 10:
                    o1 = ((api.java.lang.Iterable) o3).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 22; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.filter.FilterGroup.class);
                    o4 = ((api.j.ApplySettingsManager) self).filteringManager;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o4).X5(o3);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 19; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i6 = ((api.p1.FilterWithMeta) o5).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o6 = ((api.java.util.Map) o2).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Boolean.class);
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    block = 17; continue;
                case 16:
                    i5 = 0;
                    o5 = null;
                case 17:
                    if (o5 == null) { block = 13; continue; }
                case 18:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 13; continue;
                case 19:
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 20:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 21:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).c();
                    o4 = ((api.e7.Tuples$n) o4).d();
                    ((api.java.util.Map) o0).put(o5, o4);
                    block = 20; continue;
                case 22:
                    ((api.D.FilteringSettings) arg1).s(o0);
                    arg2 = ((api.k.b) arg2).getOverridePreSetFilters();
                    ((api.D.FilteringSettings) arg1).q(arg2);
                case 23:
                    return;
            }
        }
    }

    /** l(LD/g;Ljava/lang/Integer;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg2 = api.java.lang.Boolean.TRUE;
                    ((api.D.FilteringSettings) arg1).t(arg2);
                    arg2 = api.C5.OptionalHolder.$allocate();
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.High;
                    ((api.C5.OptionalHolder) arg2).$init(o0);
                    ((api.D.FilteringSettings) arg1).u(arg2);
                    block = 18; continue;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = 1;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    arg2 = api.java.lang.Boolean.TRUE;
                    ((api.D.FilteringSettings) arg1).t(arg2);
                    arg2 = api.C5.OptionalHolder.$allocate();
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Ultimate;
                    ((api.C5.OptionalHolder) arg2).$init(o0);
                    ((api.D.FilteringSettings) arg1).u(arg2);
                    block = 18; continue;
                case 8:
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = 2;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    arg2 = api.java.lang.Boolean.TRUE;
                    ((api.D.FilteringSettings) arg1).t(arg2);
                    arg2 = api.C5.OptionalHolder.$allocate();
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
                    ((api.C5.OptionalHolder) arg2).$init(o0);
                    ((api.D.FilteringSettings) arg1).u(arg2);
                    block = 18; continue;
                case 12:
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i0 = ((api.java.lang.Integer) arg2).intValue();
                    i1 = -1;
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    arg2 = api.java.lang.Boolean.FALSE;
                    ((api.D.FilteringSettings) arg1).t(arg2);
                    arg2 = api.C5.OptionalHolder.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.C5.OptionalHolder) arg2).$init(o0);
                    ((api.D.FilteringSettings) arg1).u(arg2);
                    block = 18; continue;
                case 16:
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    arg2 = api.j.ApplySettingsManager.g;
                    arg1 = ((api.D.FilteringSettings) arg1).j();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown stealth mode level ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg2).info(arg1);
                case 18:
                    return;
            }
        }
    }

    /** m(LD/g;Lk/b;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).getUserRules();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.D.FilteringSettings) arg1).v(o0);
                    arg2 = ((api.k.b) arg2).getOverrideUserRules();
                    ((api.D.FilteringSettings) arg1).r(arg2);
                case 3:
                    return;
            }
        }
    }

    /** n(Ly/f;Lk/b;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k.b) arg2).getDnsUserRules();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.x3.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.y.DnsSettings) arg1).j(o0);
                    arg2 = ((api.k.b) arg2).getOverrideDnsUserRules();
                    ((api.y.DnsSettings) arg1).i(arg2);
                case 3:
                    return;
            }
        }
    }

    /** o(LD/g;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D.FilteringSettings) arg1).h();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 2:
                    o0 = ((api.D.FilteringSettings) arg1).d();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 4:
                    o0 = ((api.D.FilteringSettings) arg1).j();
                    if (o0 != null) { block = 13; continue; }
                case 5:
                    o0 = ((api.D.FilteringSettings) arg1).b();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 7:
                    o0 = ((api.D.FilteringSettings) arg1).a();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.D.FilteringSettings) arg1).c();
                    if (o0 != null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.D.FilteringSettings) arg1).k();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    iA1 = 1;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                case 14:
                    return iA1;
            }
        }
    }

    /** p(LK0/c;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K0.PlusSettings) arg1).a();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA1 = api.N8.o.y(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** q(Lj/b;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.DataToApply) arg1).b();
                    i0 = ((api.j.ApplySettingsManager) self).s(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.j.DataToApply) arg1).c();
                    i0 = ((api.j.ApplySettingsManager) self).o(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.j.DataToApply) arg1).d();
                    i0 = ((api.j.ApplySettingsManager) self).p(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.j.DataToApply) arg1).a();
                    iA1 = ((api.j.ApplySettingsManager) self).r(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** r(Lx/c;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x.DistributionSettings) arg1).d();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.x.DistributionSettings) arg1).a();
                    if (o0 != null) { block = 6; continue; }
                case 2:
                    o0 = ((api.x.DistributionSettings) arg1).c();
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.x.DistributionSettings) arg1).b();
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.x.DistributionSettings) arg1).e();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** s(Ly/f;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.DnsSettings) arg1).b();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.y.DnsSettings) arg1).a();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.y.DnsSettings) arg1).e();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }
}
