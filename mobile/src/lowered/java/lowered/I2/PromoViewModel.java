package lowered.I2;

/** PromoViewModel.kt (I2.T) */
public final class PromoViewModel {
    /** LD1/h; */
    public Object links;
    /** LK0/a; */
    public Object plusManager;
    /** La1/a; */
    public Object settingsManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lm3/e; */
    public Object bus;
    /** LR0/c; */
    public Object promotionManager;
    /** Lm3/N; */
    public Object threading;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** Lg5/l; */
    public Object promotionConfigurationLiveData;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    public boolean needShowCheckLicenseDialog;
    /** LC5/b; */
    public Object promotionConfigurationHolder;

    /** <init>(LD1/h;LK0/a;La1/a;Lj1/c;Lm3/e;LR0/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object plusManager, Object settingsManager, Object uiSettingsManager, Object bus, Object promotionManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "promotionManager";
        api.kotlin.jvm.internal.Intrinsics.g(promotionManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.PromoViewModel) self).links = links;
        ((api.I2.PromoViewModel) self).plusManager = plusManager;
        ((api.I2.PromoViewModel) self).settingsManager = settingsManager;
        ((api.I2.PromoViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.I2.PromoViewModel) self).bus = bus;
        ((api.I2.PromoViewModel) self).promotionManager = promotionManager;
        ((api.I2.PromoViewModel) self).threading = threading;
        links = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) links).$init();
        ((api.I2.PromoViewModel) self).configurationLiveData = links;
        links = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) links).$init();
        ((api.I2.PromoViewModel) self).promotionConfigurationLiveData = links;
        links = "promo";
        links = ((api.m3.Threading) threading).b(links);
        ((api.I2.PromoViewModel) self).singleThread = links;
        links = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) links).$init();
        ((api.I2.PromoViewModel) self).subscriptions = links;
        plusManager = api.C5.OptionalHolder.$allocate();
        iA3 = 0;
        settingsManager = null;
        iA4 = 1;
        ((api.C5.OptionalHolder) plusManager).$init(settingsManager, iA4, settingsManager);
        ((api.I2.PromoViewModel) self).promotionConfigurationHolder = plusManager;
        o5 = api.I2.PromoViewModel$a.$allocate();
        ((api.I2.PromoViewModel$a) o5).$init(self);
        plusManager = api.N0.PlusStateChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(plusManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        plusManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(plusManager);
        return;
    }

    /** c(LI2/T;)LK0/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.PromoViewModel) arg1).plusManager;
        return arg1;
    }

    /** d(LI2/T;)LC5/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.PromoViewModel) arg1).promotionConfigurationHolder;
        return arg1;
    }

    /** e(LI2/T;)LR0/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.PromoViewModel) arg1).promotionManager;
        return arg1;
    }

    /** f(LI2/T;)Lm3/L; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.PromoViewModel) arg1).singleThread;
        return arg1;
    }

    /** g(LI2/T;)Lj1/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.PromoViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** h(LI2/T;LN0/l;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.I2.PromoViewModel) arg1).p(arg2);
        return;
    }

    /** i(LI2/T;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.I2.PromoViewModel) arg1).q();
        return;
    }

    /** j(LI2/T;)V */
    public static void j(Object arg1) throws Throwable {
        ((api.I2.PromoViewModel) arg1).r();
        return;
    }

    /** p(LN0/l;)V */
    public static void p(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.I2.PromoViewModel) self).singleThread;
        o0 = api.I2.PromoViewModel$h.$allocate();
        ((api.I2.PromoViewModel$h) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.PromoViewModel) self).promotionConfigurationLiveData;
        o1 = ((api.I2.PromoViewModel) self).promotionConfigurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.PromoViewModel) self).plusManager;
                    o1 = api.K0.PlusManager$a$b$a.a;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o6 = api.K0.PlusManager$b.a(o0, o1, o3, i2, o3);
                    i0 = (o6 instanceof api.N0.PlusState$t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i0 = (o6 instanceof api.N0.PlusState$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = (o6 instanceof api.N0.PlusState$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = (o6 instanceof api.N0.PlusState$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = (o6 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = api.I2.PromoViewModel$d.FreeTrialUnavailable;
                case 10:
                    o5 = o0;
                    block = 35; continue;
                case 11:
                    i0 = (o6 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.I2.PromoViewModel$d.ExpiredLicenseOrSubscription;
                    block = 10; continue;
                case 13:
                    i0 = (o6 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = (o6 instanceof api.N0.PlusState$d ? 1 : 0);
                    if (i1 == 0) { block = 23; continue; }
                case 16:
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o3 = o6;
                    o3 = bridge.Runtime.cast(o3, api.N0.PlusState$k.class);
                case 18:
                    if (o3 == null) { block = 22; continue; }
                case 19:
                    o0 = ((api.N0.PlusState$k) o3).a();
                    if (o0 == null) { block = 22; continue; }
                case 20:
                    o0 = ((api.L0.ExtTrialInfo) o0).a();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.I2.PromoViewModel$d.FreeTrialAvailable;
                    block = 10; continue;
                case 22:
                    o0 = api.I2.PromoViewModel$d.FreeTrialUnavailable;
                    block = 10; continue;
                case 23:
                    i0 = (o6 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i0 = (o6 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.I2.PromoViewModel$d.Trial;
                    block = 10; continue;
                case 27:
                    i0 = (o6 instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    block = 34; continue;
                case 29:
                    i0 = (o6 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    block = 34; continue;
                case 31:
                    i0 = (o6 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    i0 = (o6 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 34:
                    o0 = api.I2.PromoViewModel$d.Paid;
                    block = 10; continue;
                case 35:
                    o0 = api.g.PlusStateExtensions.a(o6);
                    o1 = ((api.I2.PromoViewModel) self).links;
                    o2 = ((api.I2.PromoViewModel) self).settingsManager;
                    o2 = ((api.a1.SettingsManager) o2).getApplicationId();
                    o3 = ((api.I2.PromoViewModel) self).settingsManager;
                    i3 = ((api.a1.SettingsManager) o3).P3();
                    o7 = ((api.D1.Links) o1).F(o0, o2, i3);
                    o0 = ((api.I2.PromoViewModel) self).links;
                    o1 = ((api.I2.PromoViewModel) self).settingsManager;
                    o1 = ((api.a1.SettingsManager) o1).getApplicationId();
                    o2 = "promo";
                    o8 = ((api.D1.Links) o0).r(o1, o2);
                    o0 = ((api.I2.PromoViewModel) self).links;
                    o9 = ((api.D1.Links) o0).C();
                    o0 = ((api.I2.PromoViewModel) self).links;
                    o1 = ((api.I2.PromoViewModel) self).settingsManager;
                    o1 = ((api.a1.SettingsManager) o1).getApplicationId();
                    o10 = ((api.D1.Links) o0).M(o1, o2);
                    o0 = ((api.I2.PromoViewModel) self).links;
                    o11 = ((api.D1.Links) o0).f();
                    o0 = api.I2.PromoViewModel$b$a.$allocate();
                    o4 = o0;
                    ((api.I2.PromoViewModel$b$a) o4).$init(o5, o6, o7, o8, o9, o10, o11);
                    o1 = ((api.I2.PromoViewModel) self).configurationLiveData;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
                case 36:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Ljava/lang/String;)LN0/f; */
    public static Object k(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = ((api.I2.PromoViewModel) self).singleThread;
        o1 = api.I2.PromoViewModel$e.$allocate();
        ((api.I2.PromoViewModel$e) o1).$init(self, key);
        key = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        key = bridge.Runtime.cast(key, api.N0.LicenseActivationState.class);
        return key;
    }

    /** l(Lw2/b;)LN0/c; */
    public static Object l(Object self, Object strategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.Intrinsics.g(strategy, o0);
        o0 = ((api.I2.PromoViewModel) self).singleThread;
        o1 = api.I2.PromoViewModel$f.$allocate();
        ((api.I2.PromoViewModel$f) o1).$init(self, strategy);
        strategy = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        strategy = bridge.Runtime.cast(strategy, api.N0.CheckLicenseActivationState.class);
        return strategy;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.PromoViewModel) self).singleThread;
        o1 = api.I2.PromoViewModel$g.$allocate();
        ((api.I2.PromoViewModel$g) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.PromoViewModel) self).configurationLiveData;
        return o0;
    }

    /** o()Lg5/l; */
    public static Object getPromotionConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.PromoViewModel) self).promotionConfigurationLiveData;
        return o0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.I2.PromoViewModel) self).bus;
        o1 = ((api.I2.PromoViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.PromoViewModel) self).needShowCheckLicenseDialog;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.I2.PromoViewModel) self).needShowCheckLicenseDialog = i0;
                    o0 = ((api.I2.PromoViewModel) self).configurationLiveData;
                    o1 = api.I2.PromoViewModel$b$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
                    return;
                case 2:
                    o0 = ((api.I2.PromoViewModel) self).singleThread;
                    o1 = api.I2.PromoViewModel$i.$allocate();
                    ((api.I2.PromoViewModel$i) o1).$init(self);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.PromoViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.PromoViewModel$j.$allocate();
        ((api.I2.PromoViewModel$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.I2.PromoViewModel) self).needShowCheckLicenseDialog = i0;
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.PromoViewModel) self).singleThread;
        o1 = api.I2.PromoViewModel$k.$allocate();
        ((api.I2.PromoViewModel$k) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
