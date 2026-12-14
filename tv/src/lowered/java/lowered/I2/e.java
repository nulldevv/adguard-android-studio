package lowered.I2;

/** I2.e */
public final class e {
    /** LI2/e$a; */
    public static Object k;
    /** LF2/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object a;
    /** Lp2/e; */
    public Object b;
    /** LI2/i; */
    public Object c;
    /** Lp2/O; */
    public Object d;
    /** Lp2/K; */
    public Object e;
    /** Landroid/net/ConnectivityManager; */
    public Object f;
    /** Landroid/net/wifi/WifiManager; */
    public Object g;
    /** Ljava/util/ArrayList; */
    public Object h;
    /** Ljava/lang/Object; */
    public Object i;
    /** LI2/f; */
    public volatile Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.e$a) o0).$init(o1);
        api.I2.e.k = o0;
        o0 = api.F2.q.a;
        o1 = api.I2.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.I2.e.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;LI2/i;Lp2/O;Lp2/K;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.I2.e) self).a = arg1;
                    ((api.I2.e) self).b = arg2;
                    ((api.I2.e) self).c = arg3;
                    ((api.I2.e) self).d = arg4;
                    ((api.I2.e) self).e = arg5;
                    arg2 = api.android.net.ConnectivityManager.class;
                    arg2 = api.androidx.core.content.ContextCompat.getSystemService(arg1, arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.net.ConnectivityManager.class);
                    ((api.I2.e) self).f = arg2;
                    arg3 = api.android.net.wifi.WifiManager.class;
                    arg1 = api.androidx.core.content.ContextCompat.getSystemService(arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.android.net.wifi.WifiManager.class);
                    ((api.I2.e) self).g = arg1;
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.I2.e) self).h = arg1;
                    arg1 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) arg1).$init();
                    ((api.I2.e) self).i = arg1;
                    arg1 = api.I2.l.$allocate();
                    ((api.I2.l) arg1).$init();
                    ((api.I2.e) self).j = arg1;
                    arg1 = api.I2.e.l;
                    arg3 = "Connectivity manager is initializing...";
                    ((api.F2.n) arg1).info(arg3);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    arg3 = api.android.net.NetworkRequest$Builder.$allocate();
                    ((api.android.net.NetworkRequest$Builder) arg3).$init();
                    arg3 = ((api.android.net.NetworkRequest$Builder) arg3).build();
                case 2:
                    try {
                        arg4 = api.I2.e$b.$allocate();
                        ((api.I2.e$b) arg4).$init(self);
                        ((api.android.net.ConnectivityManager) arg2).registerNetworkCallback(arg3, arg4);
                        arg2 = "Connectivity manager registered the network callback successful";
                        ((api.F2.n) arg1).info(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = api.I2.e.l;
                    arg3 = "Error occurred while Connectivity manager registering";
                    ((api.F2.n) arg2).error(arg3, arg1);
                    block = 6; continue;
                case 5:
                    arg2 = api.n2.a.a;
                    arg2 = ((api.n2.a) arg2).b();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Can\'t register a network callback, this Android version doesn\'t have the Connectivity manager, current: ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.n) arg1).error(arg2);
                case 6:
                    arg1 = api.I2.e.l;
                    arg2 = "Connectivity manager is initialized";
                    ((api.F2.n) arg1).info(arg2);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "internetChecker";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o5 = ((api.p2.M) arg3).getBackground();
        o0 = "connectivity-state-update";
        o6 = ((api.p2.M) arg3).b(o0);
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg4;
        ((api.I2.e) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, oA5 = null;
        int i4 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.I2.b.$allocate();
                    oA5 = api.android.net.ConnectivityManager.class;
                    oA5 = api.androidx.core.content.ContextCompat.getSystemService(arg1, oA5);
                    o1 = oA5;
                    o1 = bridge.Runtime.cast(o1, api.android.net.ConnectivityManager.class);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    l2 = 0L;
                    o0 = arg4;
                    ((api.I2.b) o0).$init(o1, l2, i4, o5);
                case 2:
                    ((api.I2.e) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(LI2/e;)LI2/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).c;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.I2.e.l;
        return o0;
    }

    /** d(LI2/e;)Ljava/util/ArrayList; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).h;
        return arg1;
    }

    /** e(LI2/e;)Lp2/O; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.e) arg1).d;
        return arg1;
    }

    /** f(LI2/e;Landroid/net/NetworkCapabilities;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.e) arg1).l(arg2);
        return iA0;
    }

    /** g(LI2/e;Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.e) arg1).m(arg2, arg3);
        return arg1;
    }

    /** h(LI2/e;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.I2.e) arg1).n();
        return;
    }

    /** i(LI2/e;LI2/f;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.e) arg1).o(arg2);
        return;
    }

    /** a()LI2/f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.e) self).j;
        return o0;
    }

    /** j()LI2/e$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.I2.e$c.$allocate();
        o1 = ((api.I2.e) self).a();
        ((api.I2.e$c) o0).$init(o1);
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.I2.e) self).g;
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.android.net.wifi.WifiManager) o1).getConnectionInfo();
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.android.net.wifi.WifiInfo) o1).getSSID();
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o2 = "<unknown ssid>";
                        i2 = api.kotlin.jvm.internal.p.a(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o0 = o1;
                    block = 8; continue;
                case 7:
                    o1 = caughtError;
                    o2 = api.I2.e.l;
                    o3 = "Failed to get Wi-Fi connection info";
                    ((api.F2.n) o2).warn(o3, o1);
                case 8:
                    return o0;
            }
        }
    }

    /** l(Landroid/net/NetworkCapabilities;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 18;
        iA1 = ((api.android.net.NetworkCapabilities) arg1).hasCapability(i0);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** m(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object m(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.A2.g.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 9; continue; }
                case 4:
                    i0 = ((api.java.util.List) arg1).contains(arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.n6.q.m0(arg1);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.class);
                case 7:
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                case 10:
                    return arg2;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.e) self).e;
        o1 = api.I2.e$d.$allocate();
        ((api.I2.e$d) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** o(LI2/f;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.e) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.e) self).j;
                        i1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.I2.e.l;
                        o1 = "Network information hasn\'t been changed, let\'s do not notify about the network is changed to anybody";
                        ((api.F2.n) arg1).debug(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o1 = api.I2.e.l;
                        o2 = ((api.I2.e) self).j;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Network info changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.n) o1).info(o2);
                        o1 = ((api.I2.e) self).b;
                        o2 = api.I2.f.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
                        ((api.p2.e) o1).b(o2, arg1);
                        o1 = ((api.I2.e) self).b;
                        o2 = api.I2.g.$allocate();
                        o3 = ((api.I2.e) self).j;
                        ((api.I2.g) o2).$init(o3, arg1);
                        o3 = api.I2.g.class;
                        o3 = api.kotlin.jvm.internal.G.b(o3);
                        ((api.p2.e) o1).b(o3, o2);
                        ((api.I2.e) self).j = arg1;
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
