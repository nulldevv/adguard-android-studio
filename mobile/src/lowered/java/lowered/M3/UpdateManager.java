package lowered.M3;

/** UpdateManager.kt (M3.c) */
public final class UpdateManager {
    /** Lt7/a; */
    public Object createButler;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object handlers;

    /** <init>(Lm3/N;)V */
    public static void initialize(Object self, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = api.M3.UpdateManager$a.$allocate();
        ((api.M3.UpdateManager$a) o0).$init(threading);
        ((api.M3.UpdateManager) self).$init(o0);
        return;
    }

    /** <init>(Lt7/a;)V */
    public static void initialize$2(Object self, Object createButler) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M3.UpdateManager) self).createButler = createButler;
        createButler = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) createButler).$init();
        ((api.M3.UpdateManager) self).handlers = createButler;
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object id) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o0);
        o0 = ((api.M3.UpdateManager) self).handlers;
        iA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).containsKey(id);
        return iA1;
    }

    /** b(Ljava/lang/String;LM3/b;)V */
    public static void b(Object self, Object id, Object updater) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o0);
        o0 = "updater";
        api.kotlin.jvm.internal.Intrinsics.g(updater, o0);
        o0 = ((api.M3.UpdateManager) self).handlers;
        o1 = api.M3.UpdateManager$b.$allocate();
        o2 = ((api.M3.UpdateManager) self).createButler;
        o2 = ((api.t7.Functions$a) o2).invoke();
        o2 = bridge.Runtime.cast(o2, api.n3.Butler.class);
        o3 = api.M3.UpdateManager$c.$allocate();
        ((api.M3.UpdateManager$c) o3).$init(updater);
        ((api.M3.UpdateManager$b) o1).$init(o2, o3);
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
                    api.kotlin.jvm.internal.Intrinsics.g(id, o0);
                    o0 = "stateListener";
                    api.kotlin.jvm.internal.Intrinsics.g(stateListener, o0);
                    o0 = ((api.M3.UpdateManager) self).handlers;
                    id = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(id);
                    id = bridge.Runtime.cast(id, api.M3.UpdateManager$b.class);
                    if (id == null) { block = 2; continue; }
                case 1:
                    ((api.M3.UpdateManager$b) id).b(stateListener);
                case 2:
                    return;
            }
        }
    }
}
