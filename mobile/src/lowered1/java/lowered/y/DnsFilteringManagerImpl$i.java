package lowered.y;

/** DnsFilteringManagerImpl.kt (y.i) */
public final class DnsFilteringManagerImpl$i {
    /** Ly/i$a; */
    public static Object e;
    public int size;
    /** LC5/a; */
    public Object resultHolder;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object latch;
    public int count;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.DnsFilteringManagerImpl$a$i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.DnsFilteringManagerImpl$a$i$a) o0).$init(o1);
        api.y.DnsFilteringManagerImpl$i.e = o0;
        return;
    }

    /** <init>(ILC5/a;)V */
    public static void initialize(Object self, int size, Object resultHolder) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.y.DnsFilteringManagerImpl$i) self).size = size;
        ((api.y.DnsFilteringManagerImpl$i) self).resultHolder = resultHolder;
        oA1 = api.java.util.concurrent.CountDownLatch.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.CountDownLatch) oA1).$init(iA2);
        ((api.y.DnsFilteringManagerImpl$i) self).latch = oA1;
        return;
    }

    /** <init>(ILC5/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.y.DnsFilteringManagerImpl$i) self).$init(arg1, arg2);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManagerImpl$i) self).latch;
        ((api.java.util.concurrent.CountDownLatch) o0).await();
        return;
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.y.DnsFilteringManagerImpl$i) self).resultHolder;
                        o0 = ((api.C5.Holder) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        i0 = ((api.y.DnsFilteringManagerImpl$i) self).count;
                        i0 = i0 + 1;
                        ((api.y.DnsFilteringManagerImpl$i) self).count = i0;
                        o0 = ((api.y.DnsFilteringManagerImpl$i) self).resultHolder;
                        o1 = api.java.lang.Boolean.valueOf(arg1);
                        ((api.C5.Holder) o0).b(o1);
                        i0 = ((api.y.DnsFilteringManagerImpl$i) self).count;
                        i1 = ((api.y.DnsFilteringManagerImpl$i) self).size;
                        if (i0 == i1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        if (arg1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        oA1 = ((api.y.DnsFilteringManagerImpl$i) self).latch;
                        ((api.java.util.concurrent.CountDownLatch) oA1).countDown();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return;
                case 8:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
