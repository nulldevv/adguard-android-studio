package lowered.b2;

/** TvDialogQrLogInViewModel.kt (b2.q) */
public final class TvDialogQrLogInViewModel {
    /** Lb2/q$a; */
    public static Object j;
    /** LF2/n; */
    public static Object k;
    /** LE0/a; */
    public Object plusManager;
    /** Ls1/h; */
    public Object links;
    /** LU0/a; */
    public Object settingsManager;
    /** Lp2/M; */
    public Object threading;
    /** Lc4/h; */
    public Object configurationLiveData;
    /** Lp2/K; */
    public Object singleThread;
    public int checkLicenseCount;
    /** Lp2/G; */
    public Object checkLicenseTaskId;
    public int checkLicenseGeneration;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b2.TvDialogQrLogInViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.TvDialogQrLogInViewModel$a) o0).$init(o1);
        api.b2.TvDialogQrLogInViewModel.j = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.b2.TvDialogQrLogInViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.b2.TvDialogQrLogInViewModel.k = o0;
        return;
    }

    /** <init>(LE0/a;Ls1/h;LU0/a;Lp2/M;)V */
    public static void initialize(Object self, Object plusManager, Object links, Object settingsManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvDialogQrLogInViewModel) self).plusManager = plusManager;
        ((api.b2.TvDialogQrLogInViewModel) self).links = links;
        ((api.b2.TvDialogQrLogInViewModel) self).settingsManager = settingsManager;
        ((api.b2.TvDialogQrLogInViewModel) self).threading = threading;
        plusManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) plusManager).$init();
        ((api.b2.TvDialogQrLogInViewModel) self).configurationLiveData = plusManager;
        plusManager = "tv-dialog-qr-log-in-vm";
        plusManager = ((api.p2.Threading) threading).b(plusManager);
        ((api.b2.TvDialogQrLogInViewModel) self).singleThread = plusManager;
        return;
    }

    /** a(Lb2/q;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.b2.TvDialogQrLogInViewModel) arg1).i();
        return;
    }

    /** b(Lb2/q;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.b2.TvDialogQrLogInViewModel) arg1).checkLicenseGeneration;
        return iA0;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.TvDialogQrLogInViewModel.k;
        return o0;
    }

    /** d(Lb2/q;)LE0/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogQrLogInViewModel) arg1).plusManager;
        return arg1;
    }

    /** e(Lb2/q;)Lp2/K; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogQrLogInViewModel) arg1).singleThread;
        return arg1;
    }

    /** f(Lb2/q;LH0/i;LP1/b;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.b2.TvDialogQrLogInViewModel) arg1).l(arg2, arg3);
        return;
    }

    /** g(Lb2/q;LP1/b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvDialogQrLogInViewModel) arg1).m(arg2);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogQrLogInViewModel) self).singleThread;
        o1 = api.b2.TvDialogQrLogInViewModel$d.$allocate();
        ((api.b2.TvDialogQrLogInViewModel$d) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseCount = i0;
                    i0 = ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseGeneration;
                    i0 = i0 + 1;
                    ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseGeneration = i0;
                    o0 = ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseTaskId = o0;
                    return;
            }
        }
    }

    /** j()Lc4/h; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogQrLogInViewModel) self).configurationLiveData;
        return o0;
    }

    /** k(LP1/b;)V */
    public static void k(Object self, Object strategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.Intrinsics.f(strategy, o0);
        o0 = ((api.b2.TvDialogQrLogInViewModel) self).singleThread;
        o1 = api.b2.TvDialogQrLogInViewModel$e.$allocate();
        ((api.b2.TvDialogQrLogInViewModel$e) o1).$init(self, strategy);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** l(LH0/i;LP1/b;)V */
    public static void l(Object self, Object plusState, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogQrLogInViewModel) self).links;
                    o1 = ((api.b2.TvDialogQrLogInViewModel) self).settingsManager;
                    o1 = ((api.U0.SettingsManager) o1).A0();
                    o2 = "tv_qr_login";
                    o0 = ((api.s1.Links) o0).r(o1, o2);
                    i1 = (plusState instanceof api.H0.PlusState$e ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 32; continue;
                case 2:
                    i1 = (plusState instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 32; continue;
                case 4:
                    i1 = (plusState instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 32; continue;
                case 6:
                    i1 = (plusState instanceof api.H0.PlusState$p ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 32; continue;
                case 8:
                    i1 = (plusState instanceof api.H0.PlusState$f ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = (plusState instanceof api.H0.PlusState$s ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 11:
                    plusState = api.b2.TvDialogQrLogInViewModel$c.a;
                    iA2 = ((api.java.lang.Enum) strategy).ordinal();
                    iA1 = ((int[]) plusState)[iA2];
                    if (iA1 == i2) { block = 15; continue; }
                case 12:
                    iA2 = 2;
                    if (iA1 != iA2) { block = 14; continue; }
                case 13:
                    block = 32; continue;
                case 14:
                    plusState = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) plusState).$init();
                    throw (Throwable) plusState;
                case 15:
                    i2 = i3;
                    block = 32; continue;
                case 16:
                    iA2 = (plusState instanceof api.H0.PlusState$a ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 31; continue;
                case 18:
                    iA2 = (plusState instanceof api.H0.PlusState$b ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 19:
                    block = 31; continue;
                case 20:
                    iA2 = (plusState instanceof api.H0.PlusState$c ? 1 : 0);
                    if (iA2 == 0) { block = 22; continue; }
                case 21:
                    block = 31; continue;
                case 22:
                    iA2 = (plusState instanceof api.H0.PlusState$d ? 1 : 0);
                    if (iA2 == 0) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    iA2 = (plusState instanceof api.H0.PlusState$i ? 1 : 0);
                    if (iA2 == 0) { block = 26; continue; }
                case 25:
                    block = 31; continue;
                case 26:
                    iA2 = (plusState instanceof api.H0.PlusState$j ? 1 : 0);
                    if (iA2 == 0) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    iA2 = (plusState instanceof api.H0.PlusState$k ? 1 : 0);
                    if (iA2 == 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    iA1 = (plusState instanceof api.H0.PlusState$t ? 1 : 0);
                    if (iA1 == 0) { block = 33; continue; }
                case 31:
                    block = 15; continue;
                case 32:
                    plusState = ((api.b2.TvDialogQrLogInViewModel) self).configurationLiveData;
                    strategy = api.b2.TvDialogQrLogInViewModel$b.$allocate();
                    ((api.b2.TvDialogQrLogInViewModel$b) strategy).$init(i2, o0);
                    ((api.androidx.lifecycle.MutableLiveData) plusState).postValue(strategy);
                    return;
                case 33:
                    plusState = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) plusState).$init();
                    throw (Throwable) plusState;
            }
        }
    }

    /** m(LP1/b;)V */
    public static void m(Object self, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseCount;
                    i0 = i0 + 1;
                    ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseCount = i0;
                    l0 = (long) i0;
                    l2 = 90L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    strategy = api.b2.TvDialogQrLogInViewModel.k;
                    o0 = "Too many attempts to check license, break it";
                    ((api.F2.Logger) strategy).info(o0);
                    return;
                case 2:
                    o0 = ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseTaskId;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 4:
                    i0 = ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseGeneration;
                    i0 = i0 + 1;
                    ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseGeneration = i0;
                    o1 = ((api.b2.TvDialogQrLogInViewModel) self).threading;
                    o1 = ((api.p2.Threading) o1).getBackground();
                    o2 = api.b2.TvDialogQrLogInViewModel$f.$allocate();
                    ((api.b2.TvDialogQrLogInViewModel$f) o2).$init(self, i0, strategy);
                    l3 = 10000L;
                    strategy = ((api.p2.WorkExecutor$O) o1).d(l3, o2);
                    ((api.b2.TvDialogQrLogInViewModel) self).checkLicenseTaskId = strategy;
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        ((api.b2.TvDialogQrLogInViewModel) self).h();
        return;
    }
}
