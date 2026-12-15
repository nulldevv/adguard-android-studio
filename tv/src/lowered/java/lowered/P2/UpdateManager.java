package lowered.P2;

/** UpdateManager.kt (P2.c) */
public final class UpdateManager {
    /** LB6/a; */
    public Object createButler;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object handlers;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object createButler) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P2.UpdateManager) self).createButler = createButler;
        createButler = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) createButler).$init();
        ((api.P2.UpdateManager) self).handlers = createButler;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize$2(Object self, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.P2.UpdateManager$a.$allocate();
        ((api.P2.UpdateManager$a) o0).$init(threading);
        ((api.P2.UpdateManager) self).$init(o0);
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object id) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.f(id, o0);
        o0 = ((api.P2.UpdateManager) self).handlers;
        iA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).containsKey(id);
        return iA1;
    }

    /** b(Ljava/lang/String;LP2/b;)V */
    public static void b(Object self, Object id, Object updater) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.f(id, o0);
        o0 = "updater";
        api.kotlin.jvm.internal.Intrinsics.f(updater, o0);
        o0 = ((api.P2.UpdateManager) self).handlers;
        o1 = api.P2.UpdateManager$b.$allocate();
        o2 = ((api.P2.UpdateManager) self).createButler;
        o2 = ((api.B6.Functions$a) o2).invoke();
        o2 = bridge.Runtime.cast(o2, api.q2.Butler.class);
        o3 = api.P2.UpdateManager$c.$allocate();
        ((api.P2.UpdateManager$c) o3).$init(updater);
        ((api.P2.UpdateManager$b) o1).$init(o2, o3);
        ((api.java.util.Map) o0).put(id, o1);
        return;
    }

    /** c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object id, Object stateListener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(id, o0);
                    o0 = "stateListener";
                    api.kotlin.jvm.internal.Intrinsics.f(stateListener, o0);
                    o0 = ((api.P2.UpdateManager) self).handlers;
                    id = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(id);
                    id = bridge.Runtime.cast(id, api.P2.UpdateManager$b.class);
                    if (id == null) { block = 2; continue; }
                case 1:
                    ((api.P2.UpdateManager$b) id).b(stateListener);
                case 2:
                    return;
            }
        }
    }
}
