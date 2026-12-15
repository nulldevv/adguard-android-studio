package lowered.M5;

/** UiStateViewModel.kt (M5.b) */
public abstract class UiStateViewModel {
    /** Lm3/L; */
    public Object serial;
    /** LY4/a; */
    public Object liveData;
    /** Lf5/a; */
    public Object modelAdapter;

    /** d()LM5/b$a; */
    public abstract Object d();

    /** <init>(LJ3/t;Ljava/lang/String;Lm3/N;)V */
    public static void initialize(Object self, Object eventsManager, Object vmPrefixName, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "vmPrefixName";
        api.kotlin.jvm.internal.Intrinsics.g(vmPrefixName, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(vmPrefixName);
        o1 = "-view-model";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = ((api.m3.Threading) threading).b(o0);
        ((api.M5.UiStateViewModel) self).$init(eventsManager, o0, vmPrefixName, threading);
        return;
    }

    /** <init>(LJ3/t;Lm3/L;Ljava/lang/String;Lm3/N;)V */
    public static void initialize$2(Object self, Object eventsManager, Object serial, Object vmPrefixName, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.u3.BaseDataModel.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "data-model-calculate-";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(vmPrefixName);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.m3.Threading) threading).b(o1);
        ((api.u3.BaseDataModel) o0).$init(vmPrefixName, o1);
        vmPrefixName = api.Y4.LiveData.$allocate();
        threading = ((api.m3.Threading) threading).getMain();
        ((api.Y4.LiveData) vmPrefixName).$init(threading);
        ((api.M5.UiStateViewModel) self).$init$2(eventsManager, serial, o0, vmPrefixName);
        return;
    }

    /** <init>(LJ3/t;Lm3/L;Lu3/a;LY4/a;)V */
    public static void initialize$3(Object self, Object eventsManager, Object serial, Object dataModel, Object liveData) throws Throwable {
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.M5.UiStateViewModel) self).serial = serial;
        ((api.M5.UiStateViewModel) self).liveData = liveData;
        eventsManager = api.x3.DataModelExtensions.a(dataModel, liveData);
        ((api.M5.UiStateViewModel) self).modelAdapter = eventsManager;
        return;
    }

    /** c(LM5/b$a;)LM5/b$a; */
    public static Object c(Object self, Object previousConfiguration) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.UiStateViewModel) self).d();
        ((api.M5.UiStateViewModel) self).e(previousConfiguration, o0);
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object previousConfiguration, Object configuration) throws Throwable {
        previousConfiguration = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(configuration, previousConfiguration);
        return;
    }

    /** f()LY4/a; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.UiStateViewModel) self).liveData;
        return o0;
    }

    /** g()Lf5/a; */
    public static Object getModelAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.UiStateViewModel) self).modelAdapter;
        return o0;
    }

    /** h()Lm3/L; */
    public static Object getSerial(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M5.UiStateViewModel) self).serial;
        return o0;
    }

    /** i(LB3/b;Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object observer, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.M5.UiStateViewModel) self).liveData;
        ((api.Y4.LiveData) o0).c(observer, arg2);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).serial;
        o1 = api.M5.UiStateViewModel$b.$allocate();
        ((api.M5.UiStateViewModel$b) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
