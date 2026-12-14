package lowered.P2;

/** P2.c */
public final class c {
    /** LB6/a; */
    public Object a;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object b;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P2.c) self).a = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.P2.c) self).b = arg1;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.P2.c$a.$allocate();
        ((api.P2.c$a) o0).$init(arg1);
        ((api.P2.c) self).$init(o0);
        return;
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.P2.c) self).b;
        iA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).containsKey(arg1);
        return iA1;
    }

    /** b(Ljava/lang/String;LP2/b;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "id";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "updater";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.P2.c) self).b;
        o1 = api.P2.c$b.$allocate();
        o2 = ((api.P2.c) self).a;
        o2 = ((api.B6.a) o2).invoke();
        o2 = bridge.Runtime.cast(o2, api.q2.c.class);
        o3 = api.P2.c$c.$allocate();
        ((api.P2.c$c) o3).$init(arg2);
        ((api.P2.c$b) o1).$init(o2, o3);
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "stateListener";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.P2.c) self).b;
                    arg1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.P2.c$b.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.P2.c$b) arg1).b(arg2);
                case 2:
                    return;
            }
        }
    }
}
