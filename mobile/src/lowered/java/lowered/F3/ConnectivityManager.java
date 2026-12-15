package lowered.F3;

/** ConnectivityManager.kt (F3.e) */
public final class ConnectivityManager {
    /** LF3/e$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Landroid/content/Context; */
    public Object context;
    /** Lm3/e; */
    public Object bus;
    /** LF3/i; */
    public Object internetChecker;
    /** Lm3/P; */
    public Object scheduler;
    /** Lm3/L; */
    public Object serialForConnectivityState;
    /** Landroid/net/ConnectivityManager; */
    public Object androidManager;
    /** Landroid/net/wifi/WifiManager; */
    public Object wifiManager;
    /** Ljava/util/ArrayList; */
    public Object networkConnectivityCheckers;
    /** Ljava/lang/Object; */
    public Object connectivitySync;
    /** LF3/f; */
    public volatile Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F3.ConnectivityManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F3.ConnectivityManager$a) o0).$init(o1);
        api.F3.ConnectivityManager.k = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.F3.ConnectivityManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.F3.ConnectivityManager.l = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;LF3/i;Lm3/P;Lm3/L;)V */
    public static void initialize(Object self, Object context, Object bus, Object internetChecker, Object scheduler, Object serialForConnectivityState) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.F3.ConnectivityManager) self).context = context;
                    ((api.F3.ConnectivityManager) self).bus = bus;
                    ((api.F3.ConnectivityManager) self).internetChecker = internetChecker;
                    ((api.F3.ConnectivityManager) self).scheduler = scheduler;
                    ((api.F3.ConnectivityManager) self).serialForConnectivityState = serialForConnectivityState;
                    bus = api.android.net.ConnectivityManager.class;
                    bus = api.androidx.core.content.ContextCompat.getSystemService(context, bus);
                    bus = bridge.Runtime.cast(bus, api.android.net.ConnectivityManager.class);
                    ((api.F3.ConnectivityManager) self).androidManager = bus;
                    internetChecker = api.android.net.wifi.WifiManager.class;
                    context = api.androidx.core.content.ContextCompat.getSystemService(context, internetChecker);
                    context = bridge.Runtime.cast(context, api.android.net.wifi.WifiManager.class);
                    ((api.F3.ConnectivityManager) self).wifiManager = context;
                    context = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) context).$init();
                    ((api.F3.ConnectivityManager) self).networkConnectivityCheckers = context;
                    context = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) context).$init();
                    ((api.F3.ConnectivityManager) self).connectivitySync = context;
                    context = api.F3.ConnectivityState$l.$allocate();
                    ((api.F3.ConnectivityState$l) context).$init();
                    ((api.F3.ConnectivityManager) self).connectivityState = context;
                    context = api.F3.ConnectivityManager.l;
                    internetChecker = "Connectivity manager is initializing...";
                    ((api.C3.Logger) context).info(internetChecker);
                    if (bus == null) { block = 5; continue; }
                case 1:
                    internetChecker = api.android.net.NetworkRequest$Builder.$allocate();
                    ((api.android.net.NetworkRequest$Builder) internetChecker).$init();
                    internetChecker = ((api.android.net.NetworkRequest$Builder) internetChecker).build();
                case 2:
                    try {
                        scheduler = api.F3.ConnectivityManager$b.$allocate();
                        ((api.F3.ConnectivityManager$b) scheduler).$init(self);
                        ((api.android.net.ConnectivityManager) bus).registerNetworkCallback(internetChecker, scheduler);
                        bus = "Connectivity manager registered the network callback successful";
                        ((api.C3.Logger) context).info(bus);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    context = caughtError;
                    bus = api.F3.ConnectivityManager.l;
                    internetChecker = "Error occurred while Connectivity manager registering";
                    ((api.C3.Logger) bus).error(internetChecker, context);
                    block = 6; continue;
                case 5:
                    bus = api.k3.AndroidVersion.a;
                    bus = ((api.k3.AndroidVersion) bus).getCurrentName();
                    internetChecker = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) internetChecker).$init();
                    scheduler = "Can\'t register a network callback, this Android version doesn\'t have the Connectivity manager, current: ";
                    ((api.java.lang.StringBuilder) internetChecker).append(scheduler);
                    ((api.java.lang.StringBuilder) internetChecker).append(bus);
                    bus = ((api.java.lang.StringBuilder) internetChecker).$toString();
                    ((api.C3.Logger) context).error(bus);
                case 6:
                    context = api.F3.ConnectivityManager.l;
                    bus = "Connectivity manager is initialized";
                    ((api.C3.Logger) context).info(bus);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Lm3/e;Lm3/N;LF3/i;)V */
    public static void initialize$2(Object self, Object context, Object bus, Object threading, Object internetChecker) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "internetChecker";
        api.kotlin.jvm.internal.Intrinsics.g(internetChecker, o0);
        o5 = ((api.m3.Threading) threading).getBackground();
        o0 = "connectivity-state-update";
        o6 = ((api.m3.Threading) threading).b(o0);
        o1 = self;
        o2 = context;
        o3 = bus;
        o4 = internetChecker;
        ((api.F3.ConnectivityManager) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;Lm3/N;LF3/i;ILkotlin/jvm/internal/h;)V */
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
                    arg4 = api.F3.AndroidInternetChecker.$allocate();
                    oA5 = api.android.net.ConnectivityManager.class;
                    oA5 = api.androidx.core.content.ContextCompat.getSystemService(arg1, oA5);
                    o1 = oA5;
                    o1 = bridge.Runtime.cast(o1, api.android.net.ConnectivityManager.class);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    l2 = 0L;
                    o0 = arg4;
                    ((api.F3.AndroidInternetChecker) o0).$init(o1, l2, i4, o5);
                case 2:
                    ((api.F3.ConnectivityManager) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(LF3/e;)LF3/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.F3.ConnectivityManager) arg1).internetChecker;
        return arg1;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.F3.ConnectivityManager.l;
        return o0;
    }

    /** d(LF3/e;)Ljava/util/ArrayList; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.F3.ConnectivityManager) arg1).networkConnectivityCheckers;
        return arg1;
    }

    /** e(LF3/e;)Lm3/P; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.F3.ConnectivityManager) arg1).scheduler;
        return arg1;
    }

    /** f(LF3/e;Landroid/net/NetworkCapabilities;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.F3.ConnectivityManager) arg1).l(arg2);
        return iA0;
    }

    /** g(LF3/e;Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.F3.ConnectivityManager) arg1).m(arg2, arg3);
        return arg1;
    }

    /** h(LF3/e;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.F3.ConnectivityManager) arg1).n();
        return;
    }

    /** i(LF3/e;LF3/f;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.F3.ConnectivityManager) arg1).setConnectivityState(arg2);
        return;
    }

    /** a()LF3/f; */
    public static Object getConnectivityState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F3.ConnectivityManager) self).connectivityState;
        return o0;
    }

    /** j()LF3/e$c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.F3.ConnectivityManager$c.$allocate();
        o1 = ((api.F3.ConnectivityManager) self).getConnectivityState();
        ((api.F3.ConnectivityManager$c) o0).$init(o1);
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
                        o1 = ((api.F3.ConnectivityManager) self).wifiManager;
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
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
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
                    o2 = api.F3.ConnectivityManager.l;
                    o3 = "Failed to get Wi-Fi connection info";
                    ((api.C3.Logger) o2).warn(o3, o1);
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
                    i0 = api.x3.CollectionExtensions.a(activeTypes);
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
                    activeTypes = api.f7.q.l0(activeTypes);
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
        o0 = ((api.F3.ConnectivityManager) self).serialForConnectivityState;
        o1 = api.F3.ConnectivityManager$d.$allocate();
        ((api.F3.ConnectivityManager$d) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(LF3/f;)V */
    public static void setConnectivityState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F3.ConnectivityManager) self).connectivitySync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.F3.ConnectivityManager) self).connectivityState;
                        i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.F3.ConnectivityManager.l;
                        o1 = "Network information hasn\'t been changed, let\'s do not notify about the network is changed to anybody";
                        ((api.C3.Logger) arg1).debug(o1);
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
                        o1 = api.F3.ConnectivityManager.l;
                        o2 = ((api.F3.ConnectivityManager) self).connectivityState;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Network info changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) o1).info(o2);
                        o1 = ((api.F3.ConnectivityManager) self).bus;
                        o2 = api.F3.ConnectivityState$f.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.m3.Bus$e) o1).a(o2, arg1);
                        o1 = ((api.F3.ConnectivityManager) self).bus;
                        o2 = api.F3.ConnectivityStateChanged.$allocate();
                        o3 = ((api.F3.ConnectivityManager) self).connectivityState;
                        ((api.F3.ConnectivityStateChanged) o2).$init(o3, arg1);
                        o3 = api.F3.ConnectivityStateChanged.class;
                        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                        ((api.m3.Bus$e) o1).a(o3, o2);
                        ((api.F3.ConnectivityManager) self).connectivityState = arg1;
                        arg1 = api.e7.Unit.a;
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
