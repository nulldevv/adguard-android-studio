package lowered.b2;

/** TvDialogRenewViewModel.kt (b2.s) */
public final class TvDialogRenewViewModel {
    /** Ls1/h; */
    public Object links;
    /** LE0/a; */
    public Object plusManager;
    /** Lp2/M; */
    public Object threading;
    /** Lc4/h; */
    public Object configurationLiveData;
    /** Lp2/G; */
    public Object checkLicenseActivationTaskId;
    /** Lp2/K; */
    public Object singleThread;

    /** <init>(Ls1/h;LE0/a;Lp2/M;)V */
    public static void initialize(Object self, Object links, Object plusManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvDialogRenewViewModel) self).links = links;
        ((api.b2.TvDialogRenewViewModel) self).plusManager = plusManager;
        ((api.b2.TvDialogRenewViewModel) self).threading = threading;
        links = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) links).$init();
        ((api.b2.TvDialogRenewViewModel) self).configurationLiveData = links;
        links = "tv-dialog-renew-vm";
        links = ((api.p2.Threading) threading).b(links);
        ((api.b2.TvDialogRenewViewModel) self).singleThread = links;
        return;
    }

    /** a(Lb2/s;)Lp2/G; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogRenewViewModel) arg1).checkLicenseActivationTaskId;
        return arg1;
    }

    /** b(Lb2/s;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogRenewViewModel) arg1).plusManager;
        return arg1;
    }

    /** c(Lb2/s;)Lp2/K; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogRenewViewModel) arg1).singleThread;
        return arg1;
    }

    /** d(Lb2/s;LH0/i;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvDialogRenewViewModel) arg1).i(arg2);
        return;
    }

    /** e(Lb2/s;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.b2.TvDialogRenewViewModel) arg1).j();
        return;
    }

    /** f(Lb2/s;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.b2.TvDialogRenewViewModel) arg1).l();
        return;
    }

    /** i(LH0/i;)V */
    public static void i(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (state instanceof api.H0.PlusState$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 21; continue;
                case 2:
                    i0 = (state instanceof api.H0.PlusState$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    i0 = (state instanceof api.H0.PlusState$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    i0 = (state instanceof api.H0.PlusState$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    i0 = (state instanceof api.H0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 21; continue;
                case 10:
                    i0 = (state instanceof api.H0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    i0 = (state instanceof api.H0.PlusState$i ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    i0 = (state instanceof api.H0.PlusState$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    i0 = (state instanceof api.H0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    i0 = (state instanceof api.H0.PlusState$s ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i0 = (state instanceof api.H0.PlusState$p ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.b2.TvDialogRenewViewModel) self).j();
                    block = 28; continue;
                case 22:
                    i0 = (state instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i0 = (state instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    state = ((api.b2.TvDialogRenewViewModel) self).configurationLiveData;
                    o0 = api.b2.TvDialogRenewViewModel$a$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) state).postValue(o0);
                    block = 28; continue;
                case 26:
                    iA1 = (state instanceof api.H0.PlusState$t ? 1 : 0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    state = ((api.b2.TvDialogRenewViewModel) self).configurationLiveData;
                    o0 = api.b2.TvDialogRenewViewModel$a$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) state).postValue(o0);
                case 28:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogRenewViewModel) self).checkLicenseActivationTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.b2.TvDialogRenewViewModel) self).threading;
                    o0 = ((api.p2.Threading) o0).getBackground();
                    o1 = api.b2.TvDialogRenewViewModel$d.$allocate();
                    ((api.b2.TvDialogRenewViewModel$d) o1).$init(self);
                    l2 = 10000L;
                    o0 = ((api.p2.WorkExecutor$O) o0).d(l2, o1);
                    ((api.b2.TvDialogRenewViewModel) self).checkLicenseActivationTaskId = o0;
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogRenewViewModel) self).configurationLiveData;
                    o1 = api.b2.TvDialogRenewViewModel$a$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.b2.TvDialogRenewViewModel) self).checkLicenseActivationTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.b2.TvDialogRenewViewModel) self).singleThread;
                    o1 = api.b2.TvDialogRenewViewModel$b.$allocate();
                    ((api.b2.TvDialogRenewViewModel$b) o1).$init(self);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
                    return;
            }
        }
    }

    /** h()Lc4/h; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogRenewViewModel) self).configurationLiveData;
        return o0;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.b2.TvDialogRenewViewModel) self).plusManager;
        i1 = 0;
        o1 = null;
        i2 = 3;
        o0 = api.E0.PlusManager$b.a(o0, o1, o1, i2, o1);
        o0 = api.g.PlusStateExtensions.a(o0);
        o1 = ((api.b2.TvDialogRenewViewModel) self).links;
        o0 = ((api.s1.Links) o1).D(o0);
        o1 = ((api.b2.TvDialogRenewViewModel) self).configurationLiveData;
        o2 = api.b2.TvDialogRenewViewModel$a$c.$allocate();
        ((api.b2.TvDialogRenewViewModel$a$c) o2).$init(o0);
        ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogRenewViewModel) self).singleThread;
        o1 = api.b2.TvDialogRenewViewModel$c.$allocate();
        ((api.b2.TvDialogRenewViewModel$c) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        ((api.b2.TvDialogRenewViewModel) self).l();
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
                    o0 = ((api.b2.TvDialogRenewViewModel) self).checkLicenseActivationTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.ScheduledWork) o0).cancel();
                case 2:
                    return;
            }
        }
    }
}
