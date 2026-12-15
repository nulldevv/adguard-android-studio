package lowered.b2;

/** TvDialogPurchaseViewModel.kt (b2.p) */
public final class TvDialogPurchaseViewModel {
    /** Ls1/h; */
    public Object links;
    /** LE0/a; */
    public Object plusManager;
    /** LU0/a; */
    public Object settingsManager;
    /** Lp2/M; */
    public Object threading;
    /** Lc4/h; */
    public Object configurationLiveData;
    /** Lp2/K; */
    public Object singleThread;
    /** Lp2/G; */
    public Object checkLicenseActivationTaskId;

    /** <init>(Ls1/h;LE0/a;LU0/a;Lp2/M;)V */
    public static void initialize(Object self, Object links, Object plusManager, Object settingsManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvDialogPurchaseViewModel) self).links = links;
        ((api.b2.TvDialogPurchaseViewModel) self).plusManager = plusManager;
        ((api.b2.TvDialogPurchaseViewModel) self).settingsManager = settingsManager;
        ((api.b2.TvDialogPurchaseViewModel) self).threading = threading;
        links = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) links).$init();
        ((api.b2.TvDialogPurchaseViewModel) self).configurationLiveData = links;
        links = "tv-dialog-purchase-vm";
        links = ((api.p2.Threading) threading).b(links);
        ((api.b2.TvDialogPurchaseViewModel) self).singleThread = links;
        plusManager = api.b2.TvDialogPurchaseViewModel$a.$allocate();
        ((api.b2.TvDialogPurchaseViewModel$a) plusManager).$init(self);
        ((api.p2.WorkExecutor$O) links).a(plusManager);
        return;
    }

    /** a(Lb2/p;)Lp2/G; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogPurchaseViewModel) arg1).checkLicenseActivationTaskId;
        return arg1;
    }

    /** b(Lb2/p;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogPurchaseViewModel) arg1).plusManager;
        return arg1;
    }

    /** c(Lb2/p;)Lp2/K; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogPurchaseViewModel) arg1).singleThread;
        return arg1;
    }

    /** d(Lb2/p;LH0/i;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvDialogPurchaseViewModel) arg1).h(arg2);
        return;
    }

    /** e(Lb2/p;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.b2.TvDialogPurchaseViewModel) arg1).i();
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).configurationLiveData;
                    o1 = api.b2.TvDialogPurchaseViewModel$b$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).checkLicenseActivationTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).singleThread;
                    o1 = api.b2.TvDialogPurchaseViewModel$c.$allocate();
                    ((api.b2.TvDialogPurchaseViewModel$c) o1).$init(self);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
                    return;
            }
        }
    }

    /** g()Lc4/h; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogPurchaseViewModel) self).configurationLiveData;
        return o0;
    }

    /** h(LH0/i;)V */
    public static void h(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.H0.PlusState$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 19; continue;
                case 2:
                    i0 = (state instanceof api.H0.PlusState$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 19; continue;
                case 4:
                    i0 = (state instanceof api.H0.PlusState$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i0 = (state instanceof api.H0.PlusState$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    i0 = (state instanceof api.H0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 19; continue;
                case 10:
                    i0 = (state instanceof api.H0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i0 = (state instanceof api.H0.PlusState$i ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i0 = (state instanceof api.H0.PlusState$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    i0 = (state instanceof api.H0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i0 = (state instanceof api.H0.PlusState$s ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).links;
                    state = api.g.PlusStateExtensions.a(state);
                    o1 = ((api.b2.TvDialogPurchaseViewModel) self).settingsManager;
                    o1 = ((api.U0.SettingsManager) o1).A0();
                    o2 = ((api.b2.TvDialogPurchaseViewModel) self).settingsManager;
                    i2 = ((api.U0.SettingsManager) o2).v0();
                    state = ((api.s1.Links) o0).t(state, o1, i2);
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).configurationLiveData;
                    o1 = api.b2.TvDialogPurchaseViewModel$b$c.$allocate();
                    ((api.b2.TvDialogPurchaseViewModel$b$c) o1).$init(state);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    block = 28; continue;
                case 20:
                    i0 = (state instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 25; continue;
                case 22:
                    i0 = (state instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i0 = (state instanceof api.H0.PlusState$p ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    state = ((api.b2.TvDialogPurchaseViewModel) self).plusManager;
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    api.E0.PlusManager$b.a(state, o1, o1, i0, o1);
                    state = ((api.b2.TvDialogPurchaseViewModel) self).configurationLiveData;
                    o0 = api.b2.TvDialogPurchaseViewModel$b$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) state).postValue(o0);
                    block = 28; continue;
                case 26:
                    iA1 = (state instanceof api.H0.PlusState$t ? 1 : 0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    state = ((api.b2.TvDialogPurchaseViewModel) self).configurationLiveData;
                    o0 = api.b2.TvDialogPurchaseViewModel$b$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) state).postValue(o0);
                case 28:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).checkLicenseActivationTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).threading;
                    o0 = ((api.p2.Threading) o0).getBackground();
                    o1 = api.b2.TvDialogPurchaseViewModel$d.$allocate();
                    ((api.b2.TvDialogPurchaseViewModel$d) o1).$init(self);
                    l2 = 10000L;
                    o0 = ((api.p2.WorkExecutor$O) o0).d(l2, o1);
                    ((api.b2.TvDialogPurchaseViewModel) self).checkLicenseActivationTaskId = o0;
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
                    o0 = ((api.b2.TvDialogPurchaseViewModel) self).checkLicenseActivationTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    return;
            }
        }
    }
}
