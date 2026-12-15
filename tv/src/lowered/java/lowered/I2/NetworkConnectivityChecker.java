package lowered.I2;

/** NetworkConnectivityChecker.kt (I2.k) */
public final class NetworkConnectivityChecker {
    /** LI2/k$a; */
    public static Object n;
    /** Ljava/lang/Object; */
    public Object network;
    /** Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public Object networkType;
    public boolean roaming;
    /** LI2/i; */
    public Object internetChecker;
    /** Lp2/O; */
    public Object scheduler;
    public int maxRetryCount;
    public long recheckDelay;
    /** LB6/a; */
    public Object onStateUpdated;
    public int internetCheckCount;
    /** Ljava/lang/Object; */
    public Object throttleSync;
    /** Lp2/G; */
    public Object throttleTask;
    /** Ljava/lang/Object; */
    public Object internetStateSync;
    /** LI2/j; */
    public Object internetState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.NetworkConnectivityChecker$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.NetworkConnectivityChecker$a) o0).$init(o1);
        api.I2.NetworkConnectivityChecker.n = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;)V */
    public static void initialize(Object self, Object network, Object internetState, Object networkType, int roaming, Object internetChecker, Object scheduler, int maxRetryCount, long recheckDelay, Object onStateUpdated) throws Throwable {
        Object o0 = null;
        o0 = "network";
        api.kotlin.jvm.internal.Intrinsics.f(network, o0);
        o0 = "internetState";
        api.kotlin.jvm.internal.Intrinsics.f(internetState, o0);
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.f(networkType, o0);
        o0 = "internetChecker";
        api.kotlin.jvm.internal.Intrinsics.f(internetChecker, o0);
        o0 = "scheduler";
        api.kotlin.jvm.internal.Intrinsics.f(scheduler, o0);
        o0 = "onStateUpdated";
        api.kotlin.jvm.internal.Intrinsics.f(onStateUpdated, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.NetworkConnectivityChecker) self).network = network;
        ((api.I2.NetworkConnectivityChecker) self).networkType = networkType;
        ((api.I2.NetworkConnectivityChecker) self).roaming = roaming;
        ((api.I2.NetworkConnectivityChecker) self).internetChecker = internetChecker;
        ((api.I2.NetworkConnectivityChecker) self).scheduler = scheduler;
        ((api.I2.NetworkConnectivityChecker) self).maxRetryCount = maxRetryCount;
        ((api.I2.NetworkConnectivityChecker) self).recheckDelay = recheckDelay;
        ((api.I2.NetworkConnectivityChecker) self).onStateUpdated = onStateUpdated;
        network = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) network).$init();
        ((api.I2.NetworkConnectivityChecker) self).throttleSync = network;
        network = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) network).$init();
        ((api.I2.NetworkConnectivityChecker) self).internetStateSync = network;
        ((api.I2.NetworkConnectivityChecker) self).internetState = internetState;
        return;
    }

    /** <init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, int arg7, long arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o12 = null;
        int i0 = 0, i1 = 0, i6 = 0, i9 = 0;
        long l0 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    i9 = i1;
                    block = 3; continue;
                case 2:
                    i9 = arg7;
                case 3:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    l0 = 1000L;
                    l10 = l0;
                    block = 6; continue;
                case 5:
                    l10 = arg8;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    i6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    o12 = arg9;
                    ((api.I2.NetworkConnectivityChecker) o2).$init(o3, o4, o5, i6, o7, o8, i9, l10, o12);
                    return;
            }
        }
    }

    /** a(LI2/k;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.NetworkConnectivityChecker) arg1).internetCheckCount;
        return iA0;
    }

    /** b(LI2/k;)LI2/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.NetworkConnectivityChecker) arg1).internetChecker;
        return arg1;
    }

    /** c(LI2/k;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.NetworkConnectivityChecker) arg1).maxRetryCount;
        return iA0;
    }

    /** d(LI2/k;)LB6/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.NetworkConnectivityChecker) arg1).onStateUpdated;
        return arg1;
    }

    /** e(LI2/k;)J */
    public static long e(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.I2.NetworkConnectivityChecker) arg1).recheckDelay;
        return l0;
    }

    /** f(LI2/k;)Ljava/lang/Object; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.NetworkConnectivityChecker) arg1).throttleSync;
        return arg1;
    }

    /** g(LI2/k;)Lp2/G; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.NetworkConnectivityChecker) arg1).throttleTask;
        return arg1;
    }

    /** h(LI2/k;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.I2.NetworkConnectivityChecker) arg1).internetCheckCount = arg2;
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.NetworkConnectivityChecker) self).throttleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.NetworkConnectivityChecker) self).throttleTask;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.ScheduledWork) o1).cancel();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.I2.NetworkConnectivityChecker) self).throttleTask = o1;
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** j()LI2/j; */
    public static Object getInternetState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.NetworkConnectivityChecker) self).internetStateSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.NetworkConnectivityChecker) self).internetState;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** k()Ljava/lang/Object; */
    public static Object getNetwork(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.NetworkConnectivityChecker) self).network;
        return o0;
    }

    /** l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object getNetworkType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.NetworkConnectivityChecker) self).networkType;
        return o0;
    }

    /** m()Z */
    public static int getRoaming(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.NetworkConnectivityChecker) self).roaming;
        return i0;
    }

    /** n(LI2/j;)V */
    public static void setInternetState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.I2.NetworkConnectivityChecker) self).internetStateSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.I2.NetworkConnectivityChecker) self).internetState = arg1;
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V */
    public static void setNetworkType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.I2.NetworkConnectivityChecker) self).networkType = arg1;
        return;
    }

    /** p(Z)V */
    public static void setRoaming(Object self, int arg1) throws Throwable {
        ((api.I2.NetworkConnectivityChecker) self).roaming = arg1;
        return;
    }

    /** q(J)V */
    public static void q(Object self, long delay) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.NetworkConnectivityChecker) self).throttleSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.NetworkConnectivityChecker) self).throttleTask;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.ScheduledWork) o1).cancel();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.I2.NetworkConnectivityChecker) self).scheduler;
                        o2 = api.I2.NetworkConnectivityChecker$b.$allocate();
                        ((api.I2.NetworkConnectivityChecker$b) o2).$init(self);
                        oA1 = ((api.p2.WorkExecutor$O) o1).d(delay, o2);
                        ((api.I2.NetworkConnectivityChecker) self).throttleTask = oA1;
                        oA1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
