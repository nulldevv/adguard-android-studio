package lowered.P3;

/** P3.a */
public final class a {
    /** LP3/a$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** LP3/b; */
    public Object a;
    /** Lp2/K; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P3.a$a) o0).$init(o1);
        api.P3.a.c = o0;
        o0 = api.F2.q.a;
        o1 = api.P3.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.P3.a.d = o0;
        return;
    }

    /** <init>(LP3/b;Lp2/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.P3.a) self).a = arg1;
        ((api.P3.a) self).b = arg2;
        return;
    }

    /** <init>(LP3/b;Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "base-notification-cancelled-receiver";
        arg2 = ((api.p2.M) arg2).b(o0);
        ((api.P3.a) self).$init(arg1, arg2);
        return;
    }

    /** b()LF2/n; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.P3.a.d;
        return o0;
    }

    /** c(LP3/a;)LP3/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.P3.a) arg1).a;
        return arg1;
    }

    /** a(Landroid/content/Context;Landroid/content/Intent;I)V */
    public static void a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        oA3 = "context";
        api.kotlin.jvm.internal.p.f(arg1, oA3);
        arg1 = "intent";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.P3.a) self).b;
                    o1 = api.P3.a$b.$allocate();
                    ((api.P3.a$b) o1).$init(arg2, self, arg1);
                    ((api.p2.O) o0).a(o1);
                case 4:
                    return;
            }
        }
    }
}
