package lowered.I2;

/** HomeViewModel.kt (I2.G$j) */
public final class HomeViewModel$j {
    /** Lkotlin/jvm/functions/Function1; */
    public Object onConfigProcessed;
    /** Lkotlin/jvm/functions/Function1; */
    public Object dispatch;
    /** Lg5/l; */
    public Object dialogConfigurationsLiveData;
    /** Ljava/util/LinkedList; */
    public Object dialogsQueue;
    public boolean dialogShowingInProcess;
    public boolean redirectInitiated;

    /** <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object onConfigProcessed, Object dispatch) throws Throwable {
        Object o0 = null;
        o0 = "onConfigProcessed";
        api.kotlin.jvm.internal.Intrinsics.g(onConfigProcessed, o0);
        o0 = "dispatch";
        api.kotlin.jvm.internal.Intrinsics.g(dispatch, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.HomeViewModel$j) self).onConfigProcessed = onConfigProcessed;
        ((api.I2.HomeViewModel$j) self).dispatch = dispatch;
        onConfigProcessed = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) onConfigProcessed).$init();
        ((api.I2.HomeViewModel$j) self).dialogConfigurationsLiveData = onConfigProcessed;
        onConfigProcessed = api.java.util.LinkedList.$allocate();
        ((api.java.util.LinkedList) onConfigProcessed).$init();
        ((api.I2.HomeViewModel$j) self).dialogsQueue = onConfigProcessed;
        return;
    }

    /** a(LI2/G$j;)Ljava/util/LinkedList; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel$j) arg1).dialogsQueue;
        return arg1;
    }

    /** b(LI2/G$j;)Lkotlin/jvm/functions/Function1; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.HomeViewModel$j) arg1).onConfigProcessed;
        return arg1;
    }

    /** c(LI2/G$j;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.HomeViewModel$j) arg1).redirectInitiated;
        return iA0;
    }

    /** d(LI2/G$j;Z)V */
    public static void d(Object arg1, int arg2) throws Throwable {
        ((api.I2.HomeViewModel$j) arg1).dialogShowingInProcess = arg2;
        return;
    }

    /** e(LI2/G$j;Z)V */
    public static void e(Object arg1, int arg2) throws Throwable {
        ((api.I2.HomeViewModel$j) arg1).redirectInitiated = arg2;
        return;
    }

    /** f(LI2/G$j;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.I2.HomeViewModel$j) arg1).m();
        return;
    }

    /** g(LI2/G$i;)V */
    public static void g(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = ((api.I2.HomeViewModel$j) self).dispatch;
        o1 = api.I2.HomeViewModel$j$a.$allocate();
        ((api.I2.HomeViewModel$j$a) o1).$init(self, config);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object getDialogConfigurationsLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel$j) self).dialogConfigurationsLiveData;
        return o0;
    }

    /** i()LI2/G$i; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.HomeViewModel$j) self).dialogsQueue;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.I2.HomeViewModel$i.class);
                    o3 = ((api.I2.HomeViewModel$i) o3).a();
                    o3 = ((api.t7.Functions$a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I2.HomeViewModel$i.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.I2.HomeViewModel$j) self).dialogsQueue;
                    ((api.java.util.LinkedList) o0).remove(o1);
                    o2 = o1;
                case 7:
                    return o2;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel$j) self).dispatch;
        o1 = api.I2.HomeViewModel$j$b.$allocate();
        ((api.I2.HomeViewModel$j$b) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** k(LI2/G$i;)V */
    public static void k(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "config";
        api.kotlin.jvm.internal.Intrinsics.g(config, o0);
        o0 = ((api.I2.HomeViewModel$j) self).dispatch;
        o1 = api.I2.HomeViewModel$j$c.$allocate();
        ((api.I2.HomeViewModel$j$c) o1).$init(self, config);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.HomeViewModel$j) self).dispatch;
        o1 = api.I2.HomeViewModel$j$d.$allocate();
        ((api.I2.HomeViewModel$j$d) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.HomeViewModel$j) self).dialogShowingInProcess;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.I2.HomeViewModel$j) self).i();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = 1;
                    ((api.I2.HomeViewModel$j) self).dialogShowingInProcess = i1;
                    o1 = ((api.I2.HomeViewModel$j) self).dialogConfigurationsLiveData;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
            }
        }
    }
}
