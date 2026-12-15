package lowered.B3;

/** LifecycleOwner.kt (B3.b) */
public final class LifecycleOwner {
    /** LB3/c; */
    public Object state;
    /** Ljava/util/ArrayList; */
    public Object observers;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.B3.LifecycleOwner) self).observers = o0;
        return;
    }

    /** a(LB3/a;)V */
    public static void a(Object self, Object observer) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
        o0 = ((api.B3.LifecycleOwner) self).observers;
        ((api.java.util.ArrayList) o0).add(observer);
        return;
    }

    /** b()LB3/c; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B3.LifecycleOwner) self).state;
        return o0;
    }

    /** c(LB3/c;)V */
    public static void c(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    o0 = ((api.B3.LifecycleOwner) self).state;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, state);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.B3.LifecycleOwner) self).state = state;
                    o0 = ((api.B3.LifecycleOwner) self).observers;
                    o0 = api.f7.q.Z0(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.B3.LifecycleObserver.class);
                    ((api.B3.LifecycleObserver) o1).a(self, state);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** d(LB3/a;)V */
    public static void d(Object self, Object observer) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
        o0 = ((api.B3.LifecycleOwner) self).observers;
        ((api.java.util.ArrayList) o0).remove(observer);
        return;
    }
}
