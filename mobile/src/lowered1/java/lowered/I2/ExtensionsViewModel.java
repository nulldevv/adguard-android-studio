package lowered.I2;

/** ExtensionsViewModel.kt (I2.w) */
public final class ExtensionsViewModel {
    /** LK0/a; */
    public Object plusManager;
    /** LC/d; */
    public Object extensionsManager;
    /** LF5/f; */
    public Object localization;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;
    /** Ljava/lang/Boolean; */
    public Object extensionReinstallFailed;

    /** <init>(LK0/a;LC/d;LF5/f;Lo2/r;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V */
    public static void initialize(Object self, Object plusManager, Object extensionsManager, Object localization, Object catalog, Object bus, Object eventsManager, Object store, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o7 = self;
        o8 = plusManager;
        o9 = extensionsManager;
        o10 = localization;
        o11 = bus;
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(extensionsManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "catalog";
        o5 = catalog;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "eventsManager";
        o1 = eventsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "store";
        o3 = store;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "threading";
        o6 = threading;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o4 = "extensions-view-model";
        o0 = self;
        o2 = bus;
        ((api.I2.CatalogViewModel) o0).$init$2(o1, o2, o3, o4, o5, o6);
        ((api.I2.ExtensionsViewModel) o7).plusManager = o8;
        ((api.I2.ExtensionsViewModel) o7).extensionsManager = o9;
        ((api.I2.ExtensionsViewModel) o7).localization = o10;
        ((api.I2.ExtensionsViewModel) o7).bus = o11;
        o0 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o0).$init();
        ((api.I2.ExtensionsViewModel) o7).configurationLiveData = o0;
        o0 = api.C5.OptionalHolder.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        ((api.I2.ExtensionsViewModel) o7).configurationHolder = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.I2.ExtensionsViewModel) o7).subscriptions = o0;
        o1 = api.I2.ExtensionsViewModel$a.$allocate();
        ((api.I2.ExtensionsViewModel$a) o1).$init(self);
        o2 = api.C.ExtensionsManager$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 1;
        i5 = 1;
        plusManager = bus;
        extensionsManager = o2;
        iA3 = i3;
        iA4 = i4;
        iA5 = i5;
        eventsManager = o1;
        o1 = ((api.m3.Bus$e) plusManager).b(extensionsManager, iA3, iA4, iA5, eventsManager);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** g(LI2/w;)Lm3/e; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionsViewModel) arg1).bus;
        return arg1;
    }

    /** h(LI2/w;)LC/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionsViewModel) arg1).extensionsManager;
        return arg1;
    }

    /** i(LI2/w;LC/d$b;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ExtensionsViewModel) arg1).o(arg2);
        return;
    }

    /** j(LI2/w;Ljava/lang/Boolean;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ExtensionsViewModel) arg1).extensionReinstallFailed = arg2;
        return;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object updated) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updated";
                    api.kotlin.jvm.internal.Intrinsics.g(updated, o0);
                    o0 = ((api.I2.ExtensionsViewModel) self).extensionsManager;
                    o2 = ((api.C.d) o0).U8();
                    o0 = ((api.I2.ExtensionsViewModel) self).extensionsManager;
                    o0 = ((api.C.d) o0).I7();
                    o8 = ((api.I2.ExtensionsViewModel) self).configurationHolder;
                    o1 = ((api.I2.ExtensionsViewModel) self).extensionsManager;
                    i3 = ((api.C.d) o1).V0();
                    o1 = ((api.I2.ExtensionsViewModel) self).plusManager;
                    i4 = 0;
                    o4 = null;
                    i5 = 3;
                    o1 = api.K0.PlusManager$b.a(o1, o4, o4, i5, o4);
                    i4 = api.M0.PlusStateExtensions.a(o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o5 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.C.Extension.class);
                    o7 = ((api.C.Extension) o6).d();
                    o9 = ((api.I2.ExtensionsViewModel) self).localization;
                    o7 = ((api.C.ExtensionMeta) o7).g(o9);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    o6 = ((api.C.Extension) o6).d();
                    o7 = ((api.C.ExtensionMeta) o6).getName();
                case 4:
                    if (o7 == null) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o7);
                    block = 1; continue;
                case 6:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.C.Extension.class);
                    o7 = ((api.C.Extension) o6).d();
                    o9 = ((api.I2.ExtensionsViewModel) self).localization;
                    o7 = ((api.C.ExtensionMeta) o7).g(o9);
                    if (o7 != null) { block = 10; continue; }
                case 9:
                    o6 = ((api.C.Extension) o6).d();
                    o7 = ((api.C.ExtensionMeta) o6).getName();
                case 10:
                    if (o7 == null) { block = 7; continue; }
                case 11:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 7; continue;
                case 12:
                    o0 = api.f7.q.d1(o5);
                    o5 = api.f7.q.D0(o1, o0);
                    o0 = ((api.I2.ExtensionsViewModel) self).extensionReinstallFailed;
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 14:
                    i6 = i0;
                    block = 16; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 16:
                    o7 = ((api.o2.CatalogSupplyUpdated) updated).b();
                    updated = api.I2.ExtensionsViewModel$b.$allocate();
                    o1 = updated;
                    ((api.I2.ExtensionsViewModel$b) o1).$init(o2, i3, i4, o5, i6, o7);
                    ((api.C5.OptionalHolder) o8).e(updated);
                    updated = ((api.I2.ExtensionsViewModel) self).configurationLiveData;
                    o0 = ((api.I2.ExtensionsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) updated).postValue(o0);
                    return;
            }
        }
    }

    /** k(LC/a;)V */
    public static void k(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$c.$allocate();
        ((api.I2.ExtensionsViewModel$c) o1).$init(self, extension);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Ljava/lang/String;)Z */
    public static int l(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$d.$allocate();
        ((api.I2.ExtensionsViewModel$d) o1).$init(self, name);
        name = api.m3.WorkExecutor$Q.a(o0, o1);
        name = ((api.m3.Future) name).c();
        name = bridge.Runtime.cast(name, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) name).booleanValue();
        return iA1;
    }

    /** m()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ExtensionsViewModel) self).configurationLiveData;
        return o0;
    }

    /** n()Lm3/L; */
    public static Object getSingleThread(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.CatalogViewModel) self).getSupply();
        o0 = ((api.o2.CatalogSupply) o0).getSingleThread();
        return o0;
    }

    /** o(LC/d$b;)V */
    public static void o(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$e.$allocate();
        ((api.I2.ExtensionsViewModel$e) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.I2.ExtensionsViewModel) self).bus;
        o1 = ((api.I2.ExtensionsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        ((api.I2.CatalogViewModel) self).onCleared();
        return;
    }

    /** p(LC/a;)V */
    public static void p(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$f.$allocate();
        ((api.I2.ExtensionsViewModel$f) o1).$init(self, extension);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$g.$allocate();
        ((api.I2.ExtensionsViewModel$g) o1).$init(self, url);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(LC/a;)I */
    public static int r(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$h.$allocate();
        ((api.I2.ExtensionsViewModel$h) o1).$init(self, extension);
        extension = api.m3.WorkExecutor$Q.a(o0, o1);
        extension = ((api.m3.Future) extension).c();
        extension = bridge.Runtime.cast(extension, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) extension).intValue();
        return iA1;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$i.$allocate();
        ((api.I2.ExtensionsViewModel$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(LC/a;I)V */
    public static void t(Object self, Object extension, int idx) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$j.$allocate();
        ((api.I2.ExtensionsViewModel$j) o1).$init(self, extension, idx);
        extension = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) extension).c();
        return;
    }

    /** u(Z)V */
    public static void u(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ExtensionsViewModel) self).getSingleThread();
        o1 = api.I2.ExtensionsViewModel$k.$allocate();
        ((api.I2.ExtensionsViewModel$k) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
