package lowered.h;

/** CRLiteManager.kt (h.e$e) */
public final class CRLiteManager$e {
    /** Lh/e$e$b; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Lk1/d; */
    public Object updateManager;
    /** Lm3/e; */
    public Object bus;
    public boolean retryOnFailure;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.CRLiteManager$e$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.CRLiteManager$e$b) o0).$init(o1);
        api.h.CRLiteManager$e.f = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.h.CRLiteManager$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.h.CRLiteManager$e.g = o0;
        return;
    }

    /** <init>(Lk1/d;Lm3/e;Lm3/N;Z)V */
    public static void initialize(Object self, Object updateManager, Object bus, Object threading, int retryOnFailure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "updateManager";
        api.kotlin.jvm.internal.Intrinsics.g(updateManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.CRLiteManager$e) self).updateManager = updateManager;
        ((api.h.CRLiteManager$e) self).bus = bus;
        ((api.h.CRLiteManager$e) self).retryOnFailure = retryOnFailure;
        updateManager = "initial-crlite-update";
        updateManager = ((api.m3.Threading) threading).b(updateManager);
        ((api.h.CRLiteManager$e) self).singleThread = updateManager;
        updateManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) updateManager).$init();
        ((api.h.CRLiteManager$e) self).subscriptions = updateManager;
        o5 = api.h.CRLiteManager$e$a.$allocate();
        ((api.h.CRLiteManager$e$a) o5).$init(self);
        threading = api.F3.ConnectivityStateChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(threading);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = bus;
        bus = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) updateManager).add(bus);
        updateManager = api.h.CRLiteManager$e.g;
        bus = "InitialCRLiteUpdateAssistant is initialized";
        ((api.C3.Logger) updateManager).info(bus);
        return;
    }

    /** <init>(Lk1/d;Lm3/e;Lm3/N;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA4 = null;
                case 2:
                    ((api.h.CRLiteManager$e) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lh/e$e;)Lm3/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.h.CRLiteManager$e) arg1).bus;
        return arg1;
    }

    /** b()LC3/n; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.h.CRLiteManager$e.g;
        return o0;
    }

    /** c(Lh/e$e;)Ljava/util/ArrayList; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.h.CRLiteManager$e) arg1).subscriptions;
        return arg1;
    }

    /** d(Lh/e$e;)Lk1/d; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.h.CRLiteManager$e) arg1).updateManager;
        return arg1;
    }

    /** e(Lh/e$e;LM3/d;Lm3/k;)V */
    public static void e(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.h.CRLiteManager$e) arg1).g(arg2, arg3);
        return;
    }

    /** f(Lh/e$e;LF3/g;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.h.CRLiteManager$e) arg1).h(arg2);
        return;
    }

    /** g(LM3/d;Lm3/k;)V */
    public static void g(Object self, Object updateState, Object latch) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (updateState instanceof api.h.CRLiteManager$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = updateState;
                    o0 = bridge.Runtime.cast(o0, api.h.CRLiteManager$c.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.h.CRLiteManager$e.g;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "An unexpected state \'";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(updateState);
                    updateState = "\' was received";
                    ((api.java.lang.StringBuilder) o4).append(updateState);
                    updateState = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o0).debug(updateState);
                    ((api.m3.CountDownLatch) latch).c();
                    updateState = ((api.h.CRLiteManager$e) self).bus;
                    latch = ((api.h.CRLiteManager$e) self).subscriptions;
                    api.m3.Bus$a.c(updateState, latch, i3, i2, o1);
                    return;
                case 5:
                    updateState = api.h.CRLiteManager$c$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, updateState);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    updateState = api.h.CRLiteManager$e.g;
                    latch = "CRLite DB update is in progress";
                    ((api.C3.Logger) updateState).debug(latch);
                    return;
                case 7:
                    iA1 = (o0 instanceof api.h.CRLiteManager$c$a ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    updateState = api.h.CRLiteManager$e.g;
                    o0 = bridge.Runtime.cast(o0, api.h.CRLiteManager$c$a.class);
                    o4 = ((api.h.CRLiteManager$c$a) o0).getCrLiteDBUpdate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "CRLite DB update finished with state: \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o4);
                    o4 = "\'";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) updateState).debug(o4);
                    updateState = ((api.h.CRLiteManager$c$a) o0).getCrLiteDBUpdate();
                    iA1 = (updateState instanceof api.h.CRLiteManager$b$a ? 1 : 0);
                    iA1 = iA1 ^ 1;
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    iA1 = ((api.h.CRLiteManager$e) self).retryOnFailure;
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    updateState = ((api.h.CRLiteManager$e) self).bus;
                    o0 = ((api.h.CRLiteManager$e) self).subscriptions;
                    api.m3.Bus$a.c(updateState, o0, i3, i2, o1);
                case 11:
                    ((api.m3.CountDownLatch) latch).c();
                case 12:
                    return;
            }
        }
    }

    /** h(LF3/g;)V */
    public static void h(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.h.CRLiteManager$e) self).singleThread;
        o1 = api.h.CRLiteManager$e$c.$allocate();
        ((api.h.CRLiteManager$e$c) o1).$init(state, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
