package lowered.e3;

/** e3.e */
public final class e {
    /** Le3/e$a; */
    public static Object c;
    /** LC3/a; */
    public static Object d;
    /** Lm3/e; */
    public Object a;
    /** Lm3/L; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.e3.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e3.e$a) o0).$init(o1);
        api.e3.e.c = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.e3.e.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.e3.e.d = o0;
        return;
    }

    /** <init>(Lm3/e;Lm3/L;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.e3.e) self).a = arg1;
        ((api.e3.e) self).b = arg2;
        return;
    }

    /** <init>(Lm3/e;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "integration-sync-receiver";
        arg2 = ((api.m3.N) arg2).b(o0);
        ((api.e3.e) self).$init(arg1, arg2);
        return;
    }

    /** a(Le3/e;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.e3.e) arg1).a;
        return arg1;
    }

    /** b()LC3/a; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.e3.e.d;
        return o0;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.e3.e.d;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Intent received: [";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        o2 = "]";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.a) o0).info(o1);
        o0 = ((api.e3.e) self).b;
        o1 = api.e3.e$b.$allocate();
        ((api.e3.e$b) o1).$init(arg1, arg2, self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
