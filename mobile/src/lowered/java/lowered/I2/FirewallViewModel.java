package lowered.I2;

/** FirewallViewModel.kt (I2.F) */
public final class FirewallViewModel {
    /** LI2/F$a; */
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
        o0 = api.I2.FirewallViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.FirewallViewModel$a) o0).$init(o1);
        api.I2.FirewallViewModel.h = o0;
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
        ((api.I2.FirewallViewModel) self).firewallManager = firewallManager;
        ((api.I2.FirewallViewModel) self).processManager = processManager;
        ((api.I2.FirewallViewModel) self).links = links;
        firewallManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) firewallManager).$init();
        ((api.I2.FirewallViewModel) self).liveData = firewallManager;
        firewallManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        processManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) firewallManager).$init(processManager, iA3, processManager);
        ((api.I2.FirewallViewModel) self).configurationHolder = firewallManager;
        firewallManager = "firewall_view_model";
        firewallManager = ((api.m3.Threading) threading).b(firewallManager);
        ((api.I2.FirewallViewModel) self).singleThread = firewallManager;
        return;
    }

    /** c(LI2/F;)LH/x; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.FirewallViewModel) arg1).firewallManager;
        return arg1;
    }

    /** d(LI2/F;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.FirewallViewModel) arg1).h();
        return;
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

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o27 = null, o28 = null, o29 = null, o30 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0, i24 = 0, i25 = 0, i26 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.FirewallViewModel) o0).processManager;
                    i3 = ((api.Q0.ProcessManager) o1).b();
                    o1 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i1 = ((api.H.FirewallManager) o1).G2();
                    o2 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o2).O1();
                    o2 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i6 = ((api.H.FirewallManager) o2).Y2();
                    o2 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).R5();
                    o4 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i4 = ((api.H.FirewallManager) o4).z4();
                    o7 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i7 = ((api.H.FirewallManager) o7).lb();
                    o8 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i8 = ((api.H.FirewallManager) o8).D9();
                    o9 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i9 = ((api.H.FirewallManager) o9).u5();
                    o10 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    i10 = ((api.H.FirewallManager) o10).D2();
                    o11 = ((api.I2.FirewallViewModel) o0).liveData;
                    o11 = ((api.androidx.lifecycle.LiveData) o11).getValue();
                    o11 = bridge.Runtime.cast(o11, api.C5.OptionalHolder.class);
                    if (o11 == null) { block = 5; continue; }
                case 1:
                    o11 = ((api.C5.OptionalHolder) o11).a();
                    o11 = bridge.Runtime.cast(o11, api.I2.FirewallViewModel$b.class);
                    if (o11 == null) { block = 5; continue; }
                case 2:
                    i11 = ((api.I2.FirewallViewModel$b) o11).getUsageStatsAccess();
                    if (i11 != 0) { block = 5; continue; }
                case 3:
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o11 = api.z.EventName.FirewallActivated;
                    o12 = api.z.EventRefererPage.FirewallScreen;
                    ((api.M5.TelemetryViewModel) o0).a(o11, o12);
                case 5:
                    o15 = ((api.I2.FirewallViewModel) o0).configurationHolder;
                    i12 = 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i13 = i12;
                    block = 9; continue;
                case 8:
                    i13 = 0;
                    o13 = null;
                case 9:
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    i14 = i12;
                    block = 13; continue;
                case 12:
                    i14 = 0;
                    o14 = null;
                case 13:
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    i16 = i12;
                    block = 17; continue;
                case 16:
                    i16 = 0;
                    o16 = null;
                case 17:
                    if (i7 == 0) { block = 20; continue; }
                case 18:
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    i17 = i12;
                    block = 21; continue;
                case 20:
                    i17 = 0;
                    o17 = null;
                case 21:
                    if (i8 == 0) { block = 24; continue; }
                case 22:
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    i24 = i12;
                    block = 25; continue;
                case 24:
                    i24 = 0;
                    o24 = null;
                case 25:
                    if (i9 == 0) { block = 28; continue; }
                case 26:
                    if (i3 == 0) { block = 28; continue; }
                case 27:
                    i25 = i12;
                    block = 29; continue;
                case 28:
                    i25 = 0;
                    o25 = null;
                case 29:
                    o11 = ((api.I2.FirewallViewModel) o0).firewallManager;
                    o11 = ((api.H.FirewallManager) o11).z8();
                    i11 = ((api.java.util.Map) o11).isEmpty();
                    i26 = i11 ^ 1;
                    o11 = ((api.I2.FirewallViewModel) o0).links;
                    o12 = "firewall_view_model";
                    o27 = ((api.D1.Links) o11).m(o12);
                    if (i3 == 0) { block = 33; continue; }
                case 30:
                    if (i1 == 0) { block = 33; continue; }
                case 31:
                    if (i5 == 0) { block = 33; continue; }
                case 32:
                    i11 = 1;
                    block = 34; continue;
                case 33:
                    i11 = 0;
                    o11 = null;
                case 34:
                    o28 = api.X4.ViewColorStrategyExtensions.j(i11);
                    if (i3 == 0) { block = 38; continue; }
                case 35:
                    if (i1 == 0) { block = 38; continue; }
                case 36:
                    if (i6 == 0) { block = 38; continue; }
                case 37:
                    i11 = 1;
                    block = 39; continue;
                case 38:
                    i11 = 0;
                    o11 = null;
                case 39:
                    o29 = api.X4.ViewColorStrategyExtensions.j(i11);
                    if (i3 == 0) { block = 42; continue; }
                case 40:
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    i11 = 1;
                    block = 43; continue;
                case 42:
                    i11 = 0;
                    o11 = null;
                case 43:
                    o30 = api.X4.ViewColorStrategyExtensions.j(i11);
                    if (i3 == 0) { block = 47; continue; }
                case 44:
                    if (i1 == 0) { block = 47; continue; }
                case 45:
                    if (i10 == 0) { block = 47; continue; }
                case 46:
                    i11 = 1;
                    block = 48; continue;
                case 47:
                    i11 = 0;
                    o11 = null;
                case 48:
                    o18 = api.X4.ViewColorStrategyExtensions.j(i11);
                    o19 = ((api.I2.FirewallViewModel) o0).e(i3, i1, i5, i2);
                    o21 = ((api.I2.FirewallViewModel) o0).e(i3, i1, i5, i4);
                    o20 = ((api.I2.FirewallViewModel) o0).e(i3, i1, i5, i7);
                    o22 = ((api.I2.FirewallViewModel) o0).e(i3, i1, i5, i8);
                    o23 = ((api.I2.FirewallViewModel) o0).e(i3, i1, i5, i9);
                    o1 = api.I2.FirewallViewModel$b.$allocate();
                    o2 = o1;
                    i4 = i13;
                    i7 = i10;
                    i8 = i14;
                    i9 = i16;
                    i10 = i17;
                    i11 = i24;
                    i12 = i25;
                    i13 = i26;
                    o14 = o27;
                    o0 = o15;
                    o15 = o28;
                    o16 = o29;
                    o17 = o30;
                    ((api.I2.FirewallViewModel$b) o2).$init(i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    o0 = self;
                    o1 = ((api.I2.FirewallViewModel) o0).liveData;
                    o2 = ((api.I2.FirewallViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** f()Landroidx/lifecycle/MutableLiveData; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FirewallViewModel) self).liveData;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallViewModel) self).singleThread;
        o1 = api.I2.FirewallViewModel$c.$allocate();
        ((api.I2.FirewallViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallViewModel) self).singleThread;
        o1 = api.I2.FirewallViewModel$d.$allocate();
        ((api.I2.FirewallViewModel$d) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallViewModel) self).singleThread;
        o1 = api.I2.FirewallViewModel$e.$allocate();
        ((api.I2.FirewallViewModel$e) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallViewModel) self).singleThread;
        o1 = api.I2.FirewallViewModel$f.$allocate();
        ((api.I2.FirewallViewModel$f) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallViewModel) self).singleThread;
        o1 = api.I2.FirewallViewModel$g.$allocate();
        ((api.I2.FirewallViewModel$g) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
