package lowered.I2;

/** ExtensionDetailsViewModel.kt (I2.u) */
public final class ExtensionDetailsViewModel {
    /** LC/d; */
    public Object extensionsManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(LC/d;LK0/a;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object extensionsManager, Object plusManager, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(extensionsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.ExtensionDetailsViewModel) self).extensionsManager = extensionsManager;
        ((api.I2.ExtensionDetailsViewModel) self).plusManager = plusManager;
        ((api.I2.ExtensionDetailsViewModel) self).bus = bus;
        extensionsManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) extensionsManager).$init();
        ((api.I2.ExtensionDetailsViewModel) self).configurationLiveData = extensionsManager;
        extensionsManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        plusManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) extensionsManager).$init(plusManager, iA3, plusManager);
        ((api.I2.ExtensionDetailsViewModel) self).configurationHolder = extensionsManager;
        extensionsManager = "extension-details-view-model";
        extensionsManager = ((api.m3.Threading) threading).b(extensionsManager);
        ((api.I2.ExtensionDetailsViewModel) self).singleThread = extensionsManager;
        return;
    }

    /** a(LI2/u;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionDetailsViewModel) arg1).bus;
        return arg1;
    }

    /** b(LI2/u;)LC/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionDetailsViewModel) arg1).extensionsManager;
        return arg1;
    }

    /** c(LI2/u;LC/a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ExtensionDetailsViewModel) arg1).f(arg2);
        return;
    }

    /** d(LI2/u;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ExtensionDetailsViewModel) arg1).h(arg2);
        return;
    }

    /** e()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ExtensionDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** f(LC/a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.C.Extension) arg1).d();
                    arg1 = ((api.C.ExtensionMeta) arg1).getName();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.I2.ExtensionDetailsViewModel) self).h(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.I2.ExtensionDetailsViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) arg1).d();
                    arg1 = ((api.I2.ExtensionDetailsViewModel) self).configurationLiveData;
                    o0 = ((api.I2.ExtensionDetailsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                case 3:
                    return;
            }
        }
    }

    /** g(Ljava/lang/String;)V */
    public static void g(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = ((api.I2.ExtensionDetailsViewModel) self).singleThread;
        o1 = api.I2.ExtensionDetailsViewModel$c.$allocate();
        ((api.I2.ExtensionDetailsViewModel$c) o1).$init(self, name);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ExtensionDetailsViewModel) self).extensionsManager;
                    o0 = ((api.C.d) o0).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    o3 = ((api.C.Extension) o3).d();
                    o3 = ((api.C.ExtensionMeta) o3).getName();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, name);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    name = ((api.I2.ExtensionDetailsViewModel) self).extensionsManager;
                    iA1 = ((api.C.d) name).V0();
                    o0 = api.I2.ExtensionDetailsViewModel$a.$allocate();
                    o3 = ((api.I2.ExtensionDetailsViewModel) self).plusManager;
                    i4 = 3;
                    o2 = api.K0.PlusManager$b.a(o3, o2, o2, i4, o2);
                    i2 = api.M0.PlusStateExtensions.a(o2);
                    o3 = api.X4.ViewColorStrategyExtensions.j(iA1);
                    ((api.I2.ExtensionDetailsViewModel$a) o0).$init(o1, i2, iA1, o3);
                    name = ((api.I2.ExtensionDetailsViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) name).e(o0);
                    name = ((api.I2.ExtensionDetailsViewModel) self).configurationLiveData;
                    o0 = ((api.I2.ExtensionDetailsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) name).postValue(o0);
                    return;
                case 7:
                    name = ((api.I2.ExtensionDetailsViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) name).d();
                    name = ((api.I2.ExtensionDetailsViewModel) self).configurationLiveData;
                    o0 = ((api.I2.ExtensionDetailsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) name).postValue(o0);
                    return;
            }
        }
    }

    /** i(LC/a;)V */
    public static void i(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionDetailsViewModel) self).singleThread;
        o1 = api.I2.ExtensionDetailsViewModel$d.$allocate();
        ((api.I2.ExtensionDetailsViewModel$d) o1).$init(self, extension);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(LC/a;)V */
    public static void j(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionDetailsViewModel) self).singleThread;
        o1 = api.I2.ExtensionDetailsViewModel$e.$allocate();
        ((api.I2.ExtensionDetailsViewModel$e) o1).$init(self, extension);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(LC/a;Z)V */
    public static void k(Object self, Object extension, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionDetailsViewModel) self).singleThread;
        o1 = api.I2.ExtensionDetailsViewModel$f.$allocate();
        ((api.I2.ExtensionDetailsViewModel$f) o1).$init(self, extension, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(LC/a;)V */
    public static void l(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.I2.ExtensionDetailsViewModel) self).singleThread;
        o1 = api.I2.ExtensionDetailsViewModel$g.$allocate();
        ((api.I2.ExtensionDetailsViewModel$g) o1).$init(self, extension);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
