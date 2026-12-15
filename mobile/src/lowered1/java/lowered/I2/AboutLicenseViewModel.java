package lowered.I2;

/** AboutLicenseViewModel.kt (I2.b) */
public final class AboutLicenseViewModel {
    /** LI2/b$c; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** LD1/h; */
    public Object links;
    /** La1/a; */
    public Object settingsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lm3/e; */
    public Object bus;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object configurationLiveData;
    /** Lg5/l; */
    public Object reactivationLiveData;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    public boolean needShowCheckLicenseDialog;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.AboutLicenseViewModel$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.AboutLicenseViewModel$c) o0).$init(o1);
        api.I2.AboutLicenseViewModel.k = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I2.AboutLicenseViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I2.AboutLicenseViewModel.l = o0;
        return;
    }

    /** <init>(LD1/h;La1/a;LK0/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object settingsManager, Object plusManager, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.AboutLicenseViewModel) self).links = links;
        ((api.I2.AboutLicenseViewModel) self).settingsManager = settingsManager;
        ((api.I2.AboutLicenseViewModel) self).plusManager = plusManager;
        ((api.I2.AboutLicenseViewModel) self).bus = bus;
        links = api.androidx.lifecycle.MutableLiveData.$allocate();
        ((api.androidx.lifecycle.MutableLiveData) links).$init();
        ((api.I2.AboutLicenseViewModel) self).configurationLiveData = links;
        links = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) links).$init();
        ((api.I2.AboutLicenseViewModel) self).reactivationLiveData = links;
        links = "about-license";
        links = ((api.m3.Threading) threading).b(links);
        ((api.I2.AboutLicenseViewModel) self).singleThread = links;
        links = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) links).$init();
        ((api.I2.AboutLicenseViewModel) self).subscriptions = links;
        o5 = api.I2.AboutLicenseViewModel$a.$allocate();
        ((api.I2.AboutLicenseViewModel$a) o5).$init(self);
        settingsManager = api.N0.PlusStateChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(settingsManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        settingsManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(settingsManager);
        o5 = api.I2.AboutLicenseViewModel$b.$allocate();
        ((api.I2.AboutLicenseViewModel$b) o5).$init(self);
        settingsManager = api.K0.PlusManager$c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(settingsManager);
        i2 = 1;
        i3 = 1;
        settingsManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(settingsManager);
        return;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.I2.AboutLicenseViewModel.l;
        return o0;
    }

    /** d(LI2/b;)LD1/h; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.AboutLicenseViewModel) arg1).links;
        return arg1;
    }

    /** e(LI2/b;)LK0/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.AboutLicenseViewModel) arg1).plusManager;
        return arg1;
    }

    /** f(LI2/b;LN0/k;)LI2/b$d; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.AboutLicenseViewModel) arg1).n(arg2);
        return arg1;
    }

    /** g(LI2/b;LN0/f;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.AboutLicenseViewModel) arg1).p(arg2);
        return arg1;
    }

    /** h(LI2/b;LK0/a$c;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AboutLicenseViewModel) arg1).q(arg2);
        return;
    }

    /** i(LI2/b;LN0/l;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AboutLicenseViewModel) arg1).r(arg2);
        return;
    }

    /** j(Ljava/lang/String;)LN0/f; */
    public static Object j(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = ((api.I2.AboutLicenseViewModel) self).singleThread;
        o1 = api.I2.AboutLicenseViewModel$e.$allocate();
        ((api.I2.AboutLicenseViewModel$e) o1).$init(self, key);
        key = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        key = bridge.Runtime.cast(key, api.N0.LicenseActivationState.class);
        return key;
    }

    /** k(Lw2/b;)LN0/c; */
    public static Object k(Object self, Object strategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.Intrinsics.g(strategy, o0);
        o0 = ((api.I2.AboutLicenseViewModel) self).singleThread;
        o1 = api.I2.AboutLicenseViewModel$f.$allocate();
        ((api.I2.AboutLicenseViewModel$f) o1).$init(self, strategy);
        strategy = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        strategy = bridge.Runtime.cast(strategy, api.N0.CheckLicenseActivationState.class);
        return strategy;
    }

    /** l()Landroidx/lifecycle/MutableLiveData; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AboutLicenseViewModel) self).configurationLiveData;
        return o0;
    }

    /** m()Lg5/l; */
    public static Object getReactivationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AboutLicenseViewModel) self).reactivationLiveData;
        return o0;
    }

    /** n(LN0/k;)LI2/b$d; */
    public static Object n(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i1 = 0, i4 = 0, i5 = 0, i7 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = state;
                    o2 = api.g.PlusStateExtensions.a(state);
                    o3 = ((api.I2.AboutLicenseViewModel) o0).links;
                    o4 = ((api.I2.AboutLicenseViewModel) o0).settingsManager;
                    o4 = ((api.a1.SettingsManager) o4).getApplicationId();
                    o5 = ((api.I2.AboutLicenseViewModel) o0).settingsManager;
                    i5 = ((api.a1.SettingsManager) o5).P3();
                    o9 = ((api.D1.Links) o3).F(o2, o4, i5);
                    o2 = ((api.I2.AboutLicenseViewModel) o0).links;
                    o2 = ((api.D1.Links) o2).d();
                    o3 = ((api.I2.AboutLicenseViewModel) o0).links;
                    o4 = ((api.I2.AboutLicenseViewModel) o0).settingsManager;
                    o4 = ((api.a1.SettingsManager) o4).getApplicationId();
                    o5 = "license";
                    o10 = ((api.D1.Links) o3).r(o4, o5);
                    o3 = ((api.I2.AboutLicenseViewModel) o0).links;
                    o4 = ((api.I2.AboutLicenseViewModel) o0).settingsManager;
                    o4 = ((api.a1.SettingsManager) o4).getApplicationId();
                    o11 = ((api.D1.Links) o3).M(o4, o5);
                    o3 = ((api.I2.AboutLicenseViewModel) o0).links;
                    o12 = ((api.D1.Links) o3).C();
                    o3 = ((api.I2.AboutLicenseViewModel) o0).links;
                    o13 = ((api.D1.Links) o3).f();
                    o3 = api.I2.AboutLicenseViewModel$g.$allocate();
                    ((api.I2.AboutLicenseViewModel$g) o3).$init(o0);
                    o4 = api.I2.AboutLicenseViewModel$h.$allocate();
                    ((api.I2.AboutLicenseViewModel$h) o4).$init(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i5 = (o1 instanceof api.N0.PlusState$t ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.I2.AboutLicenseViewModel$d$e.a;
                    block = 42; continue;
                case 4:
                    i5 = (o1 instanceof api.N0.PlusState$d ? 1 : 0);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i5 = (o1 instanceof api.N0.PlusState$a ? 1 : 0);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i5 = (o1 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i5 == 0) { block = 17; continue; }
                case 9:
                    o3 = api.I2.AboutLicenseViewModel$d$d$g.$allocate();
                    i4 = (o1 instanceof api.N0.PlusState$k ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$k.class);
                    block = 12; continue;
                case 11:
                    o1 = o5;
                case 12:
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.N0.PlusState$k) o1).a();
                    block = 15; continue;
                case 14:
                    o1 = o5;
                case 15:
                    o6 = o3;
                    o7 = o9;
                    o8 = o2;
                    o9 = o11;
                    o11 = o12;
                    o12 = o13;
                    o13 = o1;
                    ((api.I2.AboutLicenseViewModel$d$d$g) o6).$init(o7, o8, o9, o10, o11, o12, o13);
                case 16:
                    o1 = o3;
                    block = 42; continue;
                case 17:
                    i5 = (o1 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.I2.AboutLicenseViewModel$d$d$l.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$f.class);
                    o8 = ((api.N0.PlusState$f) o1).a();
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i7 = 0;
                    o7 = null;
                    i14 = 0;
                    o14 = null;
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$l) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 19:
                    i5 = (o1 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i5 == 0) { block = 21; continue; }
                case 20:
                    o3 = api.I2.AboutLicenseViewModel$d$d$l.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$s.class);
                    o7 = ((api.N0.PlusState$s) o1).getLicenseKey();
                    o8 = ((api.N0.PlusState$s) o1).getExpirationDate();
                    o14 = ((api.N0.PlusState$s) o1).getLicenseKeyOwner();
                    i4 = ((api.N0.PlusState$s) o1).getLicenseDevicesCount();
                    o15 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.N0.PlusState$s) o1).getLicenseMaxDevicesCount();
                    o16 = api.java.lang.Integer.valueOf(i1);
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$l) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 21:
                    i5 = (o1 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o3 = api.I2.AboutLicenseViewModel$d$d$f.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$j.class);
                    o7 = ((api.N0.PlusState$j) o1).getLicenseKey();
                    o8 = ((api.N0.PlusState$j) o1).getExpirationDate();
                    o14 = ((api.N0.PlusState$j) o1).getLicenseKeyOwner();
                    i4 = ((api.N0.PlusState$j) o1).getLicenseDevicesCount();
                    o15 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.N0.PlusState$j) o1).getLicenseMaxDevicesCount();
                    o16 = api.java.lang.Integer.valueOf(i1);
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$f) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 23:
                    i5 = (o1 instanceof api.N0.PlusState$c ? 1 : 0);
                    if (i5 == 0) { block = 25; continue; }
                case 24:
                    o3 = api.I2.AboutLicenseViewModel$d$d$b.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$c.class);
                    o7 = ((api.N0.PlusState$c) o1).getLicenseKey();
                    o8 = ((api.N0.PlusState$c) o1).getExpirationDate();
                    o14 = ((api.N0.PlusState$c) o1).getLicenseKeyOwner();
                    i4 = ((api.N0.PlusState$c) o1).getLicenseDevicesCount();
                    o15 = api.java.lang.Integer.valueOf(i4);
                    i1 = ((api.N0.PlusState$c) o1).getLicenseMaxDevicesCount();
                    o16 = api.java.lang.Integer.valueOf(i1);
                    o6 = o3;
                    o10 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$b) o6).$init(o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    block = 16; continue;
                case 25:
                    i5 = (o1 instanceof api.N0.PlusState$b ? 1 : 0);
                    if (i5 == 0) { block = 27; continue; }
                case 26:
                    o3 = api.I2.AboutLicenseViewModel$d$d$a.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$b.class);
                    o11 = ((api.N0.PlusState$b) o1).f();
                    o12 = ((api.N0.PlusState$b) o1).c();
                    i13 = ((api.N0.PlusState$b) o1).a();
                    i14 = ((api.N0.PlusState$b) o1).e();
                    o5 = ((api.N0.PlusState$b) o1).c();
                    o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o5);
                    o16 = o4;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o17 = ((api.N0.PlusState$b) o1).b();
                    o18 = ((api.N0.PlusState$b) o1).d();
                    o10 = o3;
                    o15 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$a) o10).$init(o11, o12, i13, i14, o15, o16, o17, o18);
                    block = 16; continue;
                case 27:
                    i5 = (o1 instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i5 == 0) { block = 29; continue; }
                case 28:
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$o.class);
                    o11 = ((api.N0.PlusState$o) o1).g();
                    o12 = ((api.N0.PlusState$o) o1).b();
                    i13 = ((api.N0.PlusState$o) o1).a();
                    i14 = ((api.N0.PlusState$o) o1).e();
                    o15 = ((api.N0.PlusState$o) o1).c();
                    o5 = ((api.N0.PlusState$o) o1).c();
                    o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o5);
                    o18 = o4;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o4 = ((api.N0.PlusState$o) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o16 = o3;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o19 = ((api.N0.PlusState$o) o1).d();
                    o1 = api.I2.AboutLicenseViewModel$d$d$j.$allocate();
                    o10 = o1;
                    o17 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$j) o10).$init(o11, o12, i13, i14, o15, o16, o17, o18, o19);
                    block = 42; continue;
                case 29:
                    i5 = (o1 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i5 == 0) { block = 36; continue; }
                case 30:
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$n.class);
                    o15 = ((api.N0.PlusState$n) o1).f();
                    o11 = ((api.N0.PlusState$n) o1).b();
                    i12 = ((api.N0.PlusState$n) o1).a();
                    i13 = ((api.N0.PlusState$n) o1).e();
                    o14 = ((api.N0.PlusState$n) o1).c();
                    o5 = ((api.N0.PlusState$n) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o5);
                    o16 = o3;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o3 = ((api.N0.PlusState$n) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o3);
                    o18 = o3;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o19 = ((api.N0.PlusState$n) o1).d();
                    o3 = ((api.N0.PlusState$n) o1).f();
                    o4 = api.N0.PlusState$m.Family;
                    if (o3 != o4) { block = 34; continue; }
                case 31:
                    o1 = ((api.N0.PlusState$n) o1).b();
                    o3 = api.N0.PlusState$l$a.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 == 0) { block = 34; continue; }
                case 32:
                    i1 = 1;
                case 33:
                    i20 = i1;
                    block = 35; continue;
                case 34:
                    i1 = 0;
                    o1 = null;
                    block = 33; continue;
                case 35:
                    o1 = api.I2.AboutLicenseViewModel$d$d$i.$allocate();
                    o10 = o1;
                    o17 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$i) o10).$init(o11, i12, i13, o14, o15, o16, o17, o18, o19, i20);
                    block = 42; continue;
                case 36:
                    i5 = (o1 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i5 == 0) { block = 38; continue; }
                case 37:
                    o3 = api.I2.AboutLicenseViewModel$d$d$c.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$e.class);
                    o1 = ((api.N0.PlusState$e) o1).a();
                    ((api.I2.AboutLicenseViewModel$d$d$c) o3).$init(o1, o2);
                    block = 16; continue;
                case 38:
                    i5 = (o1 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i5 == 0) { block = 40; continue; }
                case 39:
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$p.class);
                    o14 = ((api.N0.PlusState$p) o1).g();
                    i11 = ((api.N0.PlusState$p) o1).a();
                    i12 = ((api.N0.PlusState$p) o1).e();
                    o13 = ((api.N0.PlusState$p) o1).c();
                    o15 = ((api.N0.PlusState$p) o1).f();
                    o5 = ((api.N0.PlusState$p) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o5);
                    o16 = o3;
                    o16 = bridge.Runtime.cast(o16, api.java.lang.String.class);
                    o3 = ((api.N0.PlusState$p) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o3);
                    o18 = o3;
                    o18 = bridge.Runtime.cast(o18, api.java.lang.String.class);
                    o19 = ((api.N0.PlusState$p) o1).b();
                    o20 = ((api.N0.PlusState$p) o1).d();
                    o1 = api.I2.AboutLicenseViewModel$d$d$k.$allocate();
                    o10 = o1;
                    o17 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$k) o10).$init(i11, i12, o13, o14, o15, o16, o17, o18, o19, o20);
                    block = 42; continue;
                case 40:
                    i5 = (o1 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i5 == 0) { block = 43; continue; }
                case 41:
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState$i.class);
                    o14 = ((api.N0.PlusState$i) o1).f();
                    i11 = ((api.N0.PlusState$i) o1).a();
                    i12 = ((api.N0.PlusState$i) o1).e();
                    o13 = ((api.N0.PlusState$i) o1).c();
                    o5 = ((api.N0.PlusState$i) o1).c();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o5);
                    o15 = o3;
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o18 = ((api.N0.PlusState$i) o1).b();
                    o19 = ((api.N0.PlusState$i) o1).d();
                    o1 = ((api.N0.PlusState$i) o1).c();
                    o1 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o1);
                    o17 = o1;
                    o17 = bridge.Runtime.cast(o17, api.java.lang.String.class);
                    o1 = api.I2.AboutLicenseViewModel$d$d$e.$allocate();
                    o10 = o1;
                    o16 = o2;
                    ((api.I2.AboutLicenseViewModel$d$d$e) o10).$init(i11, i12, o13, o14, o15, o16, o17, o18, o19);
                case 42:
                    return o1;
                case 43:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** o(LN0/k;LN0/k;)Z */
    public static int o(Object self, Object old, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(old, arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = api.M0.PlusStateExtensions.d(old);
                    i2 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = api.M0.PlusStateExtensions.c(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i3 = api.M0.PlusStateExtensions.c(old);
                    if (i3 != 0) { block = 10; continue; }
                case 7:
                    iA1 = api.M0.PlusStateExtensions.d(old);
                    if (iA1 != 0) { block = 10; continue; }
                case 8:
                    iA1 = api.M0.PlusStateExtensions.c(arg2);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = i2;
                    block = 11; continue;
                case 10:
                    iA1 = i1;
                case 11:
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    i1 = i2;
                case 14:
                    return i1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.I2.AboutLicenseViewModel) self).bus;
        o1 = ((api.I2.AboutLicenseViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(LN0/f;)Ljava/lang/String; */
    public static Object p(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.N0.LicenseActivationState$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "activation success";
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.N0.LicenseActivationState$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "license blocked";
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.N0.LicenseActivationState$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "license expired";
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.N0.LicenseActivationState$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = "no available licenses";
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.N0.LicenseActivationState$c ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = "license maxed out";
                    block = 12; continue;
                case 10:
                    iA1 = (arg1 instanceof api.N0.LicenseActivationState$f ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = "unknown error occurred";
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(LK0/a$c;)V */
    public static void q(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AboutLicenseViewModel) self).bus;
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.m3.Bus$e) o0).d(event);
        event = ((api.I2.AboutLicenseViewModel) self).configurationLiveData;
        o0 = api.I2.AboutLicenseViewModel$d$b.a;
        ((api.androidx.lifecycle.MutableLiveData) event).setValue(o0);
        return;
    }

    /** r(LN0/l;)V */
    public static void r(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AboutLicenseViewModel) self).configurationLiveData;
                    o1 = ((api.N0.PlusStateChanged) event).a();
                    o1 = ((api.I2.AboutLicenseViewModel) self).n(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.N0.PlusStateChanged) event).b();
                    event = ((api.N0.PlusStateChanged) event).a();
                    iA1 = ((api.I2.AboutLicenseViewModel) self).o(o0, event);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    event = ((api.I2.AboutLicenseViewModel) self).reactivationLiveData;
                    o0 = api.e7.Unit.a;
                    ((api.androidx.lifecycle.MutableLiveData) event).postValue(o0);
                case 2:
                    return;
            }
        }
    }

    /** s(Z)V */
    public static void s(Object self, int resetCache) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.AboutLicenseViewModel) self).needShowCheckLicenseDialog;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    resetCache = 0;
                    oA1 = null;
                    ((api.I2.AboutLicenseViewModel) self).needShowCheckLicenseDialog = resetCache;
                    oA1 = ((api.I2.AboutLicenseViewModel) self).configurationLiveData;
                    o0 = api.I2.AboutLicenseViewModel$d$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).setValue(o0);
                    return;
                case 2:
                    o0 = ((api.I2.AboutLicenseViewModel) self).configurationLiveData;
                    o1 = api.I2.AboutLicenseViewModel$d$c.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
                    o0 = ((api.I2.AboutLicenseViewModel) self).singleThread;
                    o1 = api.I2.AboutLicenseViewModel$i.$allocate();
                    ((api.I2.AboutLicenseViewModel$i) o1).$init(self, resetCache);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AboutLicenseViewModel) self).singleThread;
        o1 = api.I2.AboutLicenseViewModel$j.$allocate();
        ((api.I2.AboutLicenseViewModel$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.I2.AboutLicenseViewModel) self).needShowCheckLicenseDialog = i0;
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.I2.AboutLicenseViewModel) self).needShowCheckLicenseDialog = i0;
        return;
    }
}
