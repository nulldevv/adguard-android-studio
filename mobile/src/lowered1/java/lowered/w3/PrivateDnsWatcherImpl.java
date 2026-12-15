package lowered.w3;

/** PrivateDnsWatcherImpl.kt (w3.m) */
public final class PrivateDnsWatcherImpl {
    /** Lw3/m$a; */
    public static Object g;
    /** LC3/n; */
    public static Object h;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Ljava/util/concurrent/CopyOnWriteArraySet; */
    public Object listeners;
    /** Ljava/util/HashMap; */
    public Object privateDnsNetworks;
    /** Landroid/net/ConnectivityManager$NetworkCallback; */
    public Object networkCallback;
    /** Lw3/j; */
    public Object lastState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w3.PrivateDnsWatcherImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w3.PrivateDnsWatcherImpl$a) o0).$init(o1);
        api.w3.PrivateDnsWatcherImpl.g = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.w3.PrivateDnsWatcherImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.w3.PrivateDnsWatcherImpl.h = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w3.PrivateDnsWatcherImpl) self).context = context;
        context = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) context).$init();
        ((api.w3.PrivateDnsWatcherImpl) self).sync = context;
        context = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArraySet) context).$init();
        ((api.w3.PrivateDnsWatcherImpl) self).listeners = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.w3.PrivateDnsWatcherImpl) self).privateDnsNetworks = context;
        context = api.w3.PrivateDnsState$a.a;
        ((api.w3.PrivateDnsWatcherImpl) self).lastState = context;
        return;
    }

    /** b(Lw3/m;Landroid/net/Network;Lw3/j;)Lw3/j; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.w3.PrivateDnsWatcherImpl) arg1).f(arg2, arg3);
        return arg1;
    }

    /** c(Lw3/m;Lw3/j;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.w3.PrivateDnsWatcherImpl) arg1).h(arg2);
        return;
    }

    /** d(Lw3/m;Landroid/net/LinkProperties;)Lw3/j; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.w3.PrivateDnsWatcherImpl) arg1).i(arg2);
        return arg1;
    }

    /** a(Lw3/k;)V */
    public static void a(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.w3.PrivateDnsWatcherImpl) self).listeners;
        ((api.java.util.concurrent.CopyOnWriteArraySet) o0).add(listener);
        return;
    }

    /** e()Lw3/j; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w3.PrivateDnsWatcherImpl) self).privateDnsNetworks;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.w3.PrivateDnsState.class);
                    i3 = (o3 instanceof api.w3.PrivateDnsState$c ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.w3.PrivateDnsState.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.w3.PrivateDnsWatcherImpl) self).privateDnsNetworks;
                    o0 = ((api.java.util.HashMap) o0).values();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.f7.q.m0(o0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.w3.PrivateDnsState.class);
                case 7:
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.w3.PrivateDnsState$a.a;
                case 9:
                    return o2;
            }
        }
    }

    /** f(Landroid/net/Network;Lw3/j;)Lw3/j; */
    public static Object f(Object self, Object network, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w3.PrivateDnsWatcherImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.w3.PrivateDnsWatcherImpl) self).networkCallback;
                        i2 = 0;
                        o2 = null;
                        if (o1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        if (state != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o1 = api.w3.PrivateDnsState$a.a;
                        i1 = api.kotlin.jvm.internal.Intrinsics.b(state, o1);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        state = ((api.w3.PrivateDnsWatcherImpl) self).privateDnsNetworks;
                        ((api.java.util.HashMap) state).remove(network);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        network = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.w3.PrivateDnsWatcherImpl) self).privateDnsNetworks;
                        ((api.java.util.HashMap) o1).put(network, state);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        network = ((api.w3.PrivateDnsWatcherImpl) self).e();
                        state = ((api.w3.PrivateDnsWatcherImpl) self).lastState;
                        iA2 = api.kotlin.jvm.internal.Intrinsics.b(network, state);
                        if (iA2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        ((api.w3.PrivateDnsWatcherImpl) self).lastState = network;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    o2 = network;
                case 13:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) network;
            }
        }
    }

    /** g()Landroid/net/ConnectivityManager; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.w3.PrivateDnsWatcherImpl) self).context;
        o1 = api.android.net.ConnectivityManager.class;
        o0 = api.androidx.core.content.ContextCompat.getSystemService(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.android.net.ConnectivityManager.class);
        return o0;
    }

    /** getState()Lw3/j; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w3.PrivateDnsWatcherImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.w3.PrivateDnsWatcherImpl) self).e();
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

    /** h(Lw3/j;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.w3.PrivateDnsWatcherImpl.h;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Private DNS state changed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = ((api.w3.PrivateDnsWatcherImpl) self).listeners;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.w3.PrivateDnsWatcher$k.class);
                    ((api.w3.PrivateDnsWatcher$k) o1).a(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** i(Landroid/net/LinkProperties;)Lw3/j; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.net.LinkProperties) arg1).isPrivateDnsActive();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.w3.PrivateDnsState$a.a;
                    block = 5; continue;
                case 2:
                    arg1 = ((api.android.net.LinkProperties) arg1).getPrivateDnsServerName();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.w3.PrivateDnsState$c.$allocate();
                    ((api.w3.PrivateDnsState$c) o0).$init(arg1);
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    arg1 = api.w3.PrivateDnsState$b.a;
                case 5:
                    return arg1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w3.PrivateDnsWatcherImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.k3.AndroidVersion.a;
                        i2 = ((api.k3.AndroidVersion) o1).isAndroidQOrNewer();
                        if (i2 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.w3.PrivateDnsWatcherImpl.h;
                        o1 = ((api.k3.AndroidVersion) o1).getCurrentName();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Private DNS is not tracked on ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.Logger) o2).info(o1);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.w3.PrivateDnsWatcherImpl) self).networkCallback;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = api.w3.PrivateDnsWatcherImpl.h;
                        o2 = "Network callback has been registered, do nothing";
                        ((api.C3.Logger) o1).debug(o2);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.w3.PrivateDnsWatcherImpl) self).g();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    try {
                        o2 = api.android.net.NetworkRequest$Builder.$allocate();
                        ((api.android.net.NetworkRequest$Builder) o2).$init();
                        i3 = 12;
                        o2 = ((api.android.net.NetworkRequest$Builder) o2).addCapability(i3);
                        i3 = 13;
                        o2 = ((api.android.net.NetworkRequest$Builder) o2).addCapability(i3);
                        o2 = ((api.android.net.NetworkRequest$Builder) o2).build();
                        o3 = api.w3.PrivateDnsWatcherImpl$b.$allocate();
                        ((api.w3.PrivateDnsWatcherImpl$b) o3).$init(self);
                        ((api.w3.PrivateDnsWatcherImpl) self).networkCallback = o3;
                        o4 = api.e7.Unit.a;
                        ((api.android.net.ConnectivityManager) o1).registerNetworkCallback(o2, o3);
                        o1 = api.w3.PrivateDnsWatcherImpl.h;
                        o2 = "Private DNS watcher has started";
                        ((api.C3.Logger) o1).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    o1 = caughtError;
                case 12:
                    try {
                        o2 = api.w3.PrivateDnsWatcherImpl.h;
                        o3 = "Failed to register network callback";
                        ((api.C3.Logger) o2).warn(o3, o1);
                        i1 = 0;
                        o1 = null;
                        ((api.w3.PrivateDnsWatcherImpl) self).networkCallback = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o0);
                    return;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
