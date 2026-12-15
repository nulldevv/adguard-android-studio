package lowered.Z1;

/** StartupViewModel.kt (Z1.b) */
public final class StartupViewModel {
    /** LZ1/b$a; */
    public static Object o;
    /** LF2/n; */
    public static Object p;
    /** LB6/a; */
    public Object migrationManager;
    /** LB6/a; */
    public Object migrationOutcomeKeeper;
    /** Lm1/a; */
    public Object applicationSpawnAwaiter;
    /** LB6/a; */
    public Object settingsManager;
    /** LB6/a; */
    public Object plusManager;
    /** LB6/a; */
    public Object protectionSettingsManager;
    /** LB6/a; */
    public Object protectionStarter;
    public boolean androidTv;
    /** Lc4/h; */
    public Object stepLiveData;
    /** LZ1/a; */
    public volatile Object j;
    public volatile boolean k;
    /** Lp2/K; */
    public Object singleThread;
    public boolean migrationScreenShown;
    public boolean outcomeFromReceipt;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z1.StartupViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z1.StartupViewModel$a) o0).$init(o1);
        api.Z1.StartupViewModel.o = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.Z1.StartupViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.Z1.StartupViewModel.p = o0;
        return;
    }

    /** <init>(LB6/a;LB6/a;Lm1/a;LB6/a;LB6/a;LB6/a;LB6/a;ZLp2/M;)V */
    public static void initialize(Object self, Object migrationManager, Object migrationOutcomeKeeper, Object applicationSpawnAwaiter, Object settingsManager, Object plusManager, Object protectionSettingsManager, Object protectionStarter, int androidTv, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "migrationManager";
        api.kotlin.jvm.internal.Intrinsics.f(migrationManager, o0);
        o0 = "migrationOutcomeKeeper";
        api.kotlin.jvm.internal.Intrinsics.f(migrationOutcomeKeeper, o0);
        o0 = "applicationSpawnAwaiter";
        api.kotlin.jvm.internal.Intrinsics.f(applicationSpawnAwaiter, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(protectionSettingsManager, o0);
        o0 = "protectionStarter";
        api.kotlin.jvm.internal.Intrinsics.f(protectionStarter, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.Z1.StartupViewModel) self).migrationManager = migrationManager;
        ((api.Z1.StartupViewModel) self).migrationOutcomeKeeper = migrationOutcomeKeeper;
        ((api.Z1.StartupViewModel) self).applicationSpawnAwaiter = applicationSpawnAwaiter;
        ((api.Z1.StartupViewModel) self).settingsManager = settingsManager;
        ((api.Z1.StartupViewModel) self).plusManager = plusManager;
        ((api.Z1.StartupViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.Z1.StartupViewModel) self).protectionStarter = protectionStarter;
        ((api.Z1.StartupViewModel) self).androidTv = androidTv;
        migrationManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) migrationManager).$init();
        ((api.Z1.StartupViewModel) self).stepLiveData = migrationManager;
        migrationManager = "startup-view-model";
        migrationManager = ((api.p2.Threading) threading).b(migrationManager);
        ((api.Z1.StartupViewModel) self).singleThread = migrationManager;
        return;
    }

    /** a(LZ1/b;Lq3/k$a;)LZ1/a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.Z1.StartupViewModel) arg1).l(arg2);
        return arg1;
    }

    /** b(LZ1/b;)Lm1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.Z1.StartupViewModel) arg1).applicationSpawnAwaiter;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.Z1.StartupViewModel.p;
        return o0;
    }

    /** d(LZ1/b;)LB6/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.Z1.StartupViewModel) arg1).migrationManager;
        return arg1;
    }

    /** e(LZ1/b;)LB6/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.Z1.StartupViewModel) arg1).migrationOutcomeKeeper;
        return arg1;
    }

    /** f(LZ1/b;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.Z1.StartupViewModel) arg1).outcomeFromReceipt;
        return iA0;
    }

    /** g(LZ1/b;LZ1/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.Z1.StartupViewModel) arg1).t(arg2);
        return;
    }

    /** h(LZ1/b;)LZ1/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.Z1.StartupViewModel) arg1).w();
        return arg1;
    }

    /** i(LZ1/b;LZ1/a;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.Z1.StartupViewModel) arg1).lastStep = arg2;
        return;
    }

    /** j(LZ1/b;Z)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.Z1.StartupViewModel) arg1).migrationScreenShown = arg2;
        return;
    }

    /** k(LZ1/b;Z)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.Z1.StartupViewModel) arg1).outcomeFromReceipt = arg2;
        return;
    }

    /** l(Lq3/k$a;)LZ1/a; */
    public static Object l(Object self, Object finished) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z1.StartupViewModel.p;
                case 1:
                    try {
                        o1 = ((api.Z1.StartupViewModel) self).migrationOutcomeKeeper;
                        o1 = ((api.B6.Functions$a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.m0.MigrationOutcomeKeeper.class);
                        o0 = ((api.m0.MigrationOutcomeKeeper) o1).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Failed to read the migration receipt";
                    ((api.F2.Logger) o0).error(o2, o1);
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.Z1.StartupViewModel.p;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Migration outcome owed by the receipt: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).info(o2);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = 1;
                    finished = ((api.Z1.StartupViewModel) self).p(iA1, i0);
                    block = 9; continue;
                case 6:
                    if (finished != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    finished = null;
                    finished = ((api.Z1.StartupViewModel) self).p(iA1, iA1);
                    block = 9; continue;
                case 8:
                    finished = ((api.Z1.StartupViewModel) self).w();
                case 9:
                    return finished;
            }
        }
    }

    /** m()Z */
    public static int getFlowStarted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z1.StartupViewModel) self).flowStarted;
        return i0;
    }

    /** n()LZ1/a; */
    public static Object getLastStep(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z1.StartupViewModel) self).lastStep;
        return o0;
    }

    /** o()Lc4/h; */
    public static Object getStepLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z1.StartupViewModel) self).stepLiveData;
        return o0;
    }

    /** p(ZZ)LZ1/a; */
    public static Object p(Object self, int succeeded, int fromReceipt) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        i0 = 1;
        ((api.Z1.StartupViewModel) self).migrationScreenShown = i0;
        ((api.Z1.StartupViewModel) self).outcomeFromReceipt = fromReceipt;
        oA2 = api.Z1.StartupStep$c.$allocate();
        ((api.Z1.StartupStep$c) oA2).$init(succeeded);
        return oA2;
    }

    /** q(LH0/i;)Z */
    public static int q(Object self, Object plusState) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z1.StartupViewModel) self).migrationScreenShown;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.Z1.StartupViewModel) self).r(plusState);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.Z1.StartupViewModel) self).s(plusState);
                case 3:
                    return iA1;
            }
        }
    }

    /** r(LH0/i;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.H0.PlusState$k ? 1 : 0);
        return iA1;
    }

    /** s(LH0/i;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H0.PlusState$t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 15; continue;
                case 2:
                    i0 = (arg1 instanceof api.H0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 15; continue;
                case 4:
                    i0 = (arg1 instanceof api.H0.PlusState$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    i0 = (arg1 instanceof api.H0.PlusState$i ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    i0 = (arg1 instanceof api.H0.PlusState$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    i0 = (arg1 instanceof api.H0.PlusState$c ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    i0 = (arg1 instanceof api.H0.PlusState$a ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = (arg1 instanceof api.H0.PlusState$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = 1;
                    block = 28; continue;
                case 16:
                    i0 = (arg1 instanceof api.H0.PlusState$s ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i0 = (arg1 instanceof api.H0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i0 = (arg1 instanceof api.H0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i0 = (arg1 instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i0 = (arg1 instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    iA1 = (arg1 instanceof api.H0.PlusState$p ? 1 : 0);
                    if (iA1 == 0) { block = 29; continue; }
                case 27:
                    iA1 = 0;
                    arg1 = null;
                case 28:
                    return iA1;
                case 29:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t(LZ1/a;)V */
    public static void t(Object self, Object step) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (step instanceof api.Z1.StartupStep$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.Z1.StartupViewModel) self).migrationScreenShown = i0;
                case 2:
                    ((api.Z1.StartupViewModel) self).lastStep = step;
                    o0 = ((api.Z1.StartupViewModel) self).stepLiveData;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(step);
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 1;
        ((api.Z1.StartupViewModel) self).flowStarted = i0;
        i0 = 0;
        o0 = null;
        ((api.Z1.StartupViewModel) self).lastStep = o0;
        o0 = ((api.Z1.StartupViewModel) self).singleThread;
        o1 = api.Z1.StartupViewModel$b.$allocate();
        ((api.Z1.StartupViewModel$b) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.Z1.StartupViewModel) self).singleThread;
        o1 = api.Z1.StartupViewModel$c.$allocate();
        ((api.Z1.StartupViewModel$c) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** w()LZ1/a; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z1.StartupViewModel) self).protectionSettingsManager;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.S0.ProtectionSettingsManager.class);
                    i0 = ((api.S0.ProtectionSettingsManager) o0).r();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Z1.StartupViewModel.p;
                    o3 = "Trying to start protection on the start-up flow";
                    ((api.F2.Logger) o0).info(o3);
                    o0 = ((api.Z1.StartupViewModel) self).protectionStarter;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.N0.ProtectionStarter.class);
                    api.N0.ProtectionStarter$a.a(o0, o2, i1, o2);
                case 2:
                    i0 = ((api.Z1.StartupViewModel) self).androidTv;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.Z1.StartupViewModel) self).plusManager;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.E0.PlusManager.class);
                    i3 = 3;
                    o0 = api.E0.PlusManager$b.a(o0, o2, o2, i3, o2);
                    i0 = ((api.Z1.StartupViewModel) self).q(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o0 = ((api.Z1.StartupViewModel) self).settingsManager;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.U0.SettingsManager.class);
                    i0 = ((api.U0.SettingsManager) o0).s0();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.Z1.StartupStep$d.a;
                    block = 11; continue;
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.Z1.StartupStep$e.a;
                    block = 11; continue;
                case 10:
                    o0 = api.Z1.StartupStep$a.a;
                case 11:
                    return o0;
            }
        }
    }
}
