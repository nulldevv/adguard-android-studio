package lowered.j2;

/** j2.e */
public final class e {
    /** Lj2/e$a; */
    public static Object c;
    /** LF2/a; */
    public static Object d;
    /** Lp2/e; */
    public Object a;
    /** Lp2/K; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.j2.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j2.e$a) o0).$init(o1);
        api.j2.e.c = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.j2.e.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.j2.e.d = o0;
        return;
    }

    /** <init>(Lp2/e;Lp2/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.j2.e) self).a = arg1;
        ((api.j2.e) self).b = arg2;
        return;
    }

    /** <init>(Lp2/e;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "integration-sync-receiver";
        arg2 = ((api.p2.M) arg2).b(o0);
        ((api.j2.e) self).$init(arg1, arg2);
        return;
    }

    /** a(Lj2/e;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.j2.e) arg1).a;
        return arg1;
    }

    /** b()LF2/a; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.j2.e.d;
        return o0;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.j2.e.d;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Intent received: [";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        o2 = "]";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.a) o0).info(o1);
        o0 = ((api.j2.e) self).b;
        o1 = api.j2.e$b.$allocate();
        ((api.j2.e$b) o1).$init(arg1, arg2, self);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
