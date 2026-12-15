package lowered.I2;

/** ConnectivityManager.kt (I2.e) */
public final class ConnectivityManager {
    /** LI2/e$a; */
    public static Object k;
    /** LF2/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object context;
    /** Lp2/e; */
    public Object bus;
    /** LI2/i; */
    public Object internetChecker;
    /** Lp2/O; */
    public Object scheduler;
    /** Lp2/K; */
    public Object serialForConnectivityState;
    /** Landroid/net/ConnectivityManager; */
    public Object androidManager;
    /** Landroid/net/wifi/WifiManager; */
    public Object wifiManager;
    /** Ljava/util/ArrayList; */
    public Object networkConnectivityCheckers;
    /** Ljava/lang/Object; */
    public Object connectivitySync;
    /** LI2/f; */
    public volatile Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.ConnectivityManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.ConnectivityManager$a) o0).$init(o1);
        api.I2.ConnectivityManager.k = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.I2.ConnectivityManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.I2.ConnectivityManager.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;LI2/i;Lp2/O;Lp2/K;)V */
    public static void initialize(Object self, Object context, Object bus, Object internetChecker, Object scheduler, Object serialForConnectivityState) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.I2.ConnectivityManager) self).context = context;
                    ((api.I2.ConnectivityManager) self).bus = bus;
                    ((api.I2.ConnectivityManager) self).internetChecker = internetChecker;
                    ((api.I2.ConnectivityManager) self).scheduler = scheduler;
                    ((api.I2.ConnectivityManager) self).serialForConnectivityState = serialForConnectivityState;
                    bus = api.android.net.ConnectivityManager.class;
                    bus = api.androidx.core.content.ContextCompat.getSystemService(context, bus);
                    bus = bridge.Runtime.cast(bus, api.android.net.ConnectivityManager.class);
                    ((api.I2.ConnectivityManager) self).androidManager = bus;
                    internetChecker = api.android.net.wifi.WifiManager.class;
                    context = api.androidx.core.content.ContextCompat.getSystemService(context, internetChecker);
                    context = bridge.Runtime.cast(context, api.android.net.wifi.WifiManager.class);
                    ((api.I2.ConnectivityManager) self).wifiManager = context;
                    context = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) context).$init();
                    ((api.I2.ConnectivityManager) self).networkConnectivityCheckers = context;
                    context = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) context).$init();
                    ((api.I2.ConnectivityManager) self).connectivitySync = context;
                    context = api.I2.ConnectivityState$l.$allocate();
                    ((api.I2.ConnectivityState$l) context).$init();
                    ((api.I2.ConnectivityManager) self).connectivityState = context;
                    context = api.I2.ConnectivityManager.l;
                    internetChecker = "Connectivity manager is initializing...";
                    ((api.F2.Logger) context).info(internetChecker);
                    if (bus == null) { block = 5; continue; }
                case 1:
                    internetChecker = api.android.net.NetworkRequest$Builder.$allocate();
                    ((api.android.net.NetworkRequest$Builder) internetChecker).$init();
                    internetChecker = ((api.android.net.NetworkRequest$Builder) internetChecker).build();
                case 2:
                    try {
                        scheduler = api.I2.ConnectivityManager$b.$allocate();
                        ((api.I2.ConnectivityManager$b) scheduler).$init(self);
                        ((api.android.net.ConnectivityManager) bus).registerNetworkCallback(internetChecker, scheduler);
                        bus = "Connectivity manager registered the network callback successful";
                        ((api.F2.Logger) context).info(bus);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    context = caughtError;
                    bus = api.I2.ConnectivityManager.l;
                    internetChecker = "Error occurred while Connectivity manager registering";
                    ((api.F2.Logger) bus).error(internetChecker, context);
                    block = 6; continue;
                case 5:
                    bus = api.n2.AndroidVersion.a;
                    bus = ((api.n2.AndroidVersion) bus).getCurrentName();
                    internetChecker = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) internetChecker).$init();
                    scheduler = "Can\'t register a network callback, this Android version doesn\'t have the Connectivity manager, current: ";
                    ((api.java.lang.StringBuilder) internetChecker).append(scheduler);
                    ((api.java.lang.StringBuilder) internetChecker).append(bus);
                    bus = ((api.java.lang.StringBuilder) internetChecker).$toString();
                    ((api.F2.Logger) context).error(bus);
                case 6:
                    context = api.I2.ConnectivityManager.l;
                    bus = "Connectivity manager is initialized";
                    ((api.F2.Logger) context).info(bus);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;)V */
    public static void initialize$2(Object self, Object context, Object bus, Object threading, Object internetChecker) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "internetChecker";
        api.kotlin.jvm.internal.Intrinsics.f(internetChecker, o0);
        o5 = ((api.p2.Threading) threading).getBackground();
        o0 = "connectivity-state-update";
        o6 = ((api.p2.Threading) threading).b(o0);
        o1 = self;
        o2 = context;
        o3 = bus;
        o4 = internetChecker;
        ((api.I2.ConnectivityManager) o1).$init(o2, o3, o4, o5, o6);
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
                    arg4 = api.I2.AndroidInternetChecker.$allocate();
                    oA5 = api.android.net.ConnectivityManager.class;
                    oA5 = api.androidx.core.content.ContextCompat.getSystemService(arg1, oA5);
                    o1 = oA5;
                    o1 = bridge.Runtime.cast(o1, api.android.net.ConnectivityManager.class);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    l2 = 0L;
                    o0 = arg4;
                    ((api.I2.AndroidInternetChecker) o0).$init(o1, l2, i4, o5);
                case 2:
                    ((api.I2.ConnectivityManager) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(LI2/e;)LI2/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.ConnectivityManager) arg1).internetChecker;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.I2.ConnectivityManager.l;
        return o0;
    }

    /** d(LI2/e;)Ljava/util/ArrayList; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.ConnectivityManager) arg1).networkConnectivityCheckers;
        return arg1;
    }

    /** e(LI2/e;)Lp2/O; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.ConnectivityManager) arg1).scheduler;
        return arg1;
    }

    /** f(LI2/e;Landroid/net/NetworkCapabilities;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.ConnectivityManager) arg1).l(arg2);
        return iA0;
    }

    /** g(LI2/e;Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.ConnectivityManager) arg1).m(arg2, arg3);
        return arg1;
    }

    /** h(LI2/e;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.I2.ConnectivityManager) arg1).n();
        return;
    }

    /** i(LI2/e;LI2/f;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ConnectivityManager) arg1).setConnectivityState(arg2);
        return;
    }

    /** a()LI2/f; */
    public static Object getConnectivityState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ConnectivityManager) self).connectivityState;
        return o0;
    }

    /** j()LI2/e$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.I2.ConnectivityManager$c.$allocate();
        o1 = ((api.I2.ConnectivityManager) self).getConnectivityState();
        ((api.I2.ConnectivityManager$c) o0).$init(o1);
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
                        o1 = ((api.I2.ConnectivityManager) self).wifiManager;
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
                        i2 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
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
                    o2 = api.I2.ConnectivityManager.l;
                    o3 = "Failed to get Wi-Fi connection info";
                    ((api.F2.Logger) o2).warn(o3, o1);
                case 8:
                    return o0;
            }
        }
    }

    /** l(Landroid/net/NetworkCapabilities;)Z */
    public static int l(Object self, Object networkCapabilities) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 18;
        iA1 = ((api.android.net.NetworkCapabilities) networkCapabilities).hasCapability(i0);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** m(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object m(Object self, Object activeTypes, Object currentNetworkType) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.A2.CollectionExtensions.a(activeTypes);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    activeTypes = null;
                case 3:
                    if (activeTypes == null) { block = 9; continue; }
                case 4:
                    i0 = ((api.java.util.List) activeTypes).contains(currentNetworkType);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    activeTypes = api.n6.q.m0(activeTypes);
                    currentNetworkType = activeTypes;
                    currentNetworkType = bridge.Runtime.cast(currentNetworkType, api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.class);
                case 7:
                    if (currentNetworkType == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    currentNetworkType = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                case 10:
                    return currentNetworkType;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ConnectivityManager) self).serialForConnectivityState;
        o1 = api.I2.ConnectivityManager$d.$allocate();
        ((api.I2.ConnectivityManager$d) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** o(LI2/f;)V */
    public static void setConnectivityState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ConnectivityManager) self).connectivitySync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.ConnectivityManager) self).connectivityState;
                        i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg1);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.I2.ConnectivityManager.l;
                        o1 = "Network information hasn\'t been changed, let\'s do not notify about the network is changed to anybody";
                        ((api.F2.Logger) arg1).debug(o1);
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
                        o1 = api.I2.ConnectivityManager.l;
                        o2 = ((api.I2.ConnectivityManager) self).connectivityState;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Network info changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.Logger) o1).info(o2);
                        o1 = ((api.I2.ConnectivityManager) self).bus;
                        o2 = api.I2.ConnectivityState$f.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.p2.Bus) o1).b(o2, arg1);
                        o1 = ((api.I2.ConnectivityManager) self).bus;
                        o2 = api.I2.ConnectivityStateChanged.$allocate();
                        o3 = ((api.I2.ConnectivityManager) self).connectivityState;
                        ((api.I2.ConnectivityStateChanged) o2).$init(o3, arg1);
                        o3 = api.I2.ConnectivityStateChanged.class;
                        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                        ((api.p2.Bus) o1).b(o3, o2);
                        ((api.I2.ConnectivityManager) self).connectivityState = arg1;
                        arg1 = api.m6.Unit.a;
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
