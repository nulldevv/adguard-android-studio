package lowered.e1;

/** UpdateManager.kt (e1.d) */
public final class UpdateManager {
    /** Le1/d$b; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lp2/M; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e1.UpdateManager$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e1.UpdateManager$b) o0).$init(o1);
        api.e1.UpdateManager.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.e1.UpdateManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.e1.UpdateManager.e = o0;
        return;
    }

    /** <init>(Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.P2.UpdateManager) self).$init$2(threading);
        ((api.e1.UpdateManager) self).threading = threading;
        o6 = api.e1.UpdateManager$a.$allocate();
        ((api.e1.UpdateManager$a) o6).$init(self);
        threading = api.f.UpdateModulesOnAppInitializedEvent.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(threading);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = bus;
        ((api.p2.Bus) o1).c(o2, i3, i4, i5, o6);
        return;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.e1.UpdateManager.e;
        return o0;
    }

    /** e(Le1/d;Lf/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.e1.UpdateManager) arg1).g(arg2);
        return;
    }

    /** f(Le1/d;Ljava/util/List;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.e1.UpdateManager) arg1).h(arg2);
        return;
    }

    /** g(Lf/a;)V */
    public static void g(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        o0 = ((api.e1.UpdateManager) self).threading;
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.e1.UpdateManager$c.$allocate();
        ((api.e1.UpdateManager$c) o1).$init(self, event);
        l2 = 5000L;
        ((api.p2.WorkExecutor$O) o0).d(l2, o1);
        return;
    }

    /** h(Ljava/util/List;)V */
    public static void h(Object self, Object moduleIds) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    moduleIds = ((api.java.lang.Iterable) moduleIds).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) moduleIds).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) moduleIds).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.e1.UpdateManager$d.$allocate();
                    ((api.e1.UpdateManager$d) o1).$init(o0);
                    ((api.P2.UpdateManager) self).c(o0, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
