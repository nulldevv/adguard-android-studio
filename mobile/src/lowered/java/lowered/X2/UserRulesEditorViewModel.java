package lowered.X2;

/** UserRulesEditorViewModel.kt (X2.b) */
public final class UserRulesEditorViewModel {
    /** LD1/h; */
    public Object links;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LX2/a; */
    public Object userRulesType;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(LD1/h;Lcom/adguard/android/management/filtering/a;Ly/c;LI0/d;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object filteringManager, Object dnsFilteringManager, Object outboundProxyManager, Object privateDnsConflictManager, Object protectionSettingsManager, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.X2.UserRulesEditorViewModel) self).links = links;
        ((api.X2.UserRulesEditorViewModel) self).filteringManager = filteringManager;
        ((api.X2.UserRulesEditorViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.X2.UserRulesEditorViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.X2.UserRulesEditorViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.X2.UserRulesEditorViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.X2.UserRulesEditorViewModel) self).bus = bus;
        links = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) links).$init();
        ((api.X2.UserRulesEditorViewModel) self).configurationLiveData = links;
        links = "user-rules-editor-view-model";
        links = ((api.m3.Threading) threading).b(links);
        ((api.X2.UserRulesEditorViewModel) self).singleThread = links;
        links = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) links).$init();
        ((api.X2.UserRulesEditorViewModel) self).subscriptions = links;
        threading = api.X2.UserRulesEditorViewModel$a.$allocate();
        ((api.X2.UserRulesEditorViewModel$a) threading).$init(self);
        filteringManager = api.w3.PrivateDnsConflict$e.class;
        dnsFilteringManager = api.kotlin.jvm.internal.Reflection.b(filteringManager);
        iA4 = 0;
        outboundProxyManager = null;
        iA5 = 0;
        privateDnsConflictManager = null;
        iA6 = 1;
        filteringManager = bus;
        bus = threading;
        filteringManager = ((api.m3.Bus$e) filteringManager).b(dnsFilteringManager, iA4, iA5, iA6, bus);
        ((api.java.util.ArrayList) links).add(filteringManager);
        return;
    }

    /** a(LX2/b;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesEditorViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** b(LX2/b;)Lcom/adguard/android/management/filtering/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesEditorViewModel) arg1).filteringManager;
        return arg1;
    }

    /** c(LX2/b;)LX2/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesEditorViewModel) arg1).userRulesType;
        return arg1;
    }

    /** d(LX2/b;Ljava/lang/String;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.X2.UserRulesEditorViewModel) arg1).h(arg2);
        return iA0;
    }

    /** e(LX2/b;Lw3/e;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.X2.UserRulesEditorViewModel) arg1).i(arg2);
        return;
    }

    /** f(LX2/b;LX2/a;Lw3/c;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.X2.UserRulesEditorViewModel) arg1).k(arg2, arg3);
        return;
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object rule) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "!";
        i3 = 0;
        o3 = null;
        iA1 = api.N8.o.K(rule, o2, i3, i0, o1);
        return iA1;
    }

    /** i(Lw3/e;)V */
    public static void i(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesEditorViewModel) self).singleThread;
        o1 = api.X2.UserRulesEditorViewModel$d.$allocate();
        ((api.X2.UserRulesEditorViewModel$d) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(LX2/b;LX2/a;Lw3/c;ILjava/lang/Object;)V */
    public static void l(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.X2.UserRulesEditorViewModel) arg1).k(arg2, arg3);
                    return;
            }
        }
    }

    /** g()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.UserRulesEditorViewModel) self).configurationLiveData;
        return o0;
    }

    /** j(LX2/a;)V */
    public static void j(Object self, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = ((api.X2.UserRulesEditorViewModel) self).singleThread;
        o1 = api.X2.UserRulesEditorViewModel$e.$allocate();
        ((api.X2.UserRulesEditorViewModel$e) o1).$init(self, type);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(LX2/a;Lw3/c;)V */
    public static void k(Object self, Object type, Object privateDnsConflict) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X2.UserRulesEditorViewModel) self).userRulesType = type;
                    o0 = api.X2.UserRulesEditorViewModel$c.a;
                    iA1 = ((api.java.lang.Enum) type).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 26; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 != i1) { block = 25; continue; }
                case 2:
                    type = ((api.X2.UserRulesEditorViewModel) self).outboundProxyManager;
                    type = ((api.I0.OutboundProxyManager) type).h5();
                    i1 = 0;
                    o1 = null;
                    if (type == null) { block = 7; continue; }
                case 3:
                    type = ((api.I0.OutboundProxy) type).getSettings();
                    if (type == null) { block = 7; continue; }
                case 4:
                    iA1 = ((api.I0.OutboundProxy$a) type).getFakeDnsEnabled();
                    if (iA1 != i0) { block = 7; continue; }
                case 5:
                    type = ((api.X2.UserRulesEditorViewModel) self).outboundProxyManager;
                    iA1 = ((api.I0.OutboundProxyManager) type).f0();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = i0;
                    block = 8; continue;
                case 7:
                    iA1 = i1;
                case 8:
                    o2 = ((api.X2.UserRulesEditorViewModel) self).protectionSettingsManager;
                    o2 = ((api.Y0.ProtectionSettingsManager) o2).w3();
                    o3 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o2 != o3) { block = 10; continue; }
                case 9:
                    i2 = i0;
                    block = 11; continue;
                case 10:
                    i2 = i1;
                case 11:
                    o3 = ((api.X2.UserRulesEditorViewModel) self).dnsFilteringManager;
                    i3 = ((api.y.DnsFilteringManager) o3).d2();
                    if (privateDnsConflict != null) { block = 13; continue; }
                case 12:
                    privateDnsConflict = ((api.X2.UserRulesEditorViewModel) self).privateDnsConflictManager;
                    i4 = 0;
                    o4 = null;
                    privateDnsConflict = api.w3.PrivateDnsConflictManager$a.a(privateDnsConflict, i1, i0, o4);
                case 13:
                    i4 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    iA2 = i1;
                    block = 17; continue;
                case 15:
                    iA2 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA2 == 0) { block = 24; continue; }
                case 16:
                    iA2 = i0;
                case 17:
                    o11 = api.X2.UserRulesEditorViewModel$b.$allocate();
                    i5 = api.e.l.B5;
                    i6 = api.e.l.A5;
                    o4 = ((api.X2.UserRulesEditorViewModel) self).links;
                    o7 = ((api.D1.Links) o4).T();
                    o4 = ((api.X2.UserRulesEditorViewModel) self).dnsFilteringManager;
                    o8 = ((api.y.DnsFilteringManager) o4).a();
                    o9 = api.X2.UserRulesEditorViewModel$g.$allocate();
                    ((api.X2.UserRulesEditorViewModel$g) o9).$init(self);
                    if (iA1 != 0) { block = 22; continue; }
                case 18:
                    if (i2 != 0) { block = 22; continue; }
                case 19:
                    if (iA2 != 0) { block = 22; continue; }
                case 20:
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i0 = i1;
                case 23:
                    o10 = api.X4.ViewColorStrategyExtensions.j(i0);
                    o4 = o11;
                    ((api.X2.UserRulesEditorViewModel$b) o4).$init(i5, i6, o7, o8, o9, o10);
                    block = 27; continue;
                case 24:
                    type = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) type).$init();
                    throw (Throwable) type;
                case 25:
                    type = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) type).$init();
                    throw (Throwable) type;
                case 26:
                    type = ((api.X2.UserRulesEditorViewModel) self).filteringManager;
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) type).getUserFiltersEnabled();
                    o11 = api.X2.UserRulesEditorViewModel$b.$allocate();
                    i1 = api.e.l.wF;
                    i2 = api.e.l.vF;
                    privateDnsConflict = ((api.X2.UserRulesEditorViewModel) self).links;
                    o3 = ((api.D1.Links) privateDnsConflict).c();
                    privateDnsConflict = ((api.X2.UserRulesEditorViewModel) self).filteringManager;
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager) privateDnsConflict).getAllUserRules();
                    o5 = api.X2.UserRulesEditorViewModel$f.$allocate();
                    ((api.X2.UserRulesEditorViewModel$f) o5).$init(self);
                    o6 = api.X4.ViewColorStrategyExtensions.j(iA1);
                    o0 = o11;
                    ((api.X2.UserRulesEditorViewModel$b) o0).$init(i1, i2, o3, o4, o5, o6);
                case 27:
                    type = ((api.X2.UserRulesEditorViewModel) self).configurationLiveData;
                    ((api.androidx.lifecycle.MutableLiveData) type).postValue(o11);
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.X2.UserRulesEditorViewModel) self).bus;
        o1 = ((api.X2.UserRulesEditorViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
