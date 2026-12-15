package lowered.n1;

/** ConnectionFilter.kt (n1.b) */
public final class ConnectionFilter {
    /** Lcom/adguard/filter/NativeNetworkFilter; */
    public Object nativeNetworkFilter;
    /** Ljava/lang/Object; */
    public Object sync;
    public boolean closed;

    /** <init>(Lcom/adguard/filter/NativeNetworkFilter;)V */
    public static void initialize(Object self, Object nativeNetworkFilter) throws Throwable {
        Object o0 = null;
        o0 = "nativeNetworkFilter";
        api.kotlin.jvm.internal.Intrinsics.f(nativeNetworkFilter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n1.ConnectionFilter) self).nativeNetworkFilter = nativeNetworkFilter;
        nativeNetworkFilter = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) nativeNetworkFilter).$init();
        ((api.n1.ConnectionFilter) self).sync = nativeNetworkFilter;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n1.ConnectionFilter) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.n1.ConnectionFilter) self).closed;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        ((api.n1.ConnectionFilter) self).closed = i1;
                        o1 = ((api.n1.ConnectionFilter) self).nativeNetworkFilter;
                        ((api.java.io.Closeable) o1).close();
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

    /** f(Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule; */
    public static Object f(Object self, Object ipAddress, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ipAddress";
                    api.kotlin.jvm.internal.Intrinsics.f(ipAddress, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
                    o0 = ((api.n1.ConnectionFilter) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.n1.ConnectionFilter) self).closed;
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.n1.ConnectionFilter) self).nativeNetworkFilter;
                        ipAddress = ((api.com.adguard.filter.NativeNetworkFilter) o1).match(ipAddress, packageName);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return ipAddress;
                case 4:
                    ipAddress = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        ipAddress = "Network filter is already closed";
                        packageName = api.java.lang.IllegalStateException.$allocate();
                        ipAddress = ((api.java.lang.Object) ipAddress).$toString();
                        ((api.java.lang.IllegalStateException) packageName).$init(ipAddress);
                        throw (Throwable) packageName;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) ipAddress;
            }
        }
    }
}
