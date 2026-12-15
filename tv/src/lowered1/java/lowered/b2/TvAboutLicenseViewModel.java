package lowered.b2;

/** TvAboutLicenseViewModel.kt (b2.a) */
public final class TvAboutLicenseViewModel {
    /** Ls1/h; */
    public Object links;
    /** LE0/a; */
    public Object plusManager;
    /** Lp2/e; */
    public Object bus;
    /** Lc4/h; */
    public Object configurationLiveData;
    /** Lp2/K; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Ls1/h;LE0/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object links, Object plusManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvAboutLicenseViewModel) self).links = links;
        ((api.b2.TvAboutLicenseViewModel) self).plusManager = plusManager;
        ((api.b2.TvAboutLicenseViewModel) self).bus = bus;
        links = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) links).$init();
        ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData = links;
        links = "tv-about-license";
        links = ((api.p2.Threading) threading).b(links);
        ((api.b2.TvAboutLicenseViewModel) self).singleThread = links;
        links = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) links).$init();
        ((api.b2.TvAboutLicenseViewModel) self).subscriptions = links;
        o5 = api.b2.TvAboutLicenseViewModel$a.$allocate();
        ((api.b2.TvAboutLicenseViewModel$a) o5).$init(self);
        plusManager = api.H0.PlusStateChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(plusManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        plusManager = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(plusManager);
        o5 = api.b2.TvAboutLicenseViewModel$b.$allocate();
        ((api.b2.TvAboutLicenseViewModel$b) o5).$init(self);
        plusManager = api.E0.PlusManager$c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(plusManager);
        i2 = 1;
        i3 = 1;
        plusManager = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(plusManager);
        return;
    }

    /** a(Lb2/a;)Ls1/h; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvAboutLicenseViewModel) arg1).links;
        return arg1;
    }

    /** b(Lb2/a;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvAboutLicenseViewModel) arg1).plusManager;
        return arg1;
    }

    /** c(Lb2/a;LH0/i;)Lb2/a$c; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b2.TvAboutLicenseViewModel) arg1).g(arg2);
        return arg1;
    }

    /** d(Lb2/a;LE0/a$c;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvAboutLicenseViewModel) arg1).h(arg2);
        return;
    }

    /** e(Lb2/a;LH0/j;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvAboutLicenseViewModel) arg1).i(arg2);
        return;
    }

    /** f()Lc4/h; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData;
        return o0;
    }

    /** g(LH0/i;)Lb2/a$c; */
    public static Object g(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.TvAboutLicenseViewModel$d.$allocate();
                    ((api.b2.TvAboutLicenseViewModel$d) o0).$init(self);
                    if (state != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = (state instanceof api.H0.PlusState$t ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    state = api.b2.TvAboutLicenseViewModel$c$d.a;
                    block = 36; continue;
                case 4:
                    i1 = (state instanceof api.H0.PlusState$a ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i1 = (state instanceof api.H0.PlusState$b ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = (state instanceof api.H0.PlusState$i ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    state = api.b2.TvAboutLicenseViewModel$c$c$b.a;
                    block = 36; continue;
                case 10:
                    i1 = (state instanceof api.H0.PlusState$k ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = (state instanceof api.H0.PlusState$d ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    state = api.b2.TvAboutLicenseViewModel$c$c$d.a;
                    block = 36; continue;
                case 14:
                    i1 = (state instanceof api.H0.PlusState$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = (state instanceof api.H0.PlusState$j ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    state = api.b2.TvAboutLicenseViewModel$c$c$c.a;
                    block = 36; continue;
                case 18:
                    i1 = (state instanceof api.H0.PlusState$f ? 1 : 0);
                    if (i1 == 0) { block = 21; continue; }
                case 19:
                    o0 = api.b2.TvAboutLicenseViewModel$c$c$h.$allocate();
                    state = bridge.Runtime.cast(state, api.H0.PlusState$f.class);
                    o3 = ((api.H0.PlusState$f) state).a();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = o0;
                    ((api.b2.TvAboutLicenseViewModel$c$c$h) o2).$init(o3, o4, o5, o6, o7);
                case 20:
                    state = o0;
                    block = 36; continue;
                case 21:
                    i1 = (state instanceof api.H0.PlusState$s ? 1 : 0);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.b2.TvAboutLicenseViewModel$c$c$h.$allocate();
                    state = bridge.Runtime.cast(state, api.H0.PlusState$s.class);
                    o3 = ((api.H0.PlusState$s) state).getExpirationDate();
                    i1 = ((api.H0.PlusState$s) state).getLicenseDevicesCount();
                    o4 = api.java.lang.Integer.valueOf(i1);
                    i1 = ((api.H0.PlusState$s) state).getLicenseMaxDevicesCount();
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o6 = ((api.H0.PlusState$s) state).getLicenseKeyOwner();
                    o7 = ((api.H0.PlusState$s) state).getLicenseKey();
                    o2 = o0;
                    ((api.b2.TvAboutLicenseViewModel$c$c$h) o2).$init(o3, o4, o5, o6, o7);
                    block = 20; continue;
                case 23:
                    i1 = (state instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    o1 = api.b2.TvAboutLicenseViewModel$c$c$f.$allocate();
                    state = bridge.Runtime.cast(state, api.H0.PlusState$o.class);
                    o3 = ((api.H0.PlusState$o) state).g();
                    o4 = ((api.H0.PlusState$o) state).f();
                    o5 = ((api.H0.PlusState$o) state).a();
                    i6 = ((api.H0.PlusState$o) state).b();
                    i7 = ((api.H0.PlusState$o) state).e();
                    o8 = ((api.H0.PlusState$o) state).d();
                    o9 = ((api.H0.PlusState$o) state).c();
                    o2 = ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData;
                    o2 = ((api.androidx.lifecycle.LiveData) o2).getValue();
                    i10 = (o2 instanceof api.b2.TvAboutLicenseViewModel$c$c$h ? 1 : 0);
                    state = ((api.H0.PlusState$o) state).c();
                    state = ((api.kotlin.jvm.functions.Function1) o0).invoke(state);
                    o11 = state;
                    o11 = bridge.Runtime.cast(o11, api.java.lang.String.class);
                    o2 = o1;
                    ((api.b2.TvAboutLicenseViewModel$c$c$f) o2).$init(o3, o4, o5, i6, i7, o8, o9, i10, o11);
                    state = o1;
                    block = 36; continue;
                case 25:
                    i1 = (state instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 26:
                    state = bridge.Runtime.cast(state, api.H0.PlusState$n.class);
                    o3 = ((api.H0.PlusState$n) state).b();
                    i4 = ((api.H0.PlusState$n) state).a();
                    i5 = ((api.H0.PlusState$n) state).e();
                    o6 = ((api.H0.PlusState$n) state).d();
                    o7 = ((api.H0.PlusState$n) state).c();
                    o2 = ((api.H0.PlusState$n) state).f();
                    o1 = ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData;
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    i8 = (o1 instanceof api.b2.TvAboutLicenseViewModel$c$c$h ? 1 : 0);
                    o1 = ((api.H0.PlusState$n) state).f();
                    o9 = api.H0.PlusState$m.Family;
                    if (o1 != o9) { block = 30; continue; }
                case 27:
                    o1 = ((api.H0.PlusState$n) state).b();
                    o9 = api.H0.PlusState$l$a.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o9);
                    if (i1 == 0) { block = 30; continue; }
                case 28:
                    i1 = 1;
                case 29:
                    i9 = i1;
                    block = 31; continue;
                case 30:
                    i1 = 0;
                    o1 = null;
                    block = 29; continue;
                case 31:
                    state = ((api.H0.PlusState$n) state).c();
                    state = ((api.kotlin.jvm.functions.Function1) o0).invoke(state);
                    o10 = state;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    state = api.b2.TvAboutLicenseViewModel$c$c$e.$allocate();
                    o1 = state;
                    ((api.b2.TvAboutLicenseViewModel$c$c$e) o1).$init(o2, o3, i4, i5, o6, o7, i8, i9, o10);
                    block = 36; continue;
                case 32:
                    i1 = (state instanceof api.H0.PlusState$e ? 1 : 0);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o0 = api.b2.TvAboutLicenseViewModel$c$c$a.$allocate();
                    state = bridge.Runtime.cast(state, api.H0.PlusState$e.class);
                    state = ((api.H0.PlusState$e) state).a();
                    ((api.b2.TvAboutLicenseViewModel$c$c$a) o0).$init(state);
                    block = 20; continue;
                case 34:
                    i1 = (state instanceof api.H0.PlusState$p ? 1 : 0);
                    if (i1 == 0) { block = 37; continue; }
                case 35:
                    state = bridge.Runtime.cast(state, api.H0.PlusState$p.class);
                    i3 = ((api.H0.PlusState$p) state).a();
                    i4 = ((api.H0.PlusState$p) state).d();
                    o5 = ((api.H0.PlusState$p) state).c();
                    o6 = ((api.H0.PlusState$p) state).b();
                    o2 = ((api.H0.PlusState$p) state).g();
                    o7 = ((api.H0.PlusState$p) state).e();
                    o8 = ((api.H0.PlusState$p) state).f();
                    o1 = ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData;
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    i9 = (o1 instanceof api.b2.TvAboutLicenseViewModel$c$c$h ? 1 : 0);
                    state = ((api.H0.PlusState$p) state).b();
                    state = ((api.kotlin.jvm.functions.Function1) o0).invoke(state);
                    o10 = state;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    state = api.b2.TvAboutLicenseViewModel$c$c$g.$allocate();
                    o1 = state;
                    ((api.b2.TvAboutLicenseViewModel$c$c$g) o1).$init(o2, i3, i4, o5, o6, o7, o8, i9, o10);
                case 36:
                    return state;
                case 37:
                    state = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
            }
        }
    }

    /** h(LE0/a$c;)V */
    public static void h(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel) self).bus;
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.p2.Bus) o0).e(event);
        event = ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData;
        o0 = api.b2.TvAboutLicenseViewModel$c$a.a;
        ((api.androidx.lifecycle.MutableLiveData) event).setValue(o0);
        return;
    }

    /** i(LH0/j;)V */
    public static void i(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel) self).singleThread;
        o1 = api.b2.TvAboutLicenseViewModel$e.$allocate();
        ((api.b2.TvAboutLicenseViewModel$e) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel) self).configurationLiveData;
        o1 = api.b2.TvAboutLicenseViewModel$c$b.a;
        ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
        o0 = ((api.b2.TvAboutLicenseViewModel) self).singleThread;
        o1 = api.b2.TvAboutLicenseViewModel$f.$allocate();
        ((api.b2.TvAboutLicenseViewModel$f) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel) self).singleThread;
        o1 = api.b2.TvAboutLicenseViewModel$g.$allocate();
        ((api.b2.TvAboutLicenseViewModel$g) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.TvAboutLicenseViewModel) self).bus;
        o1 = ((api.b2.TvAboutLicenseViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
