package lowered.M3;

/** M3.c */
public final class c {
    /** Lt7/a; */
    public Object a;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object b;

    /** <init>(Lm3/N;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.M3.c$a.$allocate();
        ((api.M3.c$a) o0).$init(arg1);
        ((api.M3.c) self).$init(o0);
        return;
    }

    /** <init>(Lt7/a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.M3.c) self).a = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.M3.c) self).b = arg1;
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.M3.c) self).b;
        iA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).containsKey(arg1);
        return iA1;
    }

    /** b(Ljava/lang/String;LM3/b;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "id";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "updater";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.M3.c) self).b;
        o1 = api.M3.c$b.$allocate();
        o2 = ((api.M3.c) self).a;
        o2 = ((api.t7.a) o2).invoke();
        o2 = bridge.Runtime.cast(o2, api.n3.c.class);
        o3 = api.M3.c$c.$allocate();
        ((api.M3.c$c) o3).$init(arg2);
        ((api.M3.c$b) o1).$init(o2, o3);
        ((api.java.util.Map) o0).put(arg1, o1);
        return;
    }

    /** c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "stateListener";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.M3.c) self).b;
                    arg1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.M3.c$b.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.M3.c$b) arg1).b(arg2);
                case 2:
                    return;
            }
        }
    }
}
