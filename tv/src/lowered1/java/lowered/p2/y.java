package lowered.p2;

/** p2.y */
public final class y {
    /** Lp2/y$a; */
    public static Object d;
    /** Lkotlin/jvm/functions/Function2; */
    public Object a;
    /** LB6/a; */
    public Object b;
    /** Lm6/g; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p2.y$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p2.y$a) o0).$init(o1);
        api.p2.y.d = o0;
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function2;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "timer";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p2.y) self).a = arg1;
        ((api.p2.y) self).b = arg2;
        arg1 = api.p2.y$b.e;
        arg1 = api.m6.h.a(arg1);
        ((api.p2.y) self).c = arg1;
        return;
    }

    /** e(Lp2/r;LB6/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.p2.y.h(arg1, arg2);
        return;
    }

    /** f(Lp2/y;LB6/a;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.p2.y.g(arg1, arg2);
        return;
    }

    /** g(Lp2/y;LB6/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.p2.y) arg1).a;
                case 1:
                    try {
                        ((api.B6.a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    o0 = "main";
                    api.p2.m.a(arg2, o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** h(Lp2/r;LB6/a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$future";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "$block";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.p2.r) arg1).a(arg2);
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.p2.y) self).i();
        o1 = api.p2.x.$allocate();
        ((api.p2.x) o1).$init(self, arg1);
        ((api.android.os.Handler) o0).post(o1);
        return;
    }

    /** b(LB6/a;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.p2.y) self).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B6.a) arg1).invoke();
                    return arg1;
                case 2:
                    o0 = api.p2.r.$allocate();
                    ((api.p2.r) o0).$init();
                    o1 = ((api.p2.y) self).i();
                    o2 = api.p2.w.$allocate();
                    ((api.p2.w) o2).$init(o0, arg1);
                    ((api.android.os.Handler) o1).post(o2);
                    arg1 = ((api.p2.r) o0).c();
                    return arg1;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.android.os.Looper.myLooper();
        o1 = api.android.os.Looper.getMainLooper();
        i0 = api.kotlin.jvm.internal.p.a(o0, o1);
        return i0;
    }

    /** d(JLB6/a;)Lp2/G; */
    public static Object d(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.p2.y) self).b;
        o0 = ((api.B6.a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.ScheduledThreadPoolExecutor.class);
        oA1 = api.p2.p.d(o0, self, arg1, arg2);
        return oA1;
    }

    /** i()Landroid/os/Handler; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.y) self).c;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.os.Handler.class);
        return o0;
    }
}
