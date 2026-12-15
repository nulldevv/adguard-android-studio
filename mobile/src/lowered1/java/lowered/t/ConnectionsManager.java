package lowered.t;

/** ConnectionsManager.kt (t.c) */
public final class ConnectionsManager {
    /** Lt/c$a; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Ljava/nio/ByteBuffer; */
    public static Object h;
    /** Ljava/nio/CharBuffer; */
    public static Object i;
    /** Ljava/util/regex/Pattern; */
    public static Object j;
    /** Ljava/util/regex/Pattern; */
    public static Object k;
    /** Ljava/lang/Boolean; */
    public Object isRootAccessGiven;
    /** Landroid/net/ConnectivityManager; */
    public Object connectivityManager;
    /** Landroid/content/pm/PackageManager; */
    public Object packageManager;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object connections;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object socketsCount;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.t.ConnectionsManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t.ConnectionsManager$a) o0).$init(o1);
        api.t.ConnectionsManager.f = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.t.ConnectionsManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.t.ConnectionsManager.g = o0;
        i0 = 0x61a80;
        o1 = api.java.nio.ByteBuffer.allocateDirect(i0);
        api.t.ConnectionsManager.h = o1;
        o0 = api.java.nio.CharBuffer.allocate(i0);
        api.t.ConnectionsManager.i = o0;
        o0 = "\\s+\\d+:\\s([0-9A-F]{32}):([0-9A-F]{4})\\s([0-9A-F]{32}):([0-9A-F]{4})\\s([0-9A-F]{2})\\s[0-9A-F]{8}:[0-9A-F]{8}\\s[0-9A-F]{2}:[0-9A-F]{8}\\s[0-9A-F]{8}\\s+([0-9A-F]+)";
        i1 = 3;
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.t.ConnectionsManager.j = o0;
        o0 = "\\s+\\d+:\\s([0-9A-F]{8}):([0-9A-F]{4})\\s([0-9A-F]{8}):([0-9A-F]{4})\\s([0-9A-F]{2})\\s[0-9A-F]{8}:[0-9A-F]{8}\\s[0-9A-F]{2}:[0-9A-F]{8}\\s[0-9A-F]{8}\\s+([0-9A-F]+)";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.t.ConnectionsManager.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object context, Object isRootAccessGiven) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.t.ConnectionsManager) self).isRootAccessGiven = isRootAccessGiven;
                    isRootAccessGiven = "connectivity";
                    isRootAccessGiven = ((api.android.content.Context) context).getSystemService(isRootAccessGiven);
                    i0 = (isRootAccessGiven instanceof api.android.net.ConnectivityManager ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    isRootAccessGiven = bridge.Runtime.cast(isRootAccessGiven, api.android.net.ConnectivityManager.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    isRootAccessGiven = null;
                case 3:
                    ((api.t.ConnectionsManager) self).connectivityManager = isRootAccessGiven;
                    context = ((api.android.content.Context) context).getPackageManager();
                    ((api.t.ConnectionsManager) self).packageManager = context;
                    context = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) context).$init();
                    ((api.t.ConnectionsManager) self).connections = context;
                    context = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
                    iA2 = 0;
                    isRootAccessGiven = null;
                    ((api.java.util.concurrent.atomic.AtomicInteger) context).$init(iA2);
                    ((api.t.ConnectionsManager) self).socketsCount = context;
                    return;
            }
        }
    }

    /** h(Lt/c;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;ZILjava/lang/Object;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object h(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA4 = null;
                case 2:
                    arg1 = ((api.t.ConnectionsManager) arg1).g(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** a(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;I)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object a(Object self, Object sourceAddress, Object destinationAddress, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t.ConnectionsManager) self).s(uid);
                    o1 = "com.adguard.system";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = -1;
                    if (uid != i1) { block = 3; continue; }
                case 2:
                    uid = 1000;
                case 3:
                    o1 = api.com.adguard.corelibs.proxy.ConnectionInfo.$allocate();
                    ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).$init(sourceAddress, destinationAddress, uid, o0);
                    return o1;
            }
        }
    }

    /** b(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object b(Object self, Object local, Object remote) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.corelibs.proxy.ConnectionInfo.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "com.adguard.system";
        ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).$init(local, remote, i1, o2);
        return o0;
    }

    /** c(Ljava/lang/String;)Ljava/net/InetAddress; */
    public static Object c(Object self, Object addressHex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (addressHex == null) { block = 3; continue; }
                case 1:
                    try {
                        i1 = ((api.java.lang.String) addressHex).length();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o1 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        i2 = ((api.java.lang.Integer) o1).intValue();
                        i3 = 8;
                        if (i2 != i3) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.t.ConnectionsManager) self).u(addressHex);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        if (o1 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        i1 = ((api.java.lang.Integer) o1).intValue();
                        i2 = 32;
                        if (i1 != i2) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        o1 = "0000000000000000FFFF0000";
                        i2 = 0;
                        o2 = null;
                        i3 = 2;
                        i1 = api.N8.o.K(addressHex, o1, i2, i3, o0);
                        if (i1 == 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        i1 = 24;
                        o1 = ((api.java.lang.String) addressHex).substring(i1);
                        o2 = "substring(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        o0 = ((api.t.ConnectionsManager) self).u(o1);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.t.ConnectionsManager) self).v(addressHex);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    try {
                        o1 = api.t.ConnectionsManager.g;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Wrong InetAddress hex ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(addressHex);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).warn(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o2 = api.t.ConnectionsManager.g;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Cannot make InetAddress from ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(addressHex);
                    addressHex = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).error(addressHex, o1);
                case 17:
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Ljava/net/InetSocketAddress; */
    public static Object d(Object self, Object addressHex, Object portEntry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    addressHex = ((api.t.ConnectionsManager) self).c(addressHex);
                    i0 = 0;
                    o0 = null;
                    if (addressHex != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = 16;
                case 3:
                    try {
                        portEntry = api.java.lang.Integer.valueOf(portEntry, i1);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = api.java.net.InetSocketAddress.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(portEntry);
                    iA2 = ((api.java.lang.Integer) portEntry).intValue();
                    ((api.java.net.InetSocketAddress) o0).$init$2(addressHex, iA2);
                    return o0;
                case 5:
                    addressHex = api.t.ConnectionsManager.g;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Port cannot be parsed from the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(portEntry);
                    portEntry = " string";
                    ((api.java.lang.StringBuilder) o1).append(portEntry);
                    portEntry = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) addressHex).error(portEntry);
                    return o0;
            }
        }
    }

    /** e(I)V */
    public static void e(Object self, int number) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t.ConnectionsManager) self).socketsCount;
                    i1 = -number;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).addAndGet(i1);
                    o1 = api.t.ConnectionsManager.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Sockets count decreased on ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(number);
                    oA1 = ", total count: ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).debug(oA1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.t.ConnectionsManager) self).socketsCount;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.atomic.AtomicInteger) oA1).set(i0);
                case 2:
                    return;
            }
        }
    }

    /** f(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object f(Object self, Object source, Object destination, Object protocol) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.g(source, o0);
                    o0 = "protocol";
                    api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidQOrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    source = ((api.t.ConnectionsManager) self).i(source, destination, protocol);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    source = ((api.t.ConnectionsManager) self).j(source, destination, protocol, i0);
                case 3:
                    return source;
            }
        }
    }

    /** g(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object g(Object self, Object source, Object destination, Object protocol, int nullifyDestination) throws Throwable {
        Object o0 = null;
        o0 = "protocol";
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
        source = ((api.t.ConnectionsManager) self).j(source, destination, protocol, nullifyDestination);
        return source;
    }

    /** i(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object i(Object self, Object source, Object arg2, Object protocol) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    source = api.t.ConnectionsManager.g;
                    arg2 = "The destination address is null, do nothing";
                    ((api.C3.Logger) source).error(arg2);
                    return o0;
                case 2:
                    try {
                        o1 = api.com.adguard.corelibs.network.Protocol.TCP;
                        if (protocol != o1) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        iA3 = 6;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        iA3 = 17;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.t.ConnectionsManager) self).connectivityManager;
                        if (o1 == null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        iA3 = api.t.b.a(o1, iA3, source, arg2);
                        source = ((api.t.ConnectionsManager) self).a(source, arg2, iA3);
                        return source;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        source = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        source = api.t.ConnectionsManager.g;
                        arg2 = "Can\'t get the Connectivity service";
                        ((api.C3.Logger) source).warn(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    return o0;
                case 10:
                    arg2 = api.t.ConnectionsManager.g;
                    protocol = "Can\'t find a connection info by Connectivity service";
                    ((api.C3.Logger) arg2).warn(protocol, source);
                    return o0;
            }
        }
    }

    /** j(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object j(Object self, Object arg1, Object destination, Object arg3, int nullifyDestination) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.t.ConnectionsManager.g;
                    destination = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) destination).$init();
                    oA4 = "source address is null, protocol=";
                    ((api.java.lang.StringBuilder) destination).append(oA4);
                    ((api.java.lang.StringBuilder) destination).append$2(arg3);
                    destination = ((api.java.lang.StringBuilder) destination).$toString();
                    ((api.C3.Logger) arg1).warn(destination);
                    return o0;
                case 2:
                    o1 = api.t.ConnectionsManager$b.a;
                    i2 = ((api.java.lang.Enum) arg3).ordinal();
                    i1 = ((int[]) o1)[i2];
                    switch (i1) {
                        case 1: block = 6; continue;
                        case 2: block = 6; continue;
                        case 3: block = 6; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 4; continue;
                        case 8: block = 4; continue;
                        case 9: block = 4; continue;
                    }
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.t.ConnectionsManager.g;
                    destination = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) destination).$init();
                    oA4 = "Protocol ";
                    ((api.java.lang.StringBuilder) destination).append(oA4);
                    ((api.java.lang.StringBuilder) destination).append$2(arg3);
                    arg3 = " couldn\'t be received, it\'s an error";
                    ((api.java.lang.StringBuilder) destination).append(arg3);
                    destination = ((api.java.lang.StringBuilder) destination).$toString();
                    ((api.C3.Logger) arg1).error(destination);
                    return o0;
                case 5:
                    arg3 = "/proc/net/tcp";
                    o0 = "/proc/net/tcp6";
                    arg3 = api.e7.Tuples$t.a(arg3, o0);
                    block = 7; continue;
                case 6:
                    arg3 = "/proc/net/udp";
                    o0 = "/proc/net/udp6";
                    arg3 = api.e7.Tuples$t.a(arg3, o0);
                case 7:
                    o0 = ((api.e7.Tuples$n) arg3).a();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    arg3 = ((api.e7.Tuples$n) arg3).b();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    o5 = api.t.ConnectionsManager.k;
                    o0 = "IPV4_PATTERN";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
                    o1 = self;
                    o2 = arg1;
                    o3 = destination;
                    i4 = nullifyDestination;
                    o0 = ((api.t.ConnectionsManager) o1).k(o2, o3, i4, o5, o6);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o4 = api.t.ConnectionsManager.j;
                    o0 = "IPV6_PATTERN";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = self;
                    o1 = arg1;
                    o2 = destination;
                    i3 = nullifyDestination;
                    o5 = arg3;
                    o0 = ((api.t.ConnectionsManager) o0).k(o1, o2, i3, o4, o5);
                case 9:
                    return o0;
            }
        }
    }

    /** k(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;ZLjava/util/regex/Pattern;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object k(Object self, Object sourceAddress, Object destination, int nullifyDestination, Object parserPattern, Object procNetFilePath) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o15 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l5 = 0L, l10 = 0L, l13 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = procNetFilePath;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o3 = api.t.ConnectionsManager.g;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 76; continue;
                    }
                case 2:
                    i4 = 0;
                    o4 = null;
                case 3:
                    try {
                        o0 = api.k3.AndroidVersion.a;
                        i0 = ((api.k3.AndroidVersion) o0).isAndroidP();
                        if (i0 == 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 4:
                    try {
                        o0 = api.t.ConnectionsManager.h;
                        o6 = "FILE_BUFFER";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o6);
                        o6 = api.t.ConnectionsManager.i;
                        o7 = "CHAR_BUFFER";
                        api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 5:
                    i7 = 0;
                    o7 = null;
                case 6:
                    try {
                        o8 = api.java.io.File.$allocate();
                        ((api.java.io.File) o8).$init(o2);
                        i9 = ((api.java.io.File) o8).exists();
                        if (i9 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o6 = "File ";
                        ((api.java.lang.StringBuilder) o0).append(o6);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o6 = " does not exist";
                        ((api.java.lang.StringBuilder) o0).append(o6);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) o3).debug(o0);
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o9 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o9).$init(o8);
                        o8 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o9, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i9 = ((api.java.nio.Buffer) o0).capacity();
                        l10 = api.java.lang.System.currentTimeMillis();
                        i12 = i7;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        o13 = ((api.java.nio.ByteBuffer) o0).array();
                        i13 = ((api.java.io.FileInputStream) o8).read(o13, i12, i9);
                        i12 = i12 + i13;
                        i9 = i9 - i13;
                        if (i13 < 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        l13 = api.java.lang.System.currentTimeMillis();
                        l13 = l13 - l10;
                        o15 = o6;
                        l5 = 1000L;
                        i13 = Long.compare(l13, l5);
                        if (i13 <= 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        o9 = api.t.ConnectionsManager.g;
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        o11 = "Hit timeout ";
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        ((api.java.lang.StringBuilder) o10).append(l5);
                        o5 = "ms while reading from the ";
                        ((api.java.lang.StringBuilder) o10).append(o5);
                        ((api.java.lang.StringBuilder) o10).append(o2);
                        o5 = ": already read=";
                        ((api.java.lang.StringBuilder) o10).append(o5);
                        ((api.java.lang.StringBuilder) o10).append(i12);
                        o5 = ((api.java.lang.StringBuilder) o10).$toString();
                        ((api.C3.Logger) o9).warn(o5);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        o5 = o0;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        if (i9 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        o5 = api.t.ConnectionsManager.g;
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o9 = "Buffer was exhausted while reading ";
                        ((api.java.lang.StringBuilder) o6).append(o9);
                        ((api.java.lang.StringBuilder) o6).append(o2);
                        o6 = ((api.java.lang.StringBuilder) o6).$toString();
                        ((api.C3.Logger) o5).warn(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    block = 20; continue;
                case 18:
                    o6 = o15;
                    block = 11; continue;
                case 19:
                    o15 = o6;
                case 20:
                    try {
                        api.q7.Closeable.a(o8, o4);
                        ((api.java.nio.CharBuffer) o15).clear();
                        i5 = i7;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        if (i5 >= i12) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i6 = ((api.java.nio.ByteBuffer) o0).get(i5);
                        i6 = (char) i6;
                        o8 = o15;
                        ((api.java.nio.CharBuffer) o8).put(i6);
                        i5 = i5 + 1;
                        o15 = o8;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        o8 = o15;
                        ((api.java.nio.CharBuffer) o8).flip();
                        ((api.java.nio.CharBuffer) o8).limit(i12);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    i7 = 1;
                    block = 29; continue;
                case 25:
                    try {
                        throw (Throwable) o5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    o0 = caughtError;
                    o6 = o0;
                case 27:
                    try {
                        api.q7.Closeable.a(o8, o5);
                        throw (Throwable) o6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "The error occurred while reading the \'";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o6 = "\' file";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.Logger) o3).error(o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 29:
                    if (i7 != 0) { block = 36; continue; }
                case 30:
                    bridge.Runtime.unlock(self);
                    return o4;
                case 31:
                    o0 = caughtError;
                    block = 74; continue;
                case 32:
                    try {
                        o0 = ((api.t.ConnectionsManager) o1).isRootAccessGiven;
                        o5 = api.java.lang.Boolean.TRUE;
                        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o5);
                        if (i0 == 0) { block = 72; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 33:
                    try {
                        o0 = api.t.ConnectionsManager.i;
                        o5 = "CHAR_BUFFER";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                        i0 = ((api.t.ConnectionsManager) o1).q(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 34:
                    if (i0 != 0) { block = 36; continue; }
                case 35:
                    bridge.Runtime.unlock(self);
                    return o4;
                case 36:
                    try {
                        o0 = api.t.ConnectionsManager.i;
                        i5 = ((api.java.nio.Buffer) o0).limit();
                        if (i5 != 0) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 37:
                    try {
                        o0 = api.t.ConnectionsManager.g;
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Proc file contains nothing, path: ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.Logger) o0).warn(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 38:
                    bridge.Runtime.unlock(self);
                    return o4;
                case 39:
                    try {
                        o5 = "CHAR_BUFFER";
                        api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                        o5 = api.t.ConnectionsManager.g;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 40:
                    o6 = parserPattern;
                case 41:
                    try {
                        o0 = ((api.java.util.regex.Pattern) o6).matcher(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 42:
                    try {
                        i6 = ((api.java.util.regex.Matcher) o0).find();
                        if (i6 == 0) { block = 71; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 43:
                    try {
                        i6 = 1;
                        o7 = ((api.java.util.regex.Matcher) o0).group(i6);
                        if (o7 != null) { block = 46; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 44:
                    try {
                        o6 = api.t.ConnectionsManager.g;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Source address not found, the matcher ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append$2(o0);
                        o0 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o6).n(o0);
                        block = 71; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 45:
                    try {
                        o0 = caughtError;
                        block = 70; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 46:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o7);
                        i8 = 2;
                        o8 = ((api.java.util.regex.Matcher) o0).group(i8);
                        if (o8 != null) { block = 48; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 47:
                    try {
                        o6 = api.t.ConnectionsManager.g;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Source port not found, the matcher: ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append$2(o0);
                        o0 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o6).n(o0);
                        block = 71; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 48:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o8);
                        i9 = 6;
                        o9 = ((api.java.util.regex.Matcher) o0).group(i9);
                        if (o9 != null) { block = 50; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 49:
                    try {
                        o6 = api.t.ConnectionsManager.g;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Uid not found the matcher: ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append$2(o0);
                        o0 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o6).n(o0);
                        block = 71; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 50:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o9);
                        i10 = 16;
                        o10 = api.java.lang.Integer.valueOf(o8, i10);
                        i11 = ((api.java.net.InetSocketAddress) sourceAddress).getPort();
                        if (o10 != null) { block = 52; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 51:
                    try {
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 52:
                    try {
                        i10 = ((api.java.lang.Integer) o10).intValue();
                        if (i10 == i11) { block = 54; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 53:
                    try {
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 54:
                    try {
                        o7 = ((api.t.ConnectionsManager) o1).d(o7, o8);
                        o8 = sourceAddress;
                        i10 = api.kotlin.jvm.internal.Intrinsics.b(o7, o8);
                        if (i10 == 0) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 55:
                    try {
                        if (nullifyDestination == 0) { block = 57; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 56:
                    try {
                        o0 = o4;
                        block = 68; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 57:
                    try {
                        i6 = 3;
                        o6 = ((api.java.util.regex.Matcher) o0).group(i6);
                        if (o6 != null) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 58:
                    try {
                        o6 = api.t.ConnectionsManager.g;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Destination address not found, the mather: ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append$2(o0);
                        o0 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o6).n(o0);
                        block = 71; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 59:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        i8 = 4;
                        o8 = ((api.java.util.regex.Matcher) o0).group(i8);
                        if (o8 != null) { block = 61; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 60:
                    try {
                        o6 = api.t.ConnectionsManager.g;
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Destination port not found, the matcher: ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append$2(o0);
                        o0 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.Logger) o6).n(o0);
                        block = 71; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 61:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o8);
                        o0 = ((api.t.ConnectionsManager) o1).d(o6, o8);
                        if (o0 == null) { block = 65; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 62:
                    try {
                        o6 = ((api.java.net.InetSocketAddress) o0).getAddress();
                        if (o6 == null) { block = 65; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 63:
                    try {
                        i6 = ((api.java.net.InetAddress) o6).isAnyLocalAddress();
                        if (i6 != 0) { block = 65; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 64:
                    try {
                        block = 68; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 65:
                    try {
                        if (destination != null) { block = 67; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 66:
                    try {
                        block = 56; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 67:
                    try {
                        o0 = destination;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 68:
                    try {
                        o6 = api.java.lang.Integer.valueOf(o9);
                        api.kotlin.jvm.internal.Intrinsics.d(o6);
                        i6 = ((api.java.lang.Integer) o6).intValue();
                        o4 = ((api.t.ConnectionsManager) o1).a(o7, o0, i6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 45; continue;
                    }
                case 69:
                    block = 71; continue;
                case 70:
                    try {
                        o6 = "The error occurred while finding the connection info from the /proc/net table";
                        ((api.C3.Logger) o5).error(o6, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 71:
                    bridge.Runtime.unlock(self);
                    return o4;
                case 72:
                    try {
                        o0 = "The device is not rooted, we can\'t read system files on Android 10 or newer without root";
                        ((api.C3.Logger) o3).error(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 73:
                    bridge.Runtime.unlock(self);
                    return o4;
                case 74:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "The error occurred while finding the connection info from \'";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = "\' file";
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.C3.Logger) o3).error(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 76; continue;
                    }
                case 75:
                    bridge.Runtime.unlock(self);
                    return o4;
                case 76:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** l(J)Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public static Object l(Object self, long id) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t.ConnectionsManager) self).connections;
                    oA1 = api.java.lang.Long.valueOf(id);
                    oA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.t.Connection.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.t.Connection) oA1).a();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** m(I)Ljava/lang/String; */
    public static Object m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t.ConnectionsManager.g;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.t.ConnectionsManager) self).packageManager;
                        o2 = ((api.android.content.pm.PackageManager) o2).getPackagesForUid(arg1);
                        if (o2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o2);
                        o2 = api.f7.i.J(o2);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    o1 = o2;
                    block = 5; continue;
                case 4:
                    o2 = caughtError;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error getting package name, uid=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).error(oA1, o2);
                case 5:
                    return o1;
            }
        }
    }

    /** n(I)Z */
    public static int n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t.ConnectionsManager) self).socketsCount;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).addAndGet(arg1);
                    o1 = api.t.ConnectionsManager.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Sockets count increased on ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = ", total count: ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).debug(oA1);
                    l2 = api.com.adguard.corelibs.CoreLibs.getOpenDescriptorsLimit();
                    l4 = 100L;
                    l2 = l2 - l4;
                    l4 = (long) i0;
                    arg1 = Long.compare(l4, l2);
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "The number of open connections has been maxed out. Current limit: ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(l2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.C3.Logger) o1).a(oA1);
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** o(J)Z */
    public static int o(Object self, long id) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t.ConnectionsManager) self).connections;
                    oA1 = api.java.lang.Long.valueOf(id);
                    oA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.t.Connection.class);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = ((api.t.Connection) oA1).b();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.adguard.corelibs.tcpip.ConnectionRequestResult) oA1).getResultType();
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    oA1 = null;
                case 4:
                    oA2 = api.com.adguard.corelibs.tcpip.ConnectionRequestResultType.BYPASS;
                    if (oA1 != oA2) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    oA1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** p(J)Z */
    public static int p(Object self, long id) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t.ConnectionsManager) self).connections;
                    oA1 = api.java.lang.Long.valueOf(id);
                    oA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.t.Connection.class);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = ((api.t.Connection) oA1).b();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.adguard.corelibs.tcpip.ConnectionRequestResult) oA1).getResultType();
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    oA1 = null;
                case 4:
                    oA2 = api.com.adguard.corelibs.tcpip.ConnectionRequestResultType.REDIRECT;
                    if (oA1 != oA2) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    oA1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** q(Ljava/lang/String;Ljava/nio/CharBuffer;)Z */
    public static int q(Object self, Object procFilePath, Object buffer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t.ConnectionsManager.g;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.I5.Scp343.a;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "cat ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(procFilePath);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        buffer = ((api.I5.Scp343) o2).a(o3, buffer);
                        ((api.I5.ShellResult) buffer).get();
                        iA2 = ((api.I5.ShellResult) buffer).isCancelled();
                        if (iA2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        buffer = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) buffer).$init();
                        o2 = "Buffer was exhausted while reading the \'";
                        ((api.java.lang.StringBuilder) buffer).append(o2);
                        ((api.java.lang.StringBuilder) buffer).append(procFilePath);
                        o2 = "\' file";
                        ((api.java.lang.StringBuilder) buffer).append(o2);
                        buffer = ((api.java.lang.StringBuilder) buffer).$toString();
                        ((api.C3.Logger) o0).warn(buffer);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 7; continue;
                case 4:
                    buffer = caughtError;
                    block = 6; continue;
                case 5:
                    i1 = 1;
                    block = 7; continue;
                case 6:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while reading the \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(procFilePath);
                    procFilePath = "\' file under root";
                    ((api.java.lang.StringBuilder) o2).append(procFilePath);
                    procFilePath = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(procFilePath, buffer);
                case 7:
                    return i1;
            }
        }
    }

    /** r(J)V */
    public static void r(Object self, long id) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.t.ConnectionsManager) self).connections;
        oA1 = api.java.lang.Long.valueOf(id);
        ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(oA1);
        return;
    }

    /** s(I)Ljava/lang/String; */
    public static Object s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    o1 = "com.adguard.system";
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = api.t.ConnectionsManager.g;
                    o0 = "Invalid UID is returned which means that connection not found";
                    ((api.C3.Logger) oA1).info(o0);
                    return o1;
                case 2:
                    o0 = api.x5.ReservedApps.a;
                    o0 = ((api.x5.ReservedApps) o0).c(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.t.ConnectionsManager) self).m(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.t.ConnectionsManager.g;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot find packages for uid ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).warn(oA1);
                    block = 6; continue;
                case 5:
                    o1 = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** t(JLcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V */
    public static void t(Object self, long id, Object info, Object requestResult) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.g(info, o0);
        o0 = "requestResult";
        api.kotlin.jvm.internal.Intrinsics.g(requestResult, o0);
        oA1 = api.java.lang.Long.valueOf(id);
        oA2 = ((api.t.ConnectionsManager) self).connections;
        o0 = api.t.Connection.$allocate();
        ((api.t.Connection) o0).$init(info, requestResult);
        ((api.java.util.Map) oA2).put(oA1, o0);
        return;
    }

    /** u(Ljava/lang/String;)Ljava/net/InetAddress; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 3; continue; }
                case 2:
                    i4 = 3 - i3;
                    i5 = i3 * 2;
                    i6 = i5 + 2;
                    o5 = ((api.java.lang.String) arg1).substring(i5, i6);
                    o6 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i6 = 16;
                    i6 = api.N8.a.a(i6);
                    i5 = api.java.lang.Integer.parseInt(o5, i6);
                    i5 = (byte) i5;
                    ((byte[]) o1)[i4] = (byte) i5;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.G5.Networker.n;
                    i0 = 0;
                    o0 = null;
                    i3 = 2;
                    arg1 = api.G5.Networker.y(arg1, o1, i2, i3, o0);
                    return arg1;
            }
        }
    }

    /** v(Ljava/lang/String;)Ljava/net/InetAddress; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    o1 = new byte[i0];
                    o2 = api.java.nio.ByteBuffer.wrap(o1);
                    o3 = api.java.nio.ByteOrder.nativeOrder();
                    o2 = ((api.java.nio.ByteBuffer) o2).order(o3);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 4;
                    if (i4 >= i5) { block = 3; continue; }
                case 2:
                    i5 = i4 * 8;
                    i4 = i4 + 1;
                    i6 = i4 * 8;
                    o5 = ((api.java.lang.String) arg1).substring(i5, i6);
                    o6 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i5 = api.N8.UStrings.b(o5, i0);
                    ((api.java.nio.ByteBuffer) o2).putInt(i5);
                    block = 1; continue;
                case 3:
                    arg1 = api.G5.Networker.n;
                    i0 = 2;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.G5.Networker.y(arg1, o1, i3, i0, o2);
                    return arg1;
            }
        }
    }
}
