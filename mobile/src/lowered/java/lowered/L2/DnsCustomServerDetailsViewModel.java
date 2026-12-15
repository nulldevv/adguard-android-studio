package lowered.L2;

/** DnsCustomServerDetailsViewModel.kt (L2.b) */
public final class DnsCustomServerDetailsViewModel {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object privateDnsConflictManager, Object protectionSettingsManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.L2.DnsCustomServerDetailsViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.L2.DnsCustomServerDetailsViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.L2.DnsCustomServerDetailsViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.L2.DnsCustomServerDetailsViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.L2.DnsCustomServerDetailsViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        privateDnsConflictManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(privateDnsConflictManager, iA3, privateDnsConflictManager);
        ((api.L2.DnsCustomServerDetailsViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-custom-server-details-vm";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.L2.DnsCustomServerDetailsViewModel) self).singleThread = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.L2.DnsCustomServerDetailsViewModel) self).subscriptions = dnsFilteringManager;
        o5 = api.L2.DnsCustomServerDetailsViewModel$a.$allocate();
        ((api.L2.DnsCustomServerDetailsViewModel$a) o5).$init(self);
        privateDnsConflictManager = api.w3.PrivateDnsConflict$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(privateDnsConflictManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        privateDnsConflictManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) dnsFilteringManager).add(privateDnsConflictManager);
        return;
    }

    /** a(LL2/b;)LC5/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsCustomServerDetailsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** b(LL2/b;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsCustomServerDetailsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c(LL2/b;Lw3/e;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsCustomServerDetailsViewModel) arg1).f(arg2);
        return;
    }

    /** f(Lw3/e;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsCustomServerDetailsViewModel$d.$allocate();
        ((api.L2.DnsCustomServerDetailsViewModel$d) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(LL2/b;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lw3/c;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = o0;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = o0;
                case 8:
                    ((api.L2.DnsCustomServerDetailsViewModel) arg1).h(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** d(LI3/b;)V */
    public static void d(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.Intrinsics.g(server, o0);
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsCustomServerDetailsViewModel$c.$allocate();
        ((api.L2.DnsCustomServerDetailsViewModel$c) o1).$init(self, server);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** e()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** g(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V */
    public static void g(Object self, Object serverId, Object serverName, Object serverUpstream) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsCustomServerDetailsViewModel$e.$allocate();
        ((api.L2.DnsCustomServerDetailsViewModel$e) o1).$init(self, serverId, serverName, serverUpstream);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lw3/c;)V */
    public static void h(Object self, Object serverId, Object serverName, Object serverUpstream, Object privateDnsConflict) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).protectionSettingsManager;
                    o0 = ((api.Y0.ProtectionSettingsManager) o0).w3();
                    o1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i9 = i3;
                    block = 3; continue;
                case 2:
                    i9 = i2;
                case 3:
                    o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).dnsFilteringManager;
                    i8 = ((api.y.DnsFilteringManager) o0).d2();
                    i0 = 0;
                    o0 = null;
                    if (privateDnsConflict != null) { block = 5; continue; }
                case 4:
                    privateDnsConflict = ((api.L2.DnsCustomServerDetailsViewModel) self).privateDnsConflictManager;
                    privateDnsConflict = api.w3.PrivateDnsConflictManager$a.a(privateDnsConflict, i2, i3, o0);
                case 5:
                    i1 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    i10 = i2;
                    block = 9; continue;
                case 7:
                    iA4 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA4 == 0) { block = 17; continue; }
                case 8:
                    i10 = i3;
                case 9:
                    if (serverId == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.java.lang.Number) serverId).intValue();
                    privateDnsConflict = ((api.L2.DnsCustomServerDetailsViewModel) self).dnsFilteringManager;
                    serverId = ((api.y.DnsFilteringManager) privateDnsConflict).R3(iA1);
                    if (serverId == null) { block = 12; continue; }
                case 11:
                    serverName = api.L2.DnsCustomServerDetailsViewModel$b$b.$allocate();
                    ((api.L2.DnsCustomServerDetailsViewModel$b$b) serverName).$init(serverId, i8, i9, i10);
                    block = 16; continue;
                case 12:
                    if (serverUpstream == null) { block = 14; continue; }
                case 13:
                    serverId = api.f7.q.e(serverUpstream);
                    o7 = serverId;
                    block = 15; continue;
                case 14:
                    o7 = o0;
                case 15:
                    serverId = api.L2.DnsCustomServerDetailsViewModel$b$a.$allocate();
                    i5 = 0;
                    o5 = null;
                    o4 = serverId;
                    o6 = serverName;
                    ((api.L2.DnsCustomServerDetailsViewModel$b$a) o4).$init(i5, o6, o7, i8, i9, i10);
                    serverName = serverId;
                case 16:
                    serverId = ((api.L2.DnsCustomServerDetailsViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) serverId).e(serverName);
                    serverId = ((api.L2.DnsCustomServerDetailsViewModel) self).configurationLiveData;
                    serverName = ((api.L2.DnsCustomServerDetailsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) serverId).postValue(serverName);
                    return;
                case 17:
                    serverId = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) serverId).$init();
                    throw (Throwable) serverId;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsCustomServerDetailsViewModel$f.$allocate();
        ((api.L2.DnsCustomServerDetailsViewModel$f) o1).$init(self, id);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) oA1).c();
        return;
    }

    /** k(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V */
    public static void k(Object self, Object serverId, Object serverName, Object serverUpstream) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsCustomServerDetailsViewModel$g.$allocate();
        ((api.L2.DnsCustomServerDetailsViewModel$g) o1).$init(self, serverId, serverName, serverUpstream);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.L2.DnsCustomServerDetailsViewModel) self).bus;
        o1 = ((api.L2.DnsCustomServerDetailsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
