package lowered.w;

/** w.e */
public final class e {
    /** Lw/e$a; */
    public static Object e;
    public int a;
    /** Ly4/a; */
    public Object b;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object c;
    public int d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w.e$a) o0).$init(o1);
        api.w.e.e = o0;
        return;
    }

    /** <init>(ILy4/a;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.w.e) self).a = arg1;
        ((api.w.e) self).b = arg2;
        oA1 = api.java.util.concurrent.CountDownLatch.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.CountDownLatch) oA1).$init(iA2);
        ((api.w.e) self).c = oA1;
        return;
    }

    /** <init>(ILy4/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.w.e) self).$init(arg1, arg2);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.e) self).c;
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
                        o0 = ((api.w.e) self).b;
                        o0 = ((api.y4.a) o0).a();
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
                        i0 = ((api.w.e) self).d;
                        i0 = i0 + 1;
                        ((api.w.e) self).d = i0;
                        o0 = ((api.w.e) self).b;
                        o1 = api.java.lang.Boolean.valueOf(arg1);
                        ((api.y4.a) o0).b(o1);
                        i0 = ((api.w.e) self).d;
                        i1 = ((api.w.e) self).a;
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
                        oA1 = ((api.w.e) self).c;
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
