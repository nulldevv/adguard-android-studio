package lowered.I2;

/** FirewallGlobalRuleViewModel.kt (I2.C) */
public final class FirewallGlobalRuleViewModel {
    /** LI2/C$a; */
    public static Object h;
    /** LH/x; */
    public Object firewallManager;
    /** LQ0/a; */
    public Object processManager;
    /** LD1/h; */
    public Object links;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object liveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.FirewallGlobalRuleViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.FirewallGlobalRuleViewModel$a) o0).$init(o1);
        api.I2.FirewallGlobalRuleViewModel.h = o0;
        return;
    }

    /** <init>(LH/x;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object firewallManager, Object processManager, Object links, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(processManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.FirewallGlobalRuleViewModel) self).firewallManager = firewallManager;
        ((api.I2.FirewallGlobalRuleViewModel) self).processManager = processManager;
        ((api.I2.FirewallGlobalRuleViewModel) self).links = links;
        firewallManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) firewallManager).$init();
        ((api.I2.FirewallGlobalRuleViewModel) self).liveData = firewallManager;
        firewallManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        processManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) firewallManager).$init(processManager, iA3, processManager);
        ((api.I2.FirewallGlobalRuleViewModel) self).configurationHolder = firewallManager;
        firewallManager = "global_firewall_rules_view_model";
        firewallManager = ((api.m3.Threading) threading).b(firewallManager);
        ((api.I2.FirewallGlobalRuleViewModel) self).singleThread = firewallManager;
        return;
    }

    /** c(LI2/C;)LH/x; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.FirewallGlobalRuleViewModel) arg1).firewallManager;
        return arg1;
    }

    /** d(LI2/C;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.FirewallGlobalRuleViewModel) arg1).h();
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).processManager;
                    i3 = ((api.Q0.ProcessManager) o1).b();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i11 = ((api.H.FirewallManager) o1).G2();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o1).O1();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i6 = ((api.H.FirewallManager) o1).R5();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i7 = ((api.H.FirewallManager) o1).z4();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i8 = ((api.H.FirewallManager) o1).lb();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i9 = ((api.H.FirewallManager) o1).D9();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).firewallManager;
                    i10 = ((api.H.FirewallManager) o1).u5();
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).liveData;
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.C5.OptionalHolder.class);
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.C5.OptionalHolder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.FirewallGlobalRuleViewModel$b.class);
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    i1 = ((api.I2.FirewallGlobalRuleViewModel$b) o1).n();
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.z.EventName.FirewallActivated;
                    o2 = api.z.EventRefererPage.GlobalFirewallRulesScreen;
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                case 5:
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).configurationHolder;
                    i2 = 0;
                    o2 = null;
                    i4 = 1;
                    if (i11 == 0) { block = 8; continue; }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i12 = i4;
                    block = 9; continue;
                case 8:
                    i12 = i2;
                case 9:
                    o13 = ((api.I2.FirewallGlobalRuleViewModel) o0).links;
                    o14 = "global_firewall_rules_view_model";
                    o19 = ((api.D1.Links) o13).m(o14);
                    if (i3 == 0) { block = 13; continue; }
                case 10:
                    if (i11 == 0) { block = 13; continue; }
                case 11:
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    i2 = i4;
                case 13:
                    o13 = api.X4.ViewColorStrategyExtensions.j(i2);
                    o14 = ((api.I2.FirewallGlobalRuleViewModel) o0).e(i3, i11, i5, i6);
                    o16 = ((api.I2.FirewallGlobalRuleViewModel) o0).e(i3, i11, i5, i7);
                    o15 = ((api.I2.FirewallGlobalRuleViewModel) o0).e(i3, i11, i5, i8);
                    o17 = ((api.I2.FirewallGlobalRuleViewModel) o0).e(i3, i11, i5, i9);
                    o18 = ((api.I2.FirewallGlobalRuleViewModel) o0).e(i3, i11, i5, i10);
                    o4 = api.I2.FirewallGlobalRuleViewModel$b.$allocate();
                    o2 = o4;
                    o0 = o4;
                    i4 = i12;
                    o12 = o19;
                    ((api.I2.FirewallGlobalRuleViewModel$b) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11, o12, o13, o14, o15, o16, o17, o18);
                    ((api.C5.OptionalHolder) o1).e(o0);
                    o0 = self;
                    o1 = ((api.I2.FirewallGlobalRuleViewModel) o0).liveData;
                    o2 = ((api.I2.FirewallGlobalRuleViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** e(ZZZZ)Li2/j; */
    public static Object e(Object self, int usageAccessProvided, int firewallEnabled, int globalEnabled, int functionEnabled) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (usageAccessProvided == 0) { block = 5; continue; }
                case 1:
                    if (firewallEnabled == 0) { block = 5; continue; }
                case 2:
                    if (globalEnabled == 0) { block = 5; continue; }
                case 3:
                    if (functionEnabled == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.i2.FirewallIconsState.On;
                    block = 21; continue;
                case 5:
                    if (usageAccessProvided == 0) { block = 10; continue; }
                case 6:
                    if (firewallEnabled == 0) { block = 10; continue; }
                case 7:
                    if (globalEnabled == 0) { block = 10; continue; }
                case 8:
                    if (functionEnabled != 0) { block = 10; continue; }
                case 9:
                    oA1 = api.i2.FirewallIconsState.Off;
                    block = 21; continue;
                case 10:
                    if (usageAccessProvided == 0) { block = 13; continue; }
                case 11:
                    if (firewallEnabled == 0) { block = 13; continue; }
                case 12:
                    if (globalEnabled != 0) { block = 15; continue; }
                case 13:
                    if (functionEnabled == 0) { block = 15; continue; }
                case 14:
                    oA1 = api.i2.FirewallIconsState.OnNeutral;
                    block = 21; continue;
                case 15:
                    if (usageAccessProvided == 0) { block = 18; continue; }
                case 16:
                    if (firewallEnabled == 0) { block = 18; continue; }
                case 17:
                    if (globalEnabled != 0) { block = 20; continue; }
                case 18:
                    if (functionEnabled != 0) { block = 20; continue; }
                case 19:
                    oA1 = api.i2.FirewallIconsState.OffNeutral;
                    block = 21; continue;
                case 20:
                    oA1 = api.i2.FirewallIconsState.On;
                case 21:
                    return oA1;
            }
        }
    }

    /** f()Landroidx/lifecycle/MutableLiveData; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).liveData;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$c.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int allowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$d.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$d) o1).$init(self, allowed);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int allowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$e.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$e) o1).$init(self, allowed);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$f.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$f) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$g.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$g) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(Z)V */
    public static void m(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$h.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$h) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Z)V */
    public static void n(Object self, int allowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$i.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$i) o1).$init(self, allowed);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int allowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallGlobalRuleViewModel) self).singleThread;
        o1 = api.I2.FirewallGlobalRuleViewModel$j.$allocate();
        ((api.I2.FirewallGlobalRuleViewModel$j) o1).$init(self, allowed);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
