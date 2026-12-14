package lowered.com.adguard.android.service.vpn;

/** com.adguard.android.service.vpn.a */
public final class a {
    /** Lcom/adguard/android/service/vpn/a$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lp2/K; */
    public Object a;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.vpn.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.vpn.a$a) o0).$init(o1);
        api.com.adguard.android.service.vpn.a.c = o0;
        o0 = api.F2.q.a;
        o1 = api.com.adguard.android.service.vpn.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.com.adguard.android.service.vpn.a.d = o0;
        return;
    }

    /** <init>(Lp2/K;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.service.vpn.a) self).a = arg1;
        arg1 = api.java.util.concurrent.CountDownLatch.$allocate();
        i0 = 1;
        ((api.java.util.concurrent.CountDownLatch) arg1).$init(i0);
        ((api.com.adguard.android.service.vpn.a) self).b = arg1;
        return;
    }

    /** <init>(Lp2/K;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.a) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/service/vpn/a;)Ljava/util/concurrent/CountDownLatch; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.a) arg1).b;
        return arg1;
    }

    /** b(Lcom/adguard/android/service/vpn/a;LB6/a;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.a) arg1).d(arg2);
        return;
    }

    /** c(JLjava/util/concurrent/TimeUnit;)V */
    public static void c(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.service.vpn.a) self).b;
                        ((api.java.util.concurrent.CountDownLatch) o0).await(arg1, arg2);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = caughtError;
                    oA2 = api.com.adguard.android.service.vpn.a.d;
                    arg2 = "The error occurred while shutting down a service synchronously";
                    ((api.F2.n) oA2).error(arg2, oA1);
                case 4:
                    return;
            }
        }
    }

    /** d(LB6/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.vpn.a) self).a;
        o1 = api.com.adguard.android.service.vpn.a$b.$allocate();
        ((api.com.adguard.android.service.vpn.a$b) o1).$init(arg1, self);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
