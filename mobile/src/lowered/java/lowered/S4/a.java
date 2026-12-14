package lowered.S4;

/** S4.a */
public final class a {
    /** LS4/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** LS4/b; */
    public Object a;
    /** Lm3/L; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S4.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S4.a$a) o0).$init(o1);
        api.S4.a.c = o0;
        o0 = api.C3.q.a;
        o1 = api.S4.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.S4.a.d = o0;
        return;
    }

    /** <init>(LS4/b;Lm3/L;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.S4.a) self).a = arg1;
        ((api.S4.a) self).b = arg2;
        return;
    }

    /** <init>(LS4/b;Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "base-notification-cancelled-receiver";
        arg2 = ((api.m3.N) arg2).b(o0);
        ((api.S4.a) self).$init(arg1, arg2);
        return;
    }

    /** b()LC3/n; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.S4.a.d;
        return o0;
    }

    /** c(LS4/a;)LS4/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.S4.a) arg1).a;
        return arg1;
    }

    /** a(Landroid/content/Context;Landroid/content/Intent;I)V */
    public static void a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        oA3 = "context";
        api.kotlin.jvm.internal.p.g(arg1, oA3);
        arg1 = "intent";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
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
                    o0 = ((api.S4.a) self).b;
                    o1 = api.S4.a$b.$allocate();
                    ((api.S4.a$b) o1).$init(arg2, self, arg1);
                    ((api.m3.P) o0).d(o1);
                case 4:
                    return;
            }
        }
    }
}
