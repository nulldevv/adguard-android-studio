package lowered.com.adguard.android.service.vpn;

/** NativeStackRun.kt (com.adguard.android.service.vpn.a) */
public final class NativeStackRun {
    /** Lcom/adguard/android/service/vpn/a$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Lm3/L; */
    public Object serial;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object finished;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.service.vpn.NativeStackRun$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.service.vpn.NativeStackRun$a) o0).$init(o1);
        api.com.adguard.android.service.vpn.NativeStackRun.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.service.vpn.NativeStackRun.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.service.vpn.NativeStackRun.d = o0;
        return;
    }

    /** <init>(Lm3/L;)V */
    public static void initialize(Object self, Object serial) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.service.vpn.NativeStackRun) self).serial = serial;
        serial = api.java.util.concurrent.CountDownLatch.$allocate();
        i0 = 1;
        ((api.java.util.concurrent.CountDownLatch) serial).$init(i0);
        ((api.com.adguard.android.service.vpn.NativeStackRun) self).finished = serial;
        return;
    }

    /** <init>(Lm3/L;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.NativeStackRun) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/service/vpn/a;)Ljava/util/concurrent/CountDownLatch; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.vpn.NativeStackRun) arg1).finished;
        return arg1;
    }

    /** b(Lcom/adguard/android/service/vpn/a;Lt7/a;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.service.vpn.NativeStackRun) arg1).d(arg2);
        return;
    }

    /** c(JLjava/util/concurrent/TimeUnit;)V */
    public static void c(Object self, long timeout, Object unit) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.g(unit, o0);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.service.vpn.NativeStackRun) self).finished;
                        ((api.java.util.concurrent.CountDownLatch) o0).await(timeout, unit);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = caughtError;
                    oA2 = api.com.adguard.android.service.vpn.NativeStackRun.d;
                    unit = "The error occurred while shutting down a service synchronously";
                    ((api.C3.Logger) oA2).error(unit, oA1);
                case 4:
                    return;
            }
        }
    }

    /** d(Lt7/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.service.vpn.NativeStackRun) self).serial;
        o1 = api.com.adguard.android.service.vpn.NativeStackRun$b.$allocate();
        ((api.com.adguard.android.service.vpn.NativeStackRun$b) o1).$init(arg1, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
