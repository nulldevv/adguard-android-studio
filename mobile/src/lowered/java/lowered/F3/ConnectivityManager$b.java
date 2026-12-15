package lowered.F3;

/** ConnectivityManager.kt (F3.e$b) */
public final class ConnectivityManager$b {
    /** LF3/e; */
    public Object a;

    /** <init>(LF3/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.F3.ConnectivityManager$b) self).a = arg1;
        ((api.android.net.ConnectivityManager$NetworkCallback) self).$init();
        return;
    }

    /** onAvailable(Landroid/net/Network;)V */
    public static void onAvailable(Object self, Object network) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i6 = 0, i9 = 0, i13 = 0, i16 = 0, i17 = 0;
        long l2 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = network;
                    o2 = "network";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    ((api.android.net.ConnectivityManager$NetworkCallback) self).$parent$onAvailable(network);
                    o2 = api.F3.ConnectivityManager.c();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Network available: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).debug(o3);
                    o2 = ((api.F3.ConnectivityManager$b) o1).a;
                    o15 = api.F3.ConnectivityManager.d(o2);
                    o14 = ((api.F3.ConnectivityManager$b) o1).a;
                    bridge.Runtime.lock(o15);
                case 1:
                    try {
                        o13 = api.F3.NetworkConnectivityChecker.$allocate();
                        o4 = api.F3.InternetState.Connecting;
                        o5 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                        o7 = api.F3.ConnectivityManager.b(o14);
                        o8 = api.F3.ConnectivityManager.e(o14);
                        o12 = api.F3.ConnectivityManager$b$a.$allocate();
                        ((api.F3.ConnectivityManager$b$a) o12).$init(o14);
                        i16 = 192;
                        i17 = 0;
                        o17 = null;
                        i6 = 0;
                        o6 = null;
                        i9 = 0;
                        o9 = null;
                        l10 = 0L;
                        o2 = o13;
                        o3 = network;
                        o0 = o13;
                        i13 = i16;
                        o16 = o14;
                        o14 = o17;
                        ((api.F3.NetworkConnectivityChecker) o2).$init(o3, o4, o5, i6, o7, o8, i9, l10, o12, i13, o14);
                        l2 = 10L;
                        ((api.F3.NetworkConnectivityChecker) o0).q(l2);
                        o2 = api.F3.ConnectivityManager.d(o16);
                        ((api.java.util.ArrayList) o2).add(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o15);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(o15);
                    throw (Throwable) o0;
            }
        }
    }

    /** onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V */
    public static void onCapabilitiesChanged(Object self, Object network, Object networkCapabilities) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "network";
                    api.kotlin.jvm.internal.Intrinsics.g(network, o0);
                    o0 = "networkCapabilities";
                    api.kotlin.jvm.internal.Intrinsics.g(networkCapabilities, o0);
                    o0 = ((api.F3.ConnectivityManager$b) self).a;
                    o0 = api.F3.ConnectivityManager.d(o0);
                    o1 = ((api.F3.ConnectivityManager$b) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.F3.ConnectivityManager.d(o1);
                        o3 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o3).$init();
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o5 = o4;
                        o5 = bridge.Runtime.cast(o5, api.F3.NetworkConnectivityChecker.class);
                        o5 = ((api.F3.NetworkConnectivityChecker) o5).getNetwork();
                        i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, network);
                        if (i5 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.Collection) o3).add(o4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        network = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        network = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.java.util.Iterator) network).hasNext();
                        if (i2 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.java.util.Iterator) network).next();
                        o2 = bridge.Runtime.cast(o2, api.F3.NetworkConnectivityChecker.class);
                        i3 = api.F3.ConnectivityManager.f(o1, networkCapabilities);
                        ((api.F3.NetworkConnectivityChecker) o2).setRoaming(i3);
                        o3 = ((api.F3.NetworkConnectivityChecker) o2).getNetworkType();
                        o4 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                        if (o3 != o4) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        i3 = 0;
                        o3 = null;
                        i3 = ((api.android.net.NetworkCapabilities) networkCapabilities).hasTransport(i3);
                        if (i3 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o3 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o3 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        ((api.F3.NetworkConnectivityChecker) o2).setNetworkType(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        i3 = 17;
                        i3 = ((api.android.net.NetworkCapabilities) networkCapabilities).hasCapability(i3);
                        if (i3 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        ((api.F3.NetworkConnectivityChecker) o2).i();
                        o3 = api.F3.InternetState.Unavailable;
                        ((api.F3.NetworkConnectivityChecker) o2).setInternetState(o3);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.F3.NetworkConnectivityChecker) o2).getInternetState();
                        o4 = api.F3.InternetState.Unavailable;
                        if (o3 != o4) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        l3 = 10L;
                        ((api.F3.NetworkConnectivityChecker) o2).q(l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        api.F3.ConnectivityManager.h(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        network = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    bridge.Runtime.unlock(o0);
                    return;
                case 20:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) network;
            }
        }
    }

    /** onLost(Landroid/net/Network;)V */
    public static void onLost(Object self, Object network) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "network";
                    api.kotlin.jvm.internal.Intrinsics.g(network, o0);
                    ((api.android.net.ConnectivityManager$NetworkCallback) self).$parent$onLost(network);
                    o0 = api.F3.ConnectivityManager.c();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Network lost: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(network);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = ((api.F3.ConnectivityManager$b) self).a;
                    o0 = api.F3.ConnectivityManager.d(o0);
                    o1 = ((api.F3.ConnectivityManager$b) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.F3.ConnectivityManager.d(o1);
                        o3 = api.F3.ConnectivityManager$b$b.$allocate();
                        ((api.F3.ConnectivityManager$b$b) o3).$init(network);
                        iA1 = api.f7.q.I(o2, o3);
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.F3.ConnectivityManager.h(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    network = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) network;
            }
        }
    }
}
