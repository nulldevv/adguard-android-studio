package lowered.I2;

/** ApplySettingsViewModel.kt (I2.j) */
public final class ApplySettingsViewModel {
    /** Lj/a; */
    public Object applySettingsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lh/d; */
    public Object appsProvider;
    /** Lp0/a; */
    public Object localizationManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lg5/l; */
    public Object liveData;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/HashMap; */
    public Object categories;
    /** LC5/b; */
    public Object configurationHolder;

    /** <init>(Lj/a;LK0/a;Lh/d;Lp0/a;Ly/c;Lm3/N;)V */
    public static void initialize(Object self, Object applySettingsManager, Object plusManager, Object appsProvider, Object localizationManager, Object dnsFilteringManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "applySettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(applySettingsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.ApplySettingsViewModel) self).applySettingsManager = applySettingsManager;
        ((api.I2.ApplySettingsViewModel) self).plusManager = plusManager;
        ((api.I2.ApplySettingsViewModel) self).appsProvider = appsProvider;
        ((api.I2.ApplySettingsViewModel) self).localizationManager = localizationManager;
        ((api.I2.ApplySettingsViewModel) self).dnsFilteringManager = dnsFilteringManager;
        applySettingsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) applySettingsManager).$init();
        ((api.I2.ApplySettingsViewModel) self).liveData = applySettingsManager;
        applySettingsManager = "apply-settings-vm";
        applySettingsManager = ((api.m3.Threading) threading).b(applySettingsManager);
        ((api.I2.ApplySettingsViewModel) self).singleThread = applySettingsManager;
        applySettingsManager = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) applySettingsManager).$init();
        ((api.I2.ApplySettingsViewModel) self).categories = applySettingsManager;
        applySettingsManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        plusManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) applySettingsManager).$init(plusManager, iA3, plusManager);
        ((api.I2.ApplySettingsViewModel) self).configurationHolder = applySettingsManager;
        return;
    }

    /** a(LI2/j;Lj/b;LC5/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.I2.ApplySettingsViewModel) arg1).h(arg2, arg3);
        return;
    }

    /** b(LI2/j;)Lj/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.ApplySettingsViewModel) arg1).applySettingsManager;
        return arg1;
    }

    /** c(LI2/j;)Ljava/util/HashMap; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.ApplySettingsViewModel) arg1).categories;
        return arg1;
    }

    /** d(LI2/j;)LC5/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.ApplySettingsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** e(LI2/j;)Ly/c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.ApplySettingsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** f(LI2/j;LI2/j$f;Lj/b;Ly/c;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.ApplySettingsViewModel) arg1).m(arg2, arg3, arg4);
        return;
    }

    /** o(LI2/j;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void o(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.I2.ApplySettingsViewModel) arg1).n(arg2);
                    return;
            }
        }
    }

    /** g(Lj/b;LC5/b;)V */
    public static void g(Object self, Object dataToApply, Object stealthModeLevelHolder) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dataToApply";
        api.kotlin.jvm.internal.Intrinsics.g(dataToApply, o0);
        o0 = ((api.I2.ApplySettingsViewModel) self).singleThread;
        o1 = api.I2.ApplySettingsViewModel$h.$allocate();
        ((api.I2.ApplySettingsViewModel$h) o1).$init(self, dataToApply, stealthModeLevelHolder);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h(Lj/b;LC5/b;)V */
    public static void h(Object self, Object dataToApply, Object stealthModeLevelHolder) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.I2.ApplySettingsViewModel) self).r(dataToApply, stealthModeLevelHolder);
                    ((api.I2.ApplySettingsViewModel) self).i(dataToApply);
                    stealthModeLevelHolder = ((api.I2.ApplySettingsViewModel) self).applySettingsManager;
                    ((api.j.ApplySettingsManager) stealthModeLevelHolder).a(dataToApply);
                    dataToApply = ((api.j.DataToApply) dataToApply).d();
                    dataToApply = ((api.K0.PlusSettings) dataToApply).a();
                    if (dataToApply != null) { block = 2; continue; }
                case 1:
                    dataToApply = ((api.I2.ApplySettingsViewModel) self).liveData;
                    stealthModeLevelHolder = api.I2.ApplySettingsViewModel$e.a;
                    ((api.androidx.lifecycle.MutableLiveData) dataToApply).postValue(stealthModeLevelHolder);
                    return;
                case 2:
                    dataToApply = ((api.I2.ApplySettingsViewModel) self).plusManager;
                    iA2 = 3;
                    i0 = 0;
                    o0 = null;
                    dataToApply = api.K0.PlusManager$b.a(dataToApply, o0, o0, iA2, o0);
                    iA2 = (dataToApply instanceof api.N0.PlusState$d ? 1 : 0);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    iA2 = (dataToApply instanceof api.N0.PlusState$f ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    iA2 = (dataToApply instanceof api.N0.PlusState$i ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    iA2 = (dataToApply instanceof api.N0.PlusState$k ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    block = 21; continue;
                case 10:
                    iA2 = (dataToApply instanceof api.N0.PlusState$t ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    iA2 = (dataToApply instanceof api.N0.PlusState$j ? 1 : 0);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    iA2 = (dataToApply instanceof api.N0.PlusState$b ? 1 : 0);
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    iA2 = (dataToApply instanceof api.N0.PlusState$c ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    iA2 = (dataToApply instanceof api.N0.PlusState$a ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    iA2 = (dataToApply instanceof api.N0.PlusState$s ? 1 : 0);
                    if (iA2 == 0) { block = 22; continue; }
                case 21:
                    dataToApply = ((api.I2.ApplySettingsViewModel) self).liveData;
                    stealthModeLevelHolder = api.I2.ApplySettingsViewModel$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) dataToApply).postValue(stealthModeLevelHolder);
                    block = 30; continue;
                case 22:
                    iA2 = (dataToApply instanceof api.N0.PlusState$e ? 1 : 0);
                    if (iA2 == 0) { block = 24; continue; }
                case 23:
                    block = 29; continue;
                case 24:
                    iA2 = (dataToApply instanceof api.N0.PlusState$n ? 1 : 0);
                    if (iA2 == 0) { block = 26; continue; }
                case 25:
                    block = 29; continue;
                case 26:
                    iA2 = (dataToApply instanceof api.N0.PlusState$p ? 1 : 0);
                    if (iA2 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    iA1 = (dataToApply instanceof api.N0.PlusState$o ? 1 : 0);
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    dataToApply = ((api.I2.ApplySettingsViewModel) self).liveData;
                    stealthModeLevelHolder = api.I2.ApplySettingsViewModel$e.a;
                    ((api.androidx.lifecycle.MutableLiveData) dataToApply).postValue(stealthModeLevelHolder);
                case 30:
                    return;
            }
        }
    }

    /** i(Lj/b;)V */
    public static void i(Object self, Object dataToApply) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 50; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.I2.ApplySettingsViewModel$c.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o1).booleanValue();
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$i ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    if (i3 != 0) { block = 1; continue; }
                case 4:
                    o1 = ((api.j.DataToApply) dataToApply).d();
                    ((api.K0.PlusSettings) o1).b(o5);
                    block = 1; continue;
                case 5:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$e ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    if (i3 != 0) { block = 1; continue; }
                case 7:
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o1).s(o5);
                    block = 1; continue;
                case 8:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$d ? 1 : 0);
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    if (i3 != 0) { block = 1; continue; }
                case 10:
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o1).o(o5);
                    block = 1; continue;
                case 11:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$r ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    if (i3 != 0) { block = 1; continue; }
                case 13:
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o1).v(o5);
                    block = 1; continue;
                case 14:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$g ? 1 : 0);
                    if (i4 == 0) { block = 17; continue; }
                case 15:
                    if (i3 != 0) { block = 1; continue; }
                case 16:
                    o1 = ((api.j.DataToApply) dataToApply).b();
                    ((api.y.DnsSettings) o1).f(o5);
                    block = 1; continue;
                case 17:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$h ? 1 : 0);
                    if (i4 == 0) { block = 20; continue; }
                case 18:
                    if (i3 != 0) { block = 1; continue; }
                case 19:
                    o1 = ((api.j.DataToApply) dataToApply).b();
                    ((api.y.DnsSettings) o1).j(o5);
                    block = 1; continue;
                case 20:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$b ? 1 : 0);
                    if (i4 == 0) { block = 23; continue; }
                case 21:
                    if (i3 != 0) { block = 1; continue; }
                case 22:
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o1).m(o5);
                    block = 1; continue;
                case 23:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$a ? 1 : 0);
                    if (i4 == 0) { block = 26; continue; }
                case 24:
                    if (i3 != 0) { block = 1; continue; }
                case 25:
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o1).l(o5);
                    block = 1; continue;
                case 26:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$o ? 1 : 0);
                    if (i4 == 0) { block = 29; continue; }
                case 27:
                    if (i3 != 0) { block = 1; continue; }
                case 28:
                    o1 = ((api.j.DataToApply) dataToApply).b();
                    ((api.y.DnsSettings) o1).g(o5);
                    block = 1; continue;
                case 29:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$k ? 1 : 0);
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    o2 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o2).q(o1);
                    block = 1; continue;
                case 31:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$j ? 1 : 0);
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    o2 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o2).p(o1);
                    block = 1; continue;
                case 33:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$n ? 1 : 0);
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    o2 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o2).r(o1);
                    block = 1; continue;
                case 35:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$l ? 1 : 0);
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o2 = ((api.j.DataToApply) dataToApply).b();
                    ((api.y.DnsSettings) o2).h(o1);
                    block = 1; continue;
                case 37:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$m ? 1 : 0);
                    if (i4 == 0) { block = 39; continue; }
                case 38:
                    o2 = ((api.j.DataToApply) dataToApply).b();
                    ((api.y.DnsSettings) o2).i(o1);
                    block = 1; continue;
                case 39:
                    i4 = (o2 instanceof api.I2.ApplySettingsViewModel$c$q ? 1 : 0);
                    if (i4 == 0) { block = 44; continue; }
                case 40:
                    o1 = ((api.j.DataToApply) dataToApply).c();
                    if (i3 != 0) { block = 42; continue; }
                case 41:
                    o2 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o2).$init(o5);
                    block = 43; continue;
                case 42:
                    o3 = api.C5.OptionalHolder.$allocate();
                    o2 = bridge.Runtime.cast(o2, api.I2.ApplySettingsViewModel$c$q.class);
                    o2 = ((api.I2.ApplySettingsViewModel$c$q) o2).b();
                    ((api.C5.OptionalHolder) o3).$init(o2);
                    o2 = o3;
                case 43:
                    ((api.D.FilteringSettings) o1).u(o2);
                    block = 1; continue;
                case 44:
                    i3 = (o2 instanceof api.I2.ApplySettingsViewModel$c$c ? 1 : 0);
                    if (i3 == 0) { block = 46; continue; }
                case 45:
                    o2 = ((api.j.DataToApply) dataToApply).c();
                    ((api.D.FilteringSettings) o2).n(o1);
                    block = 1; continue;
                case 46:
                    i3 = (o2 instanceof api.I2.ApplySettingsViewModel$c$f ? 1 : 0);
                    if (i3 == 0) { block = 48; continue; }
                case 47:
                    o2 = ((api.j.DataToApply) dataToApply).a();
                    ((api.x.DistributionSettings) o2).i(o1);
                    block = 1; continue;
                case 48:
                    i2 = (o2 instanceof api.I2.ApplySettingsViewModel$c$p ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 49:
                    o2 = ((api.j.DataToApply) dataToApply).a();
                    ((api.x.DistributionSettings) o2).j(o1);
                    block = 1; continue;
                case 50:
                    return;
            }
        }
    }

    /** j(Ljava/util/List;)Ljava/util/List; */
    public static Object j(Object self, Object packageNames) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ApplySettingsViewModel) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h.AppsProvider$d.class);
                    o3 = ((api.h.AppsProvider$d) o1).b();
                    o1 = ((api.h.AppsProvider$d) o1).a();
                    o1 = api.e7.Tuples$t.a(o3, o1);
                    o3 = ((api.e7.Tuples$n) o1).c();
                    o1 = ((api.e7.Tuples$n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    packageNames = ((api.java.lang.Iterable) packageNames).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) packageNames).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) packageNames).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = ((api.java.util.Map) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** k(Ljava/util/Collection;)Ljava/util/List; */
    public static Object k(Object self, Object filters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(filters, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    filters = ((api.java.lang.Iterable) filters).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) filters).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) filters).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    o2 = ((api.I2.ApplySettingsViewModel) self).localizationManager;
                    i3 = ((api.p1.FilterWithMeta) o1).b();
                    o2 = ((api.p0.LocalizationManager) o2).P0(i3);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.q1.LocalizationInfo) o2).b();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.p1.FilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o1).getName();
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** l()Lg5/l; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ApplySettingsViewModel) self).liveData;
        return o0;
    }

    /** m(LI2/j$f;Lj/b;Ly/c;)V */
    public static void m(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j.DataToApply) arg2).d();
                    o0 = ((api.K0.PlusSettings) o0).a();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.I2.ApplySettingsViewModel$c$i.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$i) o2).$init(o0);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.I2.ApplySettingsViewModel$f) arg1).C(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).h();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = api.I2.ApplySettingsViewModel$c$e.$allocate();
                    o3 = ((api.java.util.Map) o0).keySet();
                    o3 = ((api.I2.ApplySettingsViewModel) self).k(o3);
                    ((api.I2.ApplySettingsViewModel$c$e) o2).$init(o0, o3);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    ((api.I2.ApplySettingsViewModel$f) arg1).x(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).f();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ApplySettingsViewModel$c$k.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$k) o2).$init(i0);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = ((api.I2.ApplySettingsViewModel$c) o2).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.I2.ApplySettingsViewModel$f) arg1).E(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).d();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = api.I2.ApplySettingsViewModel$c$d.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$d) o2).$init(o0);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 12; continue;
                case 11:
                    o2 = o1;
                case 12:
                    ((api.I2.ApplySettingsViewModel$f) arg1).w(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).e();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ApplySettingsViewModel$c$j.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$j) o2).$init(i0);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = ((api.I2.ApplySettingsViewModel$c) o2).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 15; continue;
                case 14:
                    o2 = o1;
                case 15:
                    ((api.I2.ApplySettingsViewModel$f) arg1).D(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).k();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o2 = api.I2.ApplySettingsViewModel$c$r.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$r) o2).$init(o0);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 18; continue;
                case 17:
                    o2 = o1;
                case 18:
                    ((api.I2.ApplySettingsViewModel$f) arg1).K(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).g();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.ApplySettingsViewModel$c$n.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$n) o2).$init(i0);
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = ((api.I2.ApplySettingsViewModel$c) o2).a();
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 21; continue;
                case 20:
                    o2 = o1;
                case 21:
                    ((api.I2.ApplySettingsViewModel$f) arg1).H(o2);
                    o0 = ((api.j.DataToApply) arg2).c();
                    o0 = ((api.D.FilteringSettings) o0).j();
                    if (o0 == null) { block = 26; continue; }
                case 22:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.StealthModeLevel.class);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o2 = api.I2.ApplySettingsViewModel$c$q.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$q) o2).$init(o0);
                    block = 25; continue;
                case 24:
                    o2 = api.I2.ApplySettingsViewModel$c$q.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$q) o2).$init(o1);
                case 25:
                    o0 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o3 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o0).put(o2, o3);
                    block = 27; continue;
                case 26:
                    o2 = o1;
                case 27:
                    ((api.I2.ApplySettingsViewModel$f) arg1).J(o2);
                    o0 = ((api.j.DataToApply) arg2).b();
                    o0 = ((api.y.DnsSettings) o0).b();
                    if (o0 == null) { block = 35; continue; }
                case 28:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I3.DnsServer.class);
                    if (o0 == null) { block = 32; continue; }
                case 29:
                    arg3 = ((api.y.DnsFilteringManager) arg3).P9(o0);
                    if (arg3 == null) { block = 31; continue; }
                case 30:
                    o2 = api.I2.ApplySettingsViewModel$c$o.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$o) o2).$init(o0, arg3);
                    block = 33; continue;
                case 31:
                    o2 = o1;
                    block = 33; continue;
                case 32:
                    o2 = api.I2.ApplySettingsViewModel$c$o.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$o) o2).$init(o1, o1);
                case 33:
                    if (o2 == null) { block = 35; continue; }
                case 34:
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o2, o0);
                    block = 36; continue;
                case 35:
                    o2 = o1;
                case 36:
                    ((api.I2.ApplySettingsViewModel$f) arg1).A(o2);
                    arg3 = ((api.j.DataToApply) arg2).b();
                    arg3 = ((api.y.DnsSettings) arg3).a();
                    if (arg3 == null) { block = 38; continue; }
                case 37:
                    o0 = api.I2.ApplySettingsViewModel$c$g.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$g) o0).$init(arg3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 39; continue;
                case 38:
                    o0 = o1;
                case 39:
                    ((api.I2.ApplySettingsViewModel$f) arg1).z(o0);
                    arg3 = ((api.j.DataToApply) arg2).b();
                    arg3 = ((api.y.DnsSettings) arg3).c();
                    if (arg3 == null) { block = 41; continue; }
                case 40:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.ApplySettingsViewModel$c$l.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$l) o0).$init(iA3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = ((api.I2.ApplySettingsViewModel$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 42; continue;
                case 41:
                    o0 = o1;
                case 42:
                    ((api.I2.ApplySettingsViewModel$f) arg1).F(o0);
                    arg3 = ((api.j.DataToApply) arg2).b();
                    arg3 = ((api.y.DnsSettings) arg3).e();
                    if (arg3 == null) { block = 44; continue; }
                case 43:
                    o0 = api.I2.ApplySettingsViewModel$c$h.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$h) o0).$init(arg3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 45; continue;
                case 44:
                    o0 = o1;
                case 45:
                    ((api.I2.ApplySettingsViewModel$f) arg1).B(o0);
                    arg3 = ((api.j.DataToApply) arg2).b();
                    arg3 = ((api.y.DnsSettings) arg3).d();
                    if (arg3 == null) { block = 47; continue; }
                case 46:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.ApplySettingsViewModel$c$m.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$m) o0).$init(iA3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = ((api.I2.ApplySettingsViewModel$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 48; continue;
                case 47:
                    o0 = o1;
                case 48:
                    ((api.I2.ApplySettingsViewModel$f) arg1).G(o0);
                    arg3 = ((api.j.DataToApply) arg2).c();
                    arg3 = ((api.D.FilteringSettings) arg3).b();
                    if (arg3 == null) { block = 50; continue; }
                case 49:
                    o0 = api.I2.ApplySettingsViewModel$c$b.$allocate();
                    o2 = ((api.I2.ApplySettingsViewModel) self).j(arg3);
                    ((api.I2.ApplySettingsViewModel$c$b) o0).$init(arg3, o2);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 51; continue;
                case 50:
                    o0 = o1;
                case 51:
                    ((api.I2.ApplySettingsViewModel$f) arg1).u(o0);
                    arg3 = ((api.j.DataToApply) arg2).c();
                    arg3 = ((api.D.FilteringSettings) arg3).a();
                    if (arg3 == null) { block = 53; continue; }
                case 52:
                    o0 = api.I2.ApplySettingsViewModel$c$a.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$a) o0).$init(arg3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 54; continue;
                case 53:
                    o0 = o1;
                case 54:
                    ((api.I2.ApplySettingsViewModel$f) arg1).t(o0);
                    arg3 = ((api.j.DataToApply) arg2).c();
                    arg3 = ((api.D.FilteringSettings) arg3).c();
                    if (arg3 == null) { block = 56; continue; }
                case 55:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.ApplySettingsViewModel$c$c.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$c) o0).$init(iA3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = ((api.I2.ApplySettingsViewModel$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 57; continue;
                case 56:
                    o0 = o1;
                case 57:
                    ((api.I2.ApplySettingsViewModel$f) arg1).v(o0);
                    arg3 = ((api.j.DataToApply) arg2).a();
                    arg3 = ((api.x.DistributionSettings) arg3).d();
                    if (arg3 == null) { block = 59; continue; }
                case 58:
                    iA3 = ((api.java.lang.Boolean) arg3).booleanValue();
                    o0 = api.I2.ApplySettingsViewModel$c$f.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$f) o0).$init(iA3);
                    arg3 = ((api.I2.ApplySettingsViewModel) self).categories;
                    o2 = ((api.I2.ApplySettingsViewModel$c) o0).a();
                    ((api.java.util.Map) arg3).put(o0, o2);
                    block = 60; continue;
                case 59:
                    o0 = o1;
                case 60:
                    ((api.I2.ApplySettingsViewModel$f) arg1).y(o0);
                    arg2 = ((api.j.DataToApply) arg2).a();
                    arg2 = ((api.x.DistributionSettings) arg2).e();
                    if (arg2 == null) { block = 62; continue; }
                case 61:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    o1 = api.I2.ApplySettingsViewModel$c$p.$allocate();
                    ((api.I2.ApplySettingsViewModel$c$p) o1).$init(iA2);
                    arg2 = ((api.I2.ApplySettingsViewModel) self).categories;
                    arg3 = ((api.I2.ApplySettingsViewModel$c) o1).a();
                    ((api.java.util.Map) arg2).put(o1, arg3);
                case 62:
                    ((api.I2.ApplySettingsViewModel$f) arg1).I(o1);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object json) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ApplySettingsViewModel) self).singleThread;
        o1 = api.I2.ApplySettingsViewModel$i.$allocate();
        ((api.I2.ApplySettingsViewModel$i) o1).$init(json, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(LI2/j$c;)Z */
    public static int p(Object self, Object setting) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "setting";
        api.kotlin.jvm.internal.Intrinsics.g(setting, o0);
        o0 = ((api.I2.ApplySettingsViewModel) self).singleThread;
        o1 = api.I2.ApplySettingsViewModel$j.$allocate();
        ((api.I2.ApplySettingsViewModel$j) o1).$init(self, setting);
        setting = api.m3.WorkExecutor$Q.a(o0, o1);
        setting = ((api.m3.Future) setting).c();
        setting = bridge.Runtime.cast(setting, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) setting).booleanValue();
        return iA1;
    }

    /** q(LI2/j$c;Z)V */
    public static void q(Object self, Object setting, int checked) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "setting";
        api.kotlin.jvm.internal.Intrinsics.g(setting, o0);
        oA2 = api.java.lang.Boolean.valueOf(checked);
        o0 = ((api.I2.ApplySettingsViewModel) self).categories;
        ((api.java.util.Map) o0).put(setting, oA2);
        return;
    }

    /** r(Lj/b;LC5/b;)V */
    public static void r(Object self, Object dataToApply, Object stealthModeLevelHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (stealthModeLevelHolder != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    stealthModeLevelHolder = ((api.C5.OptionalHolder) stealthModeLevelHolder).a();
                    stealthModeLevelHolder = bridge.Runtime.cast(stealthModeLevelHolder, api.com.adguard.android.management.filtering.StealthModeLevel.class);
                    if (stealthModeLevelHolder != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.I2.ApplySettingsViewModel$g.a;
                    i1 = ((api.java.lang.Enum) stealthModeLevelHolder).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = -1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    dataToApply = ((api.j.DataToApply) dataToApply).c();
                    o0 = api.java.lang.Boolean.FALSE;
                    ((api.D.FilteringSettings) dataToApply).t(o0);
                    block = 7; continue;
                case 6:
                    dataToApply = ((api.j.DataToApply) dataToApply).c();
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.D.FilteringSettings) dataToApply).t(o0);
                case 7:
                    dataToApply = ((api.I2.ApplySettingsViewModel) self).categories;
                    o0 = api.I2.ApplySettingsViewModel$k.e;
                    dataToApply = api.x3.MapExtensions.a(dataToApply, o0);
                    if (dataToApply == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Map$Entry) dataToApply).getKey();
                    o1 = "null cannot be cast to non-null type com.adguard.android.ui.viewmodel.ApplySettingsViewModel.Setting.TrackingProtectionLevel";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.I2.ApplySettingsViewModel$c$q.class);
                    ((api.I2.ApplySettingsViewModel$c$q) o0).c(stealthModeLevelHolder);
                    stealthModeLevelHolder = ((api.I2.ApplySettingsViewModel) self).categories;
                    dataToApply = ((api.java.util.Map$Entry) dataToApply).getKey();
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) stealthModeLevelHolder).put(dataToApply, o0);
                case 9:
                    return;
            }
        }
    }
}
